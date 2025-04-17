/*

 *
 */

package com.example.smoke


interface DeprecationComments {
    enum class SomeEnum(private val value: Int) {
        USELESS(0);
    }
    class SomethingWrongException(val error: DeprecationComments.SomeEnum) : Exception(error.toString())


    class SomeStruct {
        var someField: Boolean



        constructor() {
            this.someField = false
        }





    }


    fun someMethodWithAllComments(input: String) : Boolean

    var isSomeProperty: Boolean
        get
        set

    var propertyButNotAccessors: String
        get
        set


    companion object {
        val VERY_USEFUL: Boolean = true
    }
}

