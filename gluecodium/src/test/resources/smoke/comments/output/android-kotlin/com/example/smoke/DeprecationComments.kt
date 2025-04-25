/*

 *
 */

package com.example.smoke


/**
 * This is some very useful interface.
 */
@Deprecated("Unfortunately, this interface is deprecated. Use [comments] instead.")
interface DeprecationComments {
    /**
     * This is some very useful enum.
     */
    @Deprecated("Unfortunately, this enum is deprecated. Use [comments.SomeEnum] instead.")
    enum class SomeEnum(private val value: Int) {
        USELESS(0);
    }
    @Deprecated("Unfortunately, this exception is deprecated, please use [comments.SomethingWrong] instead.")
    class SomethingWrongException(val error: DeprecationComments.SomeEnum) : Exception(error.toString())


    /**
     * This is some very useful struct.
     */
    @Deprecated("Unfortunately, this struct is deprecated. Use [comments.SomeStruct] instead.")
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
        /**
         * This is some very useful constant.
         */
        @Deprecated("Unfortunately, this constant is deprecated. Use [comments.VeryUseful] instead.")
        val VERY_USEFUL: Boolean = true
    }
}

