package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class y2e implements ServiceConnection {
    public final rj0 a;
    public final k3e b;
    public final k3e c;
    public final qj0 d;

    public y2e(qj0 qj0Var, rj0 rj0Var) {
        this.d = qj0Var;
        s0e s0eVar = qj0Var.B;
        this.b = new k3e(s0eVar);
        this.c = new k3e(s0eVar);
        this.a = rj0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            k3e k3eVar = this.b;
            if (k3eVar.b) {
                long a = k3eVar.a.a();
                if (k3eVar.b) {
                    k3eVar.b = false;
                    long j = (a - k3eVar.d) + k3eVar.c;
                    k3eVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                wzb.b("This stopwatch is already stopped.");
                return null;
            }
        } else {
            k3e k3eVar2 = this.c;
            if (k3eVar2.b) {
                long a2 = k3eVar2.a.a();
                if (k3eVar2.b) {
                    k3eVar2.b = false;
                    long j2 = (a2 - k3eVar2.d) + k3eVar2.c;
                    k3eVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                wzb.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(bk0 bk0Var, int i, String str, boolean z) {
        try {
            n8f s = g9f.s();
            int i2 = bk0Var.a;
            s.b();
            g9f.r((g9f) s.b, i2);
            String str2 = bk0Var.c;
            s.b();
            g9f.o((g9f) s.b, str2);
            s.b();
            g9f.q((g9f) s.b, i);
            if (str != null) {
                s.b();
                g9f.n((g9f) s.b, str);
            }
            Long a = a(z);
            qj0 qj0Var = this.d;
            if (z) {
                wgf r = ehf.r();
                r.c(false);
                r.d();
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    ehf.p((ehf) r.b, longValue);
                }
                u6f u = g7f.u();
                u.c(s);
                u.b();
                g7f.t((g7f) u.b, 6);
                u.d(r);
                qj0Var.h((g7f) u.a());
                return;
            }
            pff p = agf.p();
            p.b();
            agf.n((agf) p.b, (g9f) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                agf.o((agf) p.b, longValue2);
            }
            qj0Var.h.V((agf) p.a());
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(bk0 bk0Var) {
        qj0 qj0Var = this.d;
        synchronized (qj0Var.a) {
            if (qj0Var.b == 3) {
                return;
            }
            try {
                this.a.a(bk0Var);
            } catch (Throwable th) {
                z6e.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        z6e.h("BillingClient", "Billing service died.");
        try {
            qj0 qj0Var = this.d;
            boolean q = qj0.q(qj0Var);
            iga igaVar = qj0Var.h;
            if (q) {
                u6f u = g7f.u();
                u.b();
                g7f.t((g7f) u.b, 6);
                n8f s = g9f.s();
                s.b();
                g9f.q((g9f) s.b, 110);
                u.c(s);
                wgf r = ehf.r();
                r.c(false);
                r.d();
                u.d(r);
                igaVar.Q((g7f) u.a());
            } else {
                igaVar.U(w9f.n());
            }
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
        qj0 qj0Var2 = this.d;
        synchronized (qj0Var2.a) {
            if (qj0Var2.b != 3 && qj0Var2.b != 0) {
                qj0Var2.k(0);
                qj0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    z6e.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        lyd kpdVar;
        z6e.g("BillingClient", "Billing service connected.");
        qj0 qj0Var = this.d;
        synchronized (qj0Var.a) {
            if (qj0Var.b == 3) {
                return;
            }
            int i = kyd.b;
            if (iBinder == null) {
                kpdVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof lyd) {
                    kpdVar = (lyd) queryLocalInterface;
                } else {
                    kpdVar = new kpd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            qj0Var.i = kpdVar;
            if (qj0.f(new ct7(this, (byte) 3), 30000L, new x1b(this, (byte) 29), qj0Var.r(), qj0Var.e()) == null) {
                bk0 u = qj0Var.u();
                qj0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        z6e.h("BillingClient", "Billing service disconnected.");
        try {
            qj0 qj0Var = this.d;
            boolean q = qj0.q(qj0Var);
            iga igaVar = qj0Var.h;
            if (q) {
                u6f u = g7f.u();
                u.b();
                g7f.t((g7f) u.b, 6);
                n8f s = g9f.s();
                s.b();
                g9f.q((g9f) s.b, 109);
                u.c(s);
                wgf r = ehf.r();
                r.c(false);
                r.d();
                u.d(r);
                igaVar.Q((g7f) u.a());
            } else {
                igaVar.W(pgf.n());
            }
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
        k3e k3eVar = this.c;
        k3eVar.c = 0L;
        k3eVar.b = false;
        k3eVar.a();
        qj0 qj0Var2 = this.d;
        synchronized (qj0Var2.a) {
            if (qj0Var2.b != 3) {
                qj0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    z6e.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
