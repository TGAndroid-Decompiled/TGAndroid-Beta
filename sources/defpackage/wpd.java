package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class wpd implements ServiceConnection {
    public final ui0 a;
    public final iqd b;
    public final iqd c;
    public final int d;
    public final ti0 e;

    public wpd(ti0 ti0Var, ui0 ui0Var, int i) {
        this.e = ti0Var;
        nnd nndVar = ti0Var.B;
        this.b = new iqd(nndVar);
        this.c = new iqd(nndVar);
        this.a = ui0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            iqd iqdVar = this.b;
            if (iqdVar.b) {
                long a = iqdVar.a.a();
                if (iqdVar.b) {
                    iqdVar.b = false;
                    long j = (a - iqdVar.d) + iqdVar.c;
                    iqdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                xob.c("This stopwatch is already stopped.");
                return null;
            }
        } else {
            iqd iqdVar2 = this.c;
            if (iqdVar2.b) {
                long a2 = iqdVar2.a.a();
                if (iqdVar2.b) {
                    iqdVar2.b = false;
                    long j2 = (a2 - iqdVar2.d) + iqdVar2.c;
                    iqdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                xob.c("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(fj0 fj0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            jve s = cwe.s();
            int i2 = fj0Var.a;
            s.b();
            cwe.r((cwe) s.b, i2);
            String str2 = fj0Var.c;
            s.b();
            cwe.o((cwe) s.b, str2);
            s.b();
            cwe.q((cwe) s.b, i);
            if (str != null) {
                s.b();
                cwe.n((cwe) s.b, str);
            }
            Long a = a(z);
            ti0 ti0Var = this.e;
            if (z) {
                t3f r = b4f.r();
                int i3 = this.d;
                if (i3 > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r.c(z2);
                r.d(i3);
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    b4f.p((b4f) r.b, longValue);
                }
                qte u = cue.u();
                u.c(s);
                u.b();
                cue.t((cue) u.b, 6);
                u.d(r);
                ti0Var.h((cue) u.a());
                return;
            }
            m2f p = x2f.p();
            p.b();
            x2f.n((x2f) p.b, (cwe) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                x2f.o((x2f) p.b, longValue2);
            }
            ti0Var.h.I((x2f) p.a());
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(fj0 fj0Var) {
        ti0 ti0Var = this.e;
        synchronized (ti0Var.a) {
            if (ti0Var.b == 3) {
                return;
            }
            try {
                this.a.a(fj0Var);
            } catch (Throwable th) {
                wtd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        wtd.h("BillingClient", "Billing service died.");
        try {
            ti0 ti0Var = this.e;
            boolean q = ti0.q(ti0Var);
            dkb dkbVar = ti0Var.h;
            if (q) {
                qte u = cue.u();
                u.b();
                cue.t((cue) u.b, 6);
                jve s = cwe.s();
                s.b();
                cwe.q((cwe) s.b, 110);
                u.c(s);
                t3f r = b4f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                dkbVar.D((cue) u.a());
            } else {
                dkbVar.H(twe.n());
            }
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
        ti0 ti0Var2 = this.e;
        synchronized (ti0Var2.a) {
            if (ti0Var2.b != 3 && ti0Var2.b != 0) {
                ti0Var2.k(0);
                ti0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    wtd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        eld bcdVar;
        wtd.g("BillingClient", "Billing service connected.");
        ti0 ti0Var = this.e;
        synchronized (ti0Var.a) {
            if (ti0Var.b == 3) {
                return;
            }
            int i = dld.b;
            if (iBinder == null) {
                bcdVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof eld) {
                    bcdVar = (eld) queryLocalInterface;
                } else {
                    bcdVar = new bcd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            ti0Var.i = bcdVar;
            if (ti0.f(new jl7(this, (byte) 3), 30000L, new ppd(this, (byte) 0), ti0Var.r(), ti0Var.e()) == null) {
                int i2 = this.d;
                fj0 u = ti0Var.u();
                ti0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        wtd.h("BillingClient", "Billing service disconnected.");
        try {
            ti0 ti0Var = this.e;
            boolean q = ti0.q(ti0Var);
            dkb dkbVar = ti0Var.h;
            if (q) {
                qte u = cue.u();
                u.b();
                cue.t((cue) u.b, 6);
                jve s = cwe.s();
                s.b();
                cwe.q((cwe) s.b, 109);
                u.c(s);
                t3f r = b4f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                dkbVar.D((cue) u.a());
            } else {
                dkbVar.K(m3f.n());
            }
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
        iqd iqdVar = this.c;
        iqdVar.c = 0L;
        iqdVar.b = false;
        iqdVar.a();
        ti0 ti0Var2 = this.e;
        synchronized (ti0Var2.a) {
            if (ti0Var2.b != 3) {
                ti0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    wtd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
