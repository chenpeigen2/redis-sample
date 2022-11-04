package cn.ruc.edu.reddis.utils

fun main() {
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

}