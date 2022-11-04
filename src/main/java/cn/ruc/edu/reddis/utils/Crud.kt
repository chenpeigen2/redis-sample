package cn.ruc.edu.reddis.utils

fun stringManipulate() {
    val client = ConnectUtils.getClient()

    // clear all the data
    client.flushDB()

    // set a key-value
    client.set("username", "peter")

    // get a key-value
    println(client.get("username"))

    // whether the key exist
    println(client.exists("username"))

    // rename the key
    client.rename("username", "username1")

    println(client.select(0))

    // get the db size
    println(client.dbSize())

    // flush all the data
    client.flushAll()
    println(client.dbSize()) //0

    // delete the spec key
    client.del("username1")

    // append the data in a spec key
    client.set("key3", "hello ")
    client.append("key3", " world")
    println(client.get("key3"))

    // multi manipulation
    client.mset("key1", "value1", "key2", "value2")
    println(client.mget("key1", "key2"))
    client.del("key1", "key2")

    client.flushDB()

    // set the key-value if key not exist
    client.setnx("key1", "value1")
}


fun listManipulate() {

    println("======listManipulate==========")
    val client = ConnectUtils.getClient()

    // remove all the data
    client.flushDB()

    // push the data
    client.lpush("collections", "A", "B", "C", "D", "E", "F")
    client.lpush("collections", "G")

    println(client.lindex("collections", 1)) // get the top stack value
    // so means to G


    // get the list from the range
    println(client.lrange("collections", 0, -1))

    // delete the spec item range values
    client.ltrim("collections", 0, 3)
    println(client.lrange("collections", 0, -1))

    // left handed pop up a value
    println(client.lpop("collections"))
    println(client.lrange("collections", 0, -1))

    // get the length
    println(client.llen("collections"))

    // right-handed pop
    println(client.rpop("collections"))
}


fun main() {
    stringManipulate()
    listManipulate()
}