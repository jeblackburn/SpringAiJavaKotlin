package com.jeb.agent99.tools

class ActiveTools(private val tools: ArrayList<Any> = ArrayList()) {
    fun addTool(tool: Any) = tools.add(tool)
    fun getTools(): Array<Any> = tools.toArray()
}