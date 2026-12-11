package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class yj5 {
    private static volatile Choreographer choreographer;

    static {
        Object ul9Var;
        try {
            ul9Var = new xj5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            ul9Var = new ul9(th);
        }
        if (ul9Var instanceof ul9) {
            ul9Var = null;
        }
        xj5 xj5Var = (xj5) ul9Var;
    }

    public static final Handler a(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            invoke.getClass();
            return (Handler) invoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
