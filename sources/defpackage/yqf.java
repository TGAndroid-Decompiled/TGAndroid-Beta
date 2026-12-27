package defpackage;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
public final class yqf extends vb5 {
    public static final lr6 H = new lr6("CastClient", null);
    public static final zp I = new zp("Cast.API_CXLESS", new f46((byte) 13), xjf.a);
    public cmf A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final nth E;
    public final List F;
    public byte G;
    public final rqf l;
    public lq9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public vt u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public yqf(Context context, fg1 fg1Var) {
        super(context, I, fg1Var, ub5.c);
        this.l = new rqf(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = fg1Var.b;
        this.B = fg1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(yqf yqfVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (yqfVar.C) {
            HashMap hashMap = yqfVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            yqfVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(pyf.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(yqf yqfVar, int i) {
        synchronized (yqfVar.t) {
            TaskCompletionSource taskCompletionSource = yqfVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(pyf.a(new Status(i, null, null, null)));
            }
            yqfVar.q = null;
        }
    }

    public static Handler k(yqf yqfVar) {
        lq9 lq9Var = yqfVar.m;
        if (lq9Var == null) {
            lq9 lq9Var2 = new lq9(yqfVar.g, (byte) 3);
            yqfVar.m = lq9Var2;
            return lq9Var2;
        }
        return lq9Var;
    }

    public final void h() {
        H.b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.D) {
            this.D.clear();
        }
    }

    public final void i(int i) {
        synchronized (this.s) {
            TaskCompletionSource taskCompletionSource = this.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setException(pyf.a(new Status(i, null, null, null)));
            }
            this.p = null;
        }
    }

    public final void j() {
        CastDevice castDevice = this.B;
        if (!castDevice.d(2048) && castDevice.d(4) && !castDevice.d(1)) {
            "Chromecast Audio".equals(castDevice.e);
        }
    }
}
