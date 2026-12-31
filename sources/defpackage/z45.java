package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class z45 {
    public final Context a;
    public final String b;
    public final c00 c;
    public final op d;
    public final lp e;
    public final vp f;
    public final Looper g;
    public final int h;
    public final rfg i;
    public final yj2 j;
    public final f55 k;

    public z45(Context context, op opVar, lp lpVar, y45 y45Var) {
        String str;
        z6i.i(context, "Null context is not permitted.");
        z6i.i(opVar, "Api must not be null.");
        z6i.i(y45Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        z6i.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new c00(context.getAttributionSource()) : null;
        this.d = opVar;
        this.e = lpVar;
        this.g = y45Var.b;
        this.f = new vp(opVar, lpVar, str);
        this.i = new rfg(this);
        f55 e = f55.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = y45Var.a;
        od9 od9Var = e.y;
        od9Var.sendMessage(od9Var.obtainMessage(7, this));
    }

    public final oh2 a() {
        oh2 oh2Var = new oh2((byte) 2, false);
        Set set = Collections.EMPTY_SET;
        eu euVar = (eu) oh2Var.b;
        if (euVar == null) {
            euVar = new eu(0);
            oh2Var.b = euVar;
        }
        euVar.addAll(set);
        Context context = this.a;
        oh2Var.d = context.getClass().getName();
        oh2Var.c = context.getPackageName();
        return oh2Var;
    }

    public final Task b(xc9 xc9Var) {
        z6i.i(((bgg) xc9Var.b).a.b, "Listener has already been released.");
        xc9 xc9Var2 = (xc9) xc9Var.c;
        z6i.i((jb6) xc9Var2.b, "Listener has already been released.");
        bgg bggVar = (bgg) xc9Var.b;
        f55 f55Var = this.k;
        f55Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        f55Var.c(taskCompletionSource, bggVar.d, this);
        zfg zfgVar = new zfg(new ngg(new agg(bggVar, xc9Var2), taskCompletionSource), f55Var.r.get(), this);
        od9 od9Var = f55Var.y;
        od9Var.sendMessage(od9Var.obtainMessage(8, zfgVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(jb6 jb6Var, int i) {
        z6i.i(jb6Var, "Listener key cannot be null.");
        f55 f55Var = this.k;
        f55Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        f55Var.c(taskCompletionSource, i, this);
        zfg zfgVar = new zfg(new ngg(jb6Var, taskCompletionSource), f55Var.r.get(), this);
        od9 od9Var = f55Var.y;
        od9Var.sendMessage(od9Var.obtainMessage(13, zfgVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, di0 di0Var) {
        di0Var.l();
        f55 f55Var = this.k;
        f55Var.getClass();
        zfg zfgVar = new zfg(new jgg(i, di0Var), f55Var.r.get(), this);
        od9 od9Var = f55Var.y;
        od9Var.sendMessage(od9Var.obtainMessage(4, zfgVar));
    }

    public final Task e(int i, xqe xqeVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        f55 f55Var = this.k;
        f55Var.getClass();
        f55Var.c(taskCompletionSource, xqeVar.c, this);
        zfg zfgVar = new zfg(new qgg(i, xqeVar, taskCompletionSource, this.j), f55Var.r.get(), this);
        od9 od9Var = f55Var.y;
        od9Var.sendMessage(od9Var.obtainMessage(4, zfgVar));
        return taskCompletionSource.getTask();
    }

    public z45(Context context, op opVar, lp lpVar, yj2 yj2Var) {
        this(context, opVar, lpVar, new y45(yj2Var, Looper.getMainLooper()));
    }
}
