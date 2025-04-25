/*

 *
 */

package com.example.smoke

import com.example.NativeBase

/**
 * This is some very useful interface. There is a lot to say about this interface. at least it has a long comment.
 * This is a placeholder, which has multiple lines. Here we have continuation of the first line.
 *  But this should be rendered in line below.
 *  This too!
 */
class LongComments : NativeBase {



    /*
     * For internal use only.
     * @hidden
     * @param nativeHandle The handle to resources on C++ side.
     * @param tag Tag used by callers to avoid overload resolution problems.
     */
    protected constructor(nativeHandle: Long, tag: Any?)
        : super(nativeHandle, { disposeNativeHandle(it) }) {}



    external fun someMethodWithLongComment(input: String, ratio: Double) : Float




    companion object {
        @JvmStatic private external fun disposeNativeHandle(nativeHandle: Long)
    }
}
