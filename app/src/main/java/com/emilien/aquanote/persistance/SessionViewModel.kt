package com.emilien.aquanote.persistance

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.emilien.aquanote.entities.PoolSession
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SessionViewModel(
    private val dao: SessionDao
) : ViewModel() {

    val sessions: LiveData<List<PoolSession>> = dao.getAllPoolSessions()
    fun loadSessions() {
        viewModelScope.launch(Dispatchers.IO) {
            dao.getAllPoolSessions()
        }
    }

    fun insertSession(poolSession: PoolSession) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(poolSession)
            loadSessions()
        }
    }

    fun deleteSession(session: PoolSession) {
        viewModelScope.launch(Dispatchers.IO)  {
            dao.delete(session)
        }
    }

}
