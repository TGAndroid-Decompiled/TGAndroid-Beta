package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class xq5 {
    private static volatile Choreographer choreographer;

    static {
        Object tv9Var;
        try {
            tv9Var = new wq5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            tv9Var = new tv9(th);
        }
        if (tv9Var instanceof tv9) {
            tv9Var = null;
        }
        wq5 wq5Var = (wq5) tv9Var;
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
