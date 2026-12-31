package defpackage;

import android.view.View;
public class ybg implements wbg, vbg, nag {
    public oag H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final la4 a;
    public final jkf b = new jkf(0.0f);
    public final kkf c = new kkf();
    public final kkf d = new kkf();
    public final ep e = new ep(new int[]{ws7.C});
    public final xl4 f;
    public final Runnable h;
    public boolean n;
    public qbg r;
    public byte s;
    public int w;
    public int x;
    public final xbg y;

    public ybg(Runnable runnable) {
        qwf qwfVar = new qwf(this, (byte) 4);
        ?? obj = new Object();
        obj.c = e16.a;
        obj.d = new zv5(obj, (byte) 2);
        obj.b = qwfVar;
        obj.a = pm.x0() * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new xbg(this, (byte) 0);
        this.h = runnable;
        this.a = new la4(0, new k49(this, runnable, false, (byte) 22), kb.w, 250L);
    }

    @Override
    public final void W() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new xbg(this, (byte) 1));
        }
    }

    @Override
    public final View Y() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        ep epVar = this.e;
        if (!z2 && z) {
            this.n = true;
            epVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            epVar.e();
        }
    }

    public final float c() {
        oag oagVar = this.H;
        kkf kkfVar = this.d;
        if (oagVar != null && this.K > 0) {
            return Math.max(this.J, kkfVar.d.a);
        }
        return kkfVar.d.a;
    }

    public final float d() {
        oag oagVar = this.H;
        kkf kkfVar = this.c;
        if (oagVar != null && this.K > 0) {
            return Math.max(this.J, kkfVar.d.a);
        }
        return kkfVar.d.a;
    }

    public final int e() {
        if (this.H != null && this.K > 0) {
            return Math.max(this.J, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final ut5 f(int i) {
        qbg qbgVar = this.r;
        if (qbgVar != null) {
            return qbgVar.a.f(i);
        }
        return ut5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        pm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + pm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            xbg xbgVar = this.y;
            pm.r(xbgVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                pm.i3(xbgVar, 1000L);
            }
        }
    }

    public final void j(qbg qbgVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(qbgVar, z);
    }

    public final void k(qbg qbgVar, boolean z) {
        ut5 ut5Var;
        ut5 ut5Var2;
        boolean z2;
        e16 e16Var;
        float f;
        int i;
        la4 la4Var;
        float f2;
        qbg b = b(qbgVar);
        this.r = b;
        if (b != null) {
            nbg nbgVar = b.a;
            ut5Var = ut5.a(nbgVar.f(647), nbgVar.g(647));
            ut5Var2 = nbgVar.f(8);
        } else {
            ut5Var = ut5.e;
            ut5Var2 = ut5Var;
        }
        xl4 xl4Var = this.f;
        e16 e16Var2 = (e16) xl4Var.c;
        if (ut5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                e16Var = e16.d;
            } else {
                e16Var = e16.a;
            }
        } else if (z2) {
            e16Var = e16.c;
        } else {
            e16Var = e16.b;
        }
        if (e16Var2 != e16Var) {
            xl4Var.a(e16Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && ut5Var2.d > 0) {
            this.w = 0;
        }
        ut5 a = ut5.a(ut5Var2, ut5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        ut5 a2 = ut5.a(ut5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        la4 la4Var2 = this.a;
        kkf kkfVar = this.d;
        kkf kkfVar2 = this.c;
        jkf jkfVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!jkfVar.b(f)) {
                la4Var = la4Var2;
                i = i7;
                if (!kkfVar2.b(i9, i8, i7, i6) && !kkfVar.b(i4, i3, i2, i5)) {
                    if (e16Var2 != e16Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                la4Var = la4Var2;
            }
            la4Var.b();
            jkfVar.c(false);
            kkfVar2.c(false);
            kkfVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            jkfVar.c = f2;
            kkfVar2.e(i9, i8, i, i6);
            kkfVar.e(i4, i3, i2, i5);
            la4 la4Var3 = la4Var;
            la4Var3.c(0.0f);
            la4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            la4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            jkfVar.d(f3);
            kkfVar2.d(i9, i8, i7, i6);
            kkfVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void q(qbg qbgVar) {
        int i;
        qbg b = b(qbgVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.J = i;
        this.h.run();
    }

    @Override
    public final void y() {
        this.K++;
    }

    public qbg b(qbg qbgVar) {
        return qbgVar;
    }
}
