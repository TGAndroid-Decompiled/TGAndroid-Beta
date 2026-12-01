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
    public final dcd i;
    public final iof j;
    public final c35 k;

    public w25(Context context, yn ynVar, vn vnVar, v25 v25Var) {
        String str;
        t1f.i(context, "Null context is not permitted.");
        t1f.i(ynVar, "Api must not be null.");
        t1f.i(v25Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        t1f.i(applicationContext, "The provided context did not have an application context.");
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
        this.i = new dcd(this);
        c35 e = c35.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = v25Var.a;
        rd9 rd9Var = e.y;
        rd9Var.sendMessage(rd9Var.obtainMessage(7, this));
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
        t1f.i(((ncd) zo4Var.b).a.b, "Listener has already been released.");
        thb thbVar = (thb) zo4Var.c;
        t1f.i((cb6) thbVar.b, "Listener has already been released.");
        ncd ncdVar = (ncd) zo4Var.b;
        c35 c35Var = this.k;
        c35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c35Var.c(taskCompletionSource, ncdVar.d, this);
        lcd lcdVar = new lcd(new ycd(new mcd(ncdVar, thbVar), taskCompletionSource), c35Var.r.get(), this);
        rd9 rd9Var = c35Var.y;
        rd9Var.sendMessage(rd9Var.obtainMessage(8, lcdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(cb6 cb6Var, int i) {
        t1f.i(cb6Var, "Listener key cannot be null.");
        c35 c35Var = this.k;
        c35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c35Var.c(taskCompletionSource, i, this);
        lcd lcdVar = new lcd(new ycd(cb6Var, taskCompletionSource), c35Var.r.get(), this);
        rd9 rd9Var = c35Var.y;
        rd9Var.sendMessage(rd9Var.obtainMessage(13, lcdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, ug0 ug0Var) {
        ug0Var.l();
        c35 c35Var = this.k;
        c35Var.getClass();
        lcd lcdVar = new lcd(new ucd(i, ug0Var), c35Var.r.get(), this);
        rd9 rd9Var = c35Var.y;
        rd9Var.sendMessage(rd9Var.obtainMessage(4, lcdVar));
    }

    public final Task e(int i, xob xobVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c35 c35Var = this.k;
        c35Var.getClass();
        c35Var.c(taskCompletionSource, xobVar.c, this);
        lcd lcdVar = new lcd(new bdd(i, xobVar, taskCompletionSource, this.j), c35Var.r.get(), this);
        rd9 rd9Var = c35Var.y;
        rd9Var.sendMessage(rd9Var.obtainMessage(4, lcdVar));
        return taskCompletionSource.getTask();
    }

    public w25(Context context, yn ynVar, vn vnVar, iof iofVar) {
        this(context, ynVar, vnVar, new v25(iofVar, Looper.getMainLooper()));
    }
}
