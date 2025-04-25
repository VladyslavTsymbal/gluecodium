/*

 *
 */

package com.example.smoke

import com.example.NativeBase

/**
 * The nested types like [random_method] don't need full name prefix, but it's
 * possible to references other interfaces like [smoke.CommentsInterface] or other members
 * [comments.someMethodWithAllComments].
 *
 * Weblinks are not modified like this [example1], [example2](http://www.example.com/2) or <https://www.example.com/3>.
 *
 * [example1]: http://example.com/1
 */
class CommentsLinks : NativeBase {

    /**
     * Links also work in:
     */
    class RandomStruct {
        var randomField: Comments.SomeStruct



        constructor(randomField: Comments.SomeStruct) {
            this.randomField = randomField
        }





    }



    /*
     * For internal use only.
     * @hidden
     * @param nativeHandle The handle to resources on C++ side.
     * @param tag Tag used by callers to avoid overload resolution problems.
     */
    protected constructor(nativeHandle: Long, tag: Any?)
        : super(nativeHandle, { disposeNativeHandle(it) }) {}



    external fun randomMethod(inputParameter: Comments.SomeEnum) : Comments.SomeEnum
    external fun randomMethod(text: String, flag: Boolean) : Unit




    companion object {
        @JvmStatic private external fun disposeNativeHandle(nativeHandle: Long)
    }
}
