package defpackage;

import android.view.Choreographer;
public abstract class x29 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new tu4(runnable, (byte) 2));
    }
}
