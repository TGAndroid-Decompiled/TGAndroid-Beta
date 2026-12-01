package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class x25 {
    public final Context a;
    public final String b;
    public final sy c;
    public final yn d;
    public final vn e;
    public final go f;
    public final Looper g;
    public final int h;
    public final gcd i;
    public final lof j;
    public final d35 k;

    public x25(Context context, yn ynVar, vn vnVar, w25 w25Var) {
        String str;
        w1f.i(context, "Null context is not permitted.");
        w1f.i(ynVar, "Api must not be null.");
        w1f.i(w25Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        w1f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new sy(context.getAttributionSource()) : null;
        this.d = ynVar;
        this.e = vnVar;
        this.g = w25Var.b;
        this.f = new go(ynVar, vnVar, str);
        this.i = new gcd(this);
        d35 e = d35.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = w25Var.a;
        ud9 ud9Var = e.y;
        ud9Var.sendMessage(ud9Var.obtainMessage(7, this));
    }

    public final v07 a() {
        v07 v07Var = new v07((byte) 24);
        Set set = Collections.EMPTY_SET;
        qs qsVar = (qs) v07Var.b;
        if (qsVar == null) {
            qsVar = new qs(0);
            v07Var.b = qsVar;
        }
        qsVar.addAll(set);
        Context context = this.a;
        v07Var.d = context.getClass().getName();
        v07Var.c = context.getPackageName();
        return v07Var;
    }

    public final Task b(ap4 ap4Var) {
        w1f.i(((qcd) ap4Var.b).a.b, "Listener has already been released.");
        whb whbVar = (whb) ap4Var.c;
        w1f.i((cb6) whbVar.b, "Listener has already been released.");
        qcd qcdVar = (qcd) ap4Var.b;
        d35 d35Var = this.k;
        d35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        d35Var.c(taskCompletionSource, qcdVar.d, this);
        ocd ocdVar = new ocd(new bdd(new pcd(qcdVar, whbVar), taskCompletionSource), d35Var.r.get(), this);
        ud9 ud9Var = d35Var.y;
        ud9Var.sendMessage(ud9Var.obtainMessage(8, ocdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(cb6 cb6Var, int i) {
        w1f.i(cb6Var, "Listener key cannot be null.");
        d35 d35Var = this.k;
        d35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        d35Var.c(taskCompletionSource, i, this);
        ocd ocdVar = new ocd(new bdd(cb6Var, taskCompletionSource), d35Var.r.get(), this);
        ud9 ud9Var = d35Var.y;
        ud9Var.sendMessage(ud9Var.obtainMessage(13, ocdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, ug0 ug0Var) {
        ug0Var.l();
        d35 d35Var = this.k;
        d35Var.getClass();
        ocd ocdVar = new ocd(new xcd(i, ug0Var), d35Var.r.get(), this);
        ud9 ud9Var = d35Var.y;
        ud9Var.sendMessage(ud9Var.obtainMessage(4, ocdVar));
    }

    public final Task e(int i, apb apbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        d35 d35Var = this.k;
        d35Var.getClass();
        d35Var.c(taskCompletionSource, apbVar.c, this);
        ocd ocdVar = new ocd(new edd(i, apbVar, taskCompletionSource, this.j), d35Var.r.get(), this);
        ud9 ud9Var = d35Var.y;
        ud9Var.sendMessage(ud9Var.obtainMessage(4, ocdVar));
        return taskCompletionSource.getTask();
    }

    public x25(Context context, yn ynVar, vn vnVar, lof lofVar) {
        this(context, ynVar, vnVar, new w25(lofVar, Looper.getMainLooper()));
    }
}
