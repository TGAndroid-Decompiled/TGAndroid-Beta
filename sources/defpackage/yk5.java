package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class yk5 {
    private static volatile Choreographer choreographer;

    static {
        Object dn9Var;
        try {
            dn9Var = new xk5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            dn9Var = new dn9(th);
        }
        if (dn9Var instanceof dn9) {
            dn9Var = null;
        }
        xk5 xk5Var = (xk5) dn9Var;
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
