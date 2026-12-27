package defpackage;

import android.view.Choreographer;
public abstract class yb9 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new x12(runnable, (byte) 3));
    }
}
