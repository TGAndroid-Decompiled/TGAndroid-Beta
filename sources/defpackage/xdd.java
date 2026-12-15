package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class xdd implements vdd, udd, mcd {
    public ncd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final rb4 a;
    public final knc b = new knc(0.0f);
    public final lnc c = new lnc();
    public final lnc d = new lnc();
    public final qo e = new qo(new int[]{sv7.C});
    public final pn4 f;
    public final Runnable h;
    public boolean n;
    public pdd r;
    public byte s;
    public int w;
    public int x;
    public final wdd y;

    public xdd(Runnable runnable) {
        s3d s3dVar = new s3d(this, (byte) 2);
        ?? obj = new Object();
        obj.c = f46.a;
        obj.d = new xb5(obj, (byte) 27);
        obj.b = s3dVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new wdd(this, (byte) 0);
        this.h = runnable;
        this.a = new rb4(0, new sgc(this, runnable, (byte) 6), kb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new wdd(this, (byte) 1));
        }
    }

    @Override
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        qo qoVar = this.e;
        if (!z2 && z) {
            this.n = true;
            qoVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            qoVar.e();
        }
    }

    public final float c() {
        ncd ncdVar = this.E;
        lnc lncVar = this.d;
        if (ncdVar != null && this.H > 0) {
            return Math.max(this.G, lncVar.d.a);
        }
        return lncVar.d.a;
    }

    public final float d() {
        ncd ncdVar = this.E;
        lnc lncVar = this.c;
        if (ncdVar != null && this.H > 0) {
            return Math.max(this.G, lncVar.d.a);
        }
        return lncVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final vw5 f(int i) {
        pdd pddVar = this.r;
        if (pddVar != null) {
            return pddVar.a.f(i);
        }
        return vw5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        bm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + bm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            wdd wddVar = this.y;
            bm.r(wddVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                bm.g3(wddVar, 1000L);
            }
        }
    }

    public final void j(pdd pddVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(pddVar, z);
    }

    public final void k(pdd pddVar, boolean z) {
        vw5 vw5Var;
        vw5 vw5Var2;
        boolean z2;
        f46 f46Var;
        float f;
        int i;
        rb4 rb4Var;
        float f2;
        pdd b = b(pddVar);
        this.r = b;
        if (b != null) {
            mdd mddVar = b.a;
            vw5Var = vw5.a(mddVar.f(647), mddVar.g(647));
            vw5Var2 = mddVar.f(8);
        } else {
            vw5Var = vw5.e;
            vw5Var2 = vw5Var;
        }
        pn4 pn4Var = this.f;
        f46 f46Var2 = (f46) pn4Var.c;
        if (vw5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                f46Var = f46.d;
            } else {
                f46Var = f46.a;
            }
        } else if (z2) {
            f46Var = f46.c;
        } else {
            f46Var = f46.b;
        }
        if (f46Var2 != f46Var) {
            pn4Var.a(f46Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && vw5Var2.d > 0) {
            this.w = 0;
        }
        vw5 a = vw5.a(vw5Var2, vw5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        vw5 a2 = vw5.a(vw5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        rb4 rb4Var2 = this.a;
        lnc lncVar = this.d;
        lnc lncVar2 = this.c;
        knc kncVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!kncVar.b(f)) {
                rb4Var = rb4Var2;
                i = i7;
                if (!lncVar2.b(i9, i8, i7, i6) && !lncVar.b(i4, i3, i2, i5)) {
                    if (f46Var2 != f46Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                rb4Var = rb4Var2;
            }
            rb4Var.b();
            kncVar.c(false);
            lncVar2.c(false);
            lncVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            kncVar.c = f2;
            lncVar2.e(i9, i8, i, i6);
            lncVar.e(i4, i3, i2, i5);
            rb4 rb4Var3 = rb4Var;
            rb4Var3.c(0.0f);
            rb4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            rb4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            kncVar.d(f3);
            lncVar2.d(i9, i8, i7, i6);
            lncVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(pdd pddVar) {
        int i;
        pdd b = b(pddVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.G = i;
        this.h.run();
    }

    @Override
    public final void x() {
        this.H++;
    }

    public pdd b(pdd pddVar) {
        return pddVar;
    }
}
