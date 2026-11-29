package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class z15 {
    public final Context a;
    public final String b;
    public final gz c;
    public final ap d;
    public final xo e;
    public final hp f;
    public final Looper g;
    public final int h;
    public final x9d i;
    public final dmf j;
    public final f25 k;

    public z15(Context context, ap apVar, xo xoVar, y15 y15Var) {
        String str;
        hze.i(context, "Null context is not permitted.");
        hze.i(apVar, "Api must not be null.");
        hze.i(y15Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        hze.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new gz(context.getAttributionSource()) : null;
        this.d = apVar;
        this.e = xoVar;
        this.g = y15Var.b;
        this.f = new hp(apVar, xoVar, str);
        this.i = new x9d(this);
        f25 e = f25.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = y15Var.a;
        tb9 tb9Var = e.y;
        tb9Var.sendMessage(tb9Var.obtainMessage(7, this));
    }

    public final oz6 a() {
        oz6 oz6Var = new oz6((byte) 24);
        Set set = Collections.EMPTY_SET;
        st stVar = (st) oz6Var.b;
        if (stVar == null) {
            stVar = new st(0);
            oz6Var.b = stVar;
        }
        stVar.addAll(set);
        Context context = this.a;
        oz6Var.d = context.getClass().getName();
        oz6Var.c = context.getPackageName();
        return oz6Var;
    }

    public final Task b(do4 do4Var) {
        hze.i(((had) do4Var.b).a.b, "Listener has already been released.");
        ufb ufbVar = (ufb) do4Var.c;
        hze.i((w96) ufbVar.b, "Listener has already been released.");
        had hadVar = (had) do4Var.b;
        f25 f25Var = this.k;
        f25Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        f25Var.c(taskCompletionSource, hadVar.d, this);
        fad fadVar = new fad(new sad(new gad(hadVar, ufbVar), taskCompletionSource), f25Var.r.get(), this);
        tb9 tb9Var = f25Var.y;
        tb9Var.sendMessage(tb9Var.obtainMessage(8, fadVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(w96 w96Var, int i) {
        hze.i(w96Var, "Listener key cannot be null.");
        f25 f25Var = this.k;
        f25Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        f25Var.c(taskCompletionSource, i, this);
        fad fadVar = new fad(new sad(w96Var, taskCompletionSource), f25Var.r.get(), this);
        tb9 tb9Var = f25Var.y;
        tb9Var.sendMessage(tb9Var.obtainMessage(13, fadVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, kh0 kh0Var) {
        kh0Var.l();
        f25 f25Var = this.k;
        f25Var.getClass();
        fad fadVar = new fad(new oad(i, kh0Var), f25Var.r.get(), this);
        tb9 tb9Var = f25Var.y;
        tb9Var.sendMessage(tb9Var.obtainMessage(4, fadVar));
    }

    public final Task e(int i, ymb ymbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        f25 f25Var = this.k;
        f25Var.getClass();
        f25Var.c(taskCompletionSource, ymbVar.c, this);
        fad fadVar = new fad(new vad(i, ymbVar, taskCompletionSource, this.j), f25Var.r.get(), this);
        tb9 tb9Var = f25Var.y;
        tb9Var.sendMessage(tb9Var.obtainMessage(4, fadVar));
        return taskCompletionSource.getTask();
    }

    public z15(Context context, ap apVar, xo xoVar, dmf dmfVar) {
        this(context, apVar, xoVar, new y15(dmfVar, Looper.getMainLooper()));
    }
}
