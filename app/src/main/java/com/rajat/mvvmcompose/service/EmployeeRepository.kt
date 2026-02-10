package com.rajat.mvvmcompose.service

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import okhttp3.Response
import javax.inject.Inject

class EmployeeRepository @Inject constructor(private  val api: ApiInterface) {
        suspend fun getEmployee() : retrofit2.Response<EmployeeResponse>{
               return api.getUsers()
    }
}