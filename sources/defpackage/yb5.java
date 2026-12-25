package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class yb5 {
    public final Context a;
    public final String b;
    public final x00 c;
    public final bq d;
    public final yp e;
    public final iq f;
    public final Looper g;
    public final int h;
    public final itd i;
    public final ukb j;
    public final ec5 k;

    public yb5(Context context, bq bqVar, yp ypVar, xb5 xb5Var) {
        String str;
        rjf.i(context, "Null context is not permitted.");
        rjf.i(bqVar, "Api must not be null.");
        rjf.i(xb5Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        rjf.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new x00(context.getAttributionSource()) : null;
        this.d = bqVar;
        this.e = ypVar;
        this.g = xb5Var.b;
        this.f = new iq(bqVar, ypVar, str);
        this.i = new itd(this);
        ec5 e = ec5.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = xb5Var.a;
        rp9 rp9Var = e.y;
        rp9Var.sendMessage(rp9Var.obtainMessage(7, this));
    }

    public final ma7 a() {
        ma7 ma7Var = new ma7((byte) 28);
        Set set = Collections.EMPTY_SET;
        tu tuVar = (tu) ma7Var.b;
        if (tuVar == null) {
            tuVar = new tu(0);
            ma7Var.b = tuVar;
        }
        tuVar.addAll(set);
        Context context = this.a;
        ma7Var.d = context.getClass().getName();
        ma7Var.c = context.getPackageName();
        return ma7Var;
    }

    public final Task b(at4 at4Var) {
        rjf.i(((std) at4Var.b).a.b, "Listener has already been released.");
        f5b f5bVar = (f5b) at4Var.c;
        rjf.i((cl6) f5bVar.b, "Listener has already been released.");
        std stdVar = (std) at4Var.b;
        ec5 ec5Var = this.k;
        ec5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ec5Var.c(taskCompletionSource, stdVar.d, this);
        qtd qtdVar = new qtd(new dud(new rtd(stdVar, f5bVar), taskCompletionSource), ec5Var.r.get(), this);
        rp9 rp9Var = ec5Var.y;
        rp9Var.sendMessage(rp9Var.obtainMessage(8, qtdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(cl6 cl6Var, int i) {
        rjf.i(cl6Var, "Listener key cannot be null.");
        ec5 ec5Var = this.k;
        ec5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ec5Var.c(taskCompletionSource, i, this);
        qtd qtdVar = new qtd(new dud(cl6Var, taskCompletionSource), ec5Var.r.get(), this);
        rp9 rp9Var = ec5Var.y;
        rp9Var.sendMessage(rp9Var.obtainMessage(13, qtdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, fj0 fj0Var) {
        fj0Var.l();
        ec5 ec5Var = this.k;
        ec5Var.getClass();
        qtd qtdVar = new qtd(new ztd(i, fj0Var), ec5Var.r.get(), this);
        rp9 rp9Var = ec5Var.y;
        rp9Var.sendMessage(rp9Var.obtainMessage(4, qtdVar));
    }

    public final Task e(int i, a3c a3cVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ec5 ec5Var = this.k;
        ec5Var.getClass();
        ec5Var.c(taskCompletionSource, a3cVar.c, this);
        qtd qtdVar = new qtd(new gud(i, a3cVar, taskCompletionSource, this.j), ec5Var.r.get(), this);
        rp9 rp9Var = ec5Var.y;
        rp9Var.sendMessage(rp9Var.obtainMessage(4, qtdVar));
        return taskCompletionSource.getTask();
    }

    public yb5(Context context, bq bqVar, yp ypVar, ukb ukbVar) {
        this(context, bqVar, ypVar, new xb5(ukbVar, Looper.getMainLooper()));
    }
}
