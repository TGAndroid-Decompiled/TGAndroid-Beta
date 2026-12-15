package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class wk5 {
    private static volatile Choreographer choreographer;

    static {
        Object bn9Var;
        try {
            bn9Var = new vk5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            bn9Var = new bn9(th);
        }
        if (bn9Var instanceof bn9) {
            bn9Var = null;
        }
        vk5 vk5Var = (vk5) bn9Var;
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
