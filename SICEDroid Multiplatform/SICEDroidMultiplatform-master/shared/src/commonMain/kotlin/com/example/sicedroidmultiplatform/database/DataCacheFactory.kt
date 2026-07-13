package com.example.sicedroidmultiplatform.database

class DataCacheFactory(context: Any? = null) {
    private val cache = DataCache()
    fun createCache(): DataCache = cache
}
