package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class w25 {
    public final Context a;
    public final String b;
    public final sy c;
    public final yn d;
    public final vn e;
    public final go f;
    public final Looper g;
    public final int h;
    public final hcd i;
    public final mof j;
    public final c35 k;

    public w25(Context context, yn ynVar, vn vnVar, v25 v25Var) {
        String str;
        x1f.i(context, "Null context is not permitted.");
        x1f.i(ynVar, "Api must not be null.");
        x1f.i(v25Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        x1f.i(applicationContext, "The provided context did not have an application context.");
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
        this.g = v25Var.b;
        this.f = new go(ynVar, vnVar, str);
        this.i = new hcd(this);
        c35 e = c35.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = v25Var.a;
        vd9 vd9Var = e.y;
        vd9Var.sendMessage(vd9Var.obtainMessage(7, this));
    }

    public final u07 a() {
        u07 u07Var = new u07((byte) 24);
        Set set = Collections.EMPTY_SET;
        qs qsVar = (qs) u07Var.b;
        if (qsVar == null) {
            qsVar = new qs(0);
            u07Var.b = qsVar;
        }
        qsVar.addAll(set);
        Context context = this.a;
        u07Var.d = context.getClass().getName();
        u07Var.c = context.getPackageName();
        return u07Var;
    }

    public final Task b(zo4 zo4Var) {
        x1f.i(((rcd) zo4Var.b).a.b, "Listener has already been released.");
        xhb xhbVar = (xhb) zo4Var.c;
        x1f.i((cb6) xhbVar.b, "Listener has already been released.");
        rcd rcdVar = (rcd) zo4Var.b;
        c35 c35Var = this.k;
        c35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c35Var.c(taskCompletionSource, rcdVar.d, this);
        pcd pcdVar = new pcd(new cdd(new qcd(rcdVar, xhbVar), taskCompletionSource), c35Var.r.get(), this);
        vd9 vd9Var = c35Var.y;
        vd9Var.sendMessage(vd9Var.obtainMessage(8, pcdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(cb6 cb6Var, int i) {
        x1f.i(cb6Var, "Listener key cannot be null.");
        c35 c35Var = this.k;
        c35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c35Var.c(taskCompletionSource, i, this);
        pcd pcdVar = new pcd(new cdd(cb6Var, taskCompletionSource), c35Var.r.get(), this);
        vd9 vd9Var = c35Var.y;
        vd9Var.sendMessage(vd9Var.obtainMessage(13, pcdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, ug0 ug0Var) {
        ug0Var.l();
        c35 c35Var = this.k;
        c35Var.getClass();
        pcd pcdVar = new pcd(new ycd(i, ug0Var), c35Var.r.get(), this);
        vd9 vd9Var = c35Var.y;
        vd9Var.sendMessage(vd9Var.obtainMessage(4, pcdVar));
    }

    public final Task e(int i, bpb bpbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c35 c35Var = this.k;
        c35Var.getClass();
        c35Var.c(taskCompletionSource, bpbVar.c, this);
        pcd pcdVar = new pcd(new fdd(i, bpbVar, taskCompletionSource, this.j), c35Var.r.get(), this);
        vd9 vd9Var = c35Var.y;
        vd9Var.sendMessage(vd9Var.obtainMessage(4, pcdVar));
        return taskCompletionSource.getTask();
    }

    public w25(Context context, yn ynVar, vn vnVar, mof mofVar) {
        this(context, ynVar, vnVar, new v25(mofVar, Looper.getMainLooper()));
    }
}
