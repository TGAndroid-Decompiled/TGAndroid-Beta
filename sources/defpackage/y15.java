package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class y15 {
    public final Context a;
    public final String b;
    public final gy c;
    public final zn d;
    public final wn e;
    public final ho f;
    public final Looper g;
    public final int h;
    public final dbd i;
    public final jnf j;
    public final e25 k;

    public y15(Context context, zn znVar, wn wnVar, x15 x15Var) {
        String str;
        r0f.i(context, "Null context is not permitted.");
        r0f.i(znVar, "Api must not be null.");
        r0f.i(x15Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        r0f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new gy(context.getAttributionSource()) : null;
        this.d = znVar;
        this.e = wnVar;
        this.g = x15Var.b;
        this.f = new ho(znVar, wnVar, str);
        this.i = new dbd(this);
        e25 e = e25.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = x15Var.a;
        qc9 qc9Var = e.y;
        qc9Var.sendMessage(qc9Var.obtainMessage(7, this));
    }

    public final wz6 a() {
        wz6 wz6Var = new wz6((byte) 24);
        Set set = Collections.EMPTY_SET;
        rs rsVar = (rs) wz6Var.b;
        if (rsVar == null) {
            rsVar = new rs(0);
            wz6Var.b = rsVar;
        }
        rsVar.addAll(set);
        Context context = this.a;
        wz6Var.d = context.getClass().getName();
        wz6Var.c = context.getPackageName();
        return wz6Var;
    }

    public final Task b(wn4 wn4Var) {
        r0f.i(((nbd) wn4Var.b).a.b, "Listener has already been released.");
        gbb gbbVar = (gbb) wn4Var.c;
        r0f.i((ea6) gbbVar.b, "Listener has already been released.");
        nbd nbdVar = (nbd) wn4Var.b;
        e25 e25Var = this.k;
        e25Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        e25Var.c(taskCompletionSource, nbdVar.d, this);
        lbd lbdVar = new lbd(new ybd(new mbd(nbdVar, gbbVar), taskCompletionSource), e25Var.r.get(), this);
        qc9 qc9Var = e25Var.y;
        qc9Var.sendMessage(qc9Var.obtainMessage(8, lbdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(ea6 ea6Var, int i) {
        r0f.i(ea6Var, "Listener key cannot be null.");
        e25 e25Var = this.k;
        e25Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        e25Var.c(taskCompletionSource, i, this);
        lbd lbdVar = new lbd(new ybd(ea6Var, taskCompletionSource), e25Var.r.get(), this);
        qc9 qc9Var = e25Var.y;
        qc9Var.sendMessage(qc9Var.obtainMessage(13, lbdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, jg0 jg0Var) {
        jg0Var.l();
        e25 e25Var = this.k;
        e25Var.getClass();
        lbd lbdVar = new lbd(new ubd(i, jg0Var), e25Var.r.get(), this);
        qc9 qc9Var = e25Var.y;
        qc9Var.sendMessage(qc9Var.obtainMessage(4, lbdVar));
    }

    public final Task e(int i, unb unbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        e25 e25Var = this.k;
        e25Var.getClass();
        e25Var.c(taskCompletionSource, unbVar.c, this);
        lbd lbdVar = new lbd(new bcd(i, unbVar, taskCompletionSource, this.j), e25Var.r.get(), this);
        qc9 qc9Var = e25Var.y;
        qc9Var.sendMessage(qc9Var.obtainMessage(4, lbdVar));
        return taskCompletionSource.getTask();
    }

    public y15(Context context, zn znVar, wn wnVar, jnf jnfVar) {
        this(context, znVar, wnVar, new x15(jnfVar, Looper.getMainLooper()));
    }
}
