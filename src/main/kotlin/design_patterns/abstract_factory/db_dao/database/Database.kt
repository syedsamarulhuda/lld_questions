package design_patterns.abstract_factory.db_dao.database

interface Database { //this will be "expect" in KMP
    fun createDb(dbName: String)
    fun insertIntoDb()
    fun getFromDb()
    fun updateDb()
    fun deleteFromDb()

}