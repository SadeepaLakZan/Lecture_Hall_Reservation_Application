package com.example.lecturehallreservationapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lecturehallreservationapplication.data.AppDatabase
import com.example.lecturehallreservationapplication.data.PreferencesManager
import com.example.lecturehallreservationapplication.data.ScheduleEntity
import com.example.lecturehallreservationapplication.data.UserEntity
import com.example.lecturehallreservationapplication.util.SecurityUtil
import com.example.lecturehallreservationapplication.util.Validator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val userDao = database.userDao()
    private val scheduleDao = database.scheduleDao()
    private val prefs = PreferencesManager(application)

    private val _currentUser = MutableStateFlow<UserEntity?>(null)
    val currentUser: StateFlow<UserEntity?> = _currentUser.asStateFlow()

    private val _selectedDepartment = MutableStateFlow("All")
    val selectedDepartment: StateFlow<String> = _selectedDepartment.asStateFlow()

    private val _isDarkMode = MutableStateFlow(prefs.isDarkMode)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    val schedules: StateFlow<List<ScheduleEntity>> = scheduleDao.getAllSchedules()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val confirmedCount: StateFlow<Int> = scheduleDao.getConfirmedCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    init {
        val savedUser = prefs.loggedInUserId
        if (savedUser != null && prefs.rememberMe) {
            viewModelScope.launch {
                val user = userDao.getUserById(savedUser)
                if (user != null) {
                    _currentUser.value = user
                }
            }
        }
    }

    fun login(userId: String, pass: String, rememberMe: Boolean, onSuccess: () -> Unit, onError: (String) -> Unit) {
        if (!Validator.validateUserId(userId)) {
            onError("User ID must be at least 4 alphanumeric characters.")
            return
        }
        if (!Validator.validatePassword(pass)) {
            onError("Password must be at least 6 characters.")
            return
        }
        viewModelScope.launch {
            val user = userDao.getUserById(userId)
            if (user == null) {
                onError("User ID not found.")
                return@launch
            }
            val hash = SecurityUtil.sha256(pass)
            if (user.passwordHash == hash) {
                _currentUser.value = user
                prefs.rememberMe = rememberMe
                prefs.loggedInUserId = user.userId
                onSuccess()
            } else {
                onError("Invalid password.")
            }
        }
    }

    fun register(userId: String, pass: String, confirm: String, name: String, dept: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        if (!Validator.validateUserId(userId)) {
            onError("User ID must be at least 4 alphanumeric characters.")
            return
        }
        if (!Validator.validatePassword(pass)) {
            onError("Password must be at least 6 characters.")
            return
        }
        if (!Validator.validatePasswordsMatch(pass, confirm)) {
            onError("Passwords do not match.")
            return
        }
        if (name.isBlank()) {
            onError("Name cannot be blank.")
            return
        }
        viewModelScope.launch {
            val existing = userDao.getUserById(userId)
            if (existing != null) {
                onError("User ID already exists.")
                return@launch
            }
            val newUser = UserEntity(
                userId = userId,
                passwordHash = SecurityUtil.sha256(pass),
                name = name,
                department = dept
            )
            userDao.insertUser(newUser)
            onSuccess()
        }
    }

    fun resetPassword(userId: String, pass: String, confirm: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        if (!Validator.validateUserId(userId)) {
            onError("Invalid User ID.")
            return
        }
        if (!Validator.validatePassword(pass)) {
            onError("Password must be at least 6 characters.")
            return
        }
        if (!Validator.validatePasswordsMatch(pass, confirm)) {
            onError("Passwords do not match.")
            return
        }
        viewModelScope.launch {
            val user = userDao.getUserById(userId)
            if (user == null) {
                onError("User ID not found.")
                return@launch
            }
            userDao.updatePassword(userId, SecurityUtil.sha256(pass))
            onSuccess()
        }
    }

    fun logout() {
        prefs.clear()
        _currentUser.value = null
    }

    fun toggleScheduleStatus(id: Int, currentStatus: String) {
        val newStatus = if (currentStatus == "Confirmed") "Cancelled" else "Confirmed"
        viewModelScope.launch {
            scheduleDao.updateStatus(id, newStatus)
        }
    }

    fun setDepartmentFilter(dept: String) {
        _selectedDepartment.value = dept
    }

    fun toggleDarkMode() {
        val newState = !_isDarkMode.value
        _isDarkMode.value = newState
        prefs.isDarkMode = newState
    }
}
