/*

 *
 */

package com.example.smoke


@Deprecated("Unfortunately, this interface is deprecated.")
interface DeprecationCommentsOnly {
    @Deprecated("Unfortunately, this enum is deprecated.")
    enum class SomeEnum(private val value: Int) {
        USELESS(0);
    }
    @Deprecated("Unfortunately, this struct is deprecated.")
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


    companion object {
        @Deprecated("Unfortunately, this constant is deprecated.")
        val VERY_USEFUL: Boolean = true
    }
}

