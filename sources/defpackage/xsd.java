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
public final class xsd extends k55 {
    public static final ek6 H = new ek6("CastClient", null);
    public static final zo I = new zo("Cast.API_CXLESS", new ex5((byte) 13), tld.a);
    public aod A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final qvf E;
    public final List F;
    public byte G;
    public final qsd l;
    public eh9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public us u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public xsd(Context context, re1 re1Var) {
        super(context, I, re1Var, j55.c);
        this.l = new qsd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = re1Var.b;
        this.B = re1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(xsd xsdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (xsdVar.C) {
            HashMap hashMap = xsdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            xsdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(d0e.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(xsd xsdVar, int i) {
        synchronized (xsdVar.t) {
            TaskCompletionSource taskCompletionSource = xsdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(d0e.a(new Status(i, null, null, null)));
            }
            xsdVar.q = null;
        }
    }

    public static Handler k(xsd xsdVar) {
        eh9 eh9Var = xsdVar.m;
        if (eh9Var == null) {
            eh9 eh9Var2 = new eh9(xsdVar.g, (byte) 3);
            xsdVar.m = eh9Var2;
            return eh9Var2;
        }
        return eh9Var;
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
                taskCompletionSource.setException(d0e.a(new Status(i, null, null, null)));
            }
            this.p = null;
        }
    }

    public final void j() {
        CastDevice castDevice = this.B;
        if (!castDevice.c(2048) && castDevice.c(4) && !castDevice.c(1)) {
            "Chromecast Audio".equals(castDevice.e);
        }
    }
}
