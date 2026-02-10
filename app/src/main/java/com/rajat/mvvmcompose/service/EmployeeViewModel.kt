package com.rajat.mvvmcompose.service

import androidx.compose.runtime.MutableFloatState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EmployeeViewModel @Inject constructor(private val repo : EmployeeRepository): ViewModel() {

    private val _employeeState = MutableStateFlow<SealedClass<EmployeeResponse?>>(SealedClass.Idle)
     var employeeState : StateFlow<SealedClass<EmployeeResponse?>> = _employeeState

    fun getEmployee(){
        viewModelScope.launch {
            _employeeState.value = SealedClass.Loading
            try {
                val result = repo.getEmployee()
                if (result.isSuccessful && result.body()?.data!=null) {
                    _employeeState.value = SealedClass.Success(result.body())
                }else{
                    _employeeState.value = SealedClass.Error(result.body()?.message.toString())
                }
            }catch (e: Exception){
                _employeeState.value = SealedClass.Error(e.toString())
            }
        }
    }
}



sealed class SealedClass<out T>{
    object Idle :SealedClass<Nothing>()
    object Loading :SealedClass<Nothing>()
    data class Success<T>(val data: T): SealedClass<T>()
    data class Error(val message: String): SealedClass<Nothing>()
    data class ErrorInternet(val message: String): SealedClass<Nothing>()

}