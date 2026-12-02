package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class z30 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public z30(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = q00.f;
                return;
            default:
                this.d = b40.a;
                this.a = true;
                this.g = e40.H;
                this.b = context;
                return;
        }
    }

    public static void n(x54 x54Var) {
        ?? obj = new Object();
        obj.b = new kx2(obj, (byte) 0);
        obj.d = x54Var;
        int i = ygc.t0;
        obj.g = new be2(obj, (byte) 17);
        obj.f = ix2.r(i);
        obj.e = es7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((es7) obj.e).a((kx2) obj.b, es7.N);
            ((Handler) obj.c).postDelayed((be2) obj.g, 1000L);
        }
    }

    public final z30 a(bea beaVar) {
        z30 z30Var;
        z30[] z30VarArr = (z30[]) this.e;
        beaVar.getClass();
        m06 m06Var = (m06) this.c;
        dad b = aaf.b(m06Var, beaVar);
        char c = b.a;
        l41 l41Var = (l41) this.b;
        l41Var.k(c);
        l41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = beaVar.a();
            }
            l41Var.j();
            l41Var.l(str);
            l41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((dad) this.d) == b) {
            return this;
        }
        if (z30VarArr != null && (z30Var = z30VarArr[b.ordinal()]) != null) {
            return z30Var;
        }
        return new z30(l41Var, m06Var, b, z30VarArr);
    }

    public final ic3 b() {
        boolean z;
        q00 q00Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        w2f.p(!this.a);
        this.a = true;
        if (((o17) this.d) == null) {
            this.d = new o17(new m30[0]);
        }
        j50 j50Var = (j50) this.f;
        ec3 ec3Var = (ec3) this.g;
        if (j50Var == null) {
            if (ec3Var == null) {
                this.g = new ec3(context);
            }
            if (((xk7) this.e) == null) {
                this.e = xk7.b;
            }
            d5d d5dVar = new d5d(context);
            if (context != null) {
                q00Var = null;
            } else {
                q00Var = (q00) this.c;
            }
            Context context2 = (Context) d5dVar.b;
            if (context2 == null) {
                d5dVar.e = q00Var;
            }
            ec3 ec3Var2 = (ec3) this.g;
            d5dVar.c = ec3Var2;
            d5dVar.d = (xk7) this.e;
            if (ec3Var2 == null) {
                d5dVar.c = new ec3(context2);
            }
            this.f = new j50(d5dVar);
        } else {
            if (ec3Var == null) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
            if (((xk7) this.e) != null) {
                z2 = false;
            }
            w2f.p(z2);
        }
        return new ic3(this);
    }

    public final void c(bea beaVar, int i) {
        l41 l41Var = (l41) this.b;
        beaVar.getClass();
        int ordinal = ((dad) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!l41Var.b) {
                        l41Var.k(',');
                    }
                    l41Var.j();
                    xld.a((m06) this.c, beaVar);
                    k(beaVar.g(i));
                    l41Var.k(':');
                    l41Var.m();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    l41Var.k(',');
                    l41Var.m();
                    this.a = false;
                    return;
                }
                return;
            } else if (!l41Var.b) {
                if (i % 2 == 0) {
                    l41Var.k(',');
                    l41Var.j();
                } else {
                    l41Var.k(':');
                    l41Var.m();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                l41Var.j();
                return;
            }
        }
        if (!l41Var.b) {
            l41Var.k(',');
        }
        l41Var.j();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((xk1) ((l41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((xk1) ((l41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(bea beaVar, int i, long j) {
        beaVar.getClass();
        c(beaVar, i);
        e(j);
    }

    public final void g() {
        ((xk1) ((l41) this.b).c).c("null");
    }

    public final void h(bea beaVar, int i, d16 d16Var, Object obj) {
        beaVar.getClass();
        d16Var.getClass();
        beaVar.getClass();
        d16Var.getClass();
        c(beaVar, i);
        if (d16Var.d().c()) {
            j(d16Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(d16Var, obj);
        }
    }

    public final void i(bea beaVar, int i, d16 d16Var, Object obj) {
        beaVar.getClass();
        d16Var.getClass();
        c(beaVar, i);
        j(d16Var, obj);
    }

    public final void j(defpackage.d16 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.j(d16, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((l41) this.b).l(str);
    }

    public final void l(bea beaVar) {
        beaVar.getClass();
        l41 l41Var = (l41) this.b;
        l41Var.b = false;
        l41Var.k(((dad) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((ix2) this.f).h || z) {
                es7 es7Var = (es7) this.e;
                if (es7Var != null) {
                    es7Var.n((kx2) this.b, es7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((be2) this.g);
                }
                this.a = true;
                x54 x54Var = (x54) this.d;
                Intent intent = (Intent) x54Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) x54Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(bea beaVar) {
        return false;
    }

    public z30(l41 l41Var, m06 m06Var, dad dadVar, z30[] z30VarArr) {
        this.b = l41Var;
        this.c = m06Var;
        this.d = dadVar;
        this.e = z30VarArr;
        int ordinal = dadVar.ordinal();
        if (z30VarArr != null) {
            z30 z30Var = z30VarArr[ordinal];
            if (z30Var == null && z30Var == this) {
                return;
            }
            z30VarArr[ordinal] = this;
        }
    }
}
