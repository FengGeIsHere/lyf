package com.example.myapp.data

/**
 * 数据层接口，负责提供用户相关数据。
 *
 * 真实实现可对接 Room、Retrofit 或远程数据源。
 */
interface UserRepository {

    /** 获取当前登录用户。 */
    fun getCurrentUser(): User
}

/**
 * [UserRepository] 的本地内存实现。
 */
class InMemoryUserRepository : UserRepository {

    override fun getCurrentUser(): User = User(id = 1L, name = "FengGe")
}
