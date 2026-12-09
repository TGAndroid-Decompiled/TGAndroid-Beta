package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class zj5 {
    private static volatile Choreographer choreographer;

    static {
        Object cm9Var;
        try {
            cm9Var = new yj5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            cm9Var = new cm9(th);
        }
        if (cm9Var instanceof cm9) {
            cm9Var = null;
        }
        yj5 yj5Var = (yj5) cm9Var;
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
