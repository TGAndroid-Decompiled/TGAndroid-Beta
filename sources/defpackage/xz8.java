package defpackage;

import android.view.Choreographer;
public abstract class xz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new bu4(runnable, (byte) 2));
    }
}
