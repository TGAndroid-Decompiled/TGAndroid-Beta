package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class zdd implements xdd, wdd, ocd {
    public pcd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final rb4 a;
    public final nnc b = new nnc(0.0f);
    public final onc c = new onc();
    public final onc d = new onc();
    public final qo e = new qo(new int[]{uv7.C});
    public final pn4 f;
    public final Runnable h;
    public boolean n;
    public rdd r;
    public byte s;
    public int w;
    public int x;
    public final ydd y;

    public zdd(Runnable runnable) {
        u3d u3dVar = new u3d(this, (byte) 2);
        ?? obj = new Object();
        obj.c = h46.a;
        obj.d = new ra5(obj, (byte) 28);
        obj.b = u3dVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new ydd(this, (byte) 0);
        this.h = runnable;
        this.a = new rb4(0, new ugc(this, runnable, (byte) 6), kb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new ydd(this, (byte) 1));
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
        pcd pcdVar = this.E;
        onc oncVar = this.d;
        if (pcdVar != null && this.H > 0) {
            return Math.max(this.G, oncVar.d.a);
        }
        return oncVar.d.a;
    }

    public final float d() {
        pcd pcdVar = this.E;
        onc oncVar = this.c;
        if (pcdVar != null && this.H > 0) {
            return Math.max(this.G, oncVar.d.a);
        }
        return oncVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final xw5 f(int i) {
        rdd rddVar = this.r;
        if (rddVar != null) {
            return rddVar.a.f(i);
        }
        return xw5.e;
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
            ydd yddVar = this.y;
            bm.r(yddVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                bm.g3(yddVar, 1000L);
            }
        }
    }

    public final void j(rdd rddVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(rddVar, z);
    }

    public final void k(rdd rddVar, boolean z) {
        xw5 xw5Var;
        xw5 xw5Var2;
        boolean z2;
        h46 h46Var;
        float f;
        int i;
        rb4 rb4Var;
        float f2;
        rdd b = b(rddVar);
        this.r = b;
        if (b != null) {
            odd oddVar = b.a;
            xw5Var = xw5.a(oddVar.f(647), oddVar.g(647));
            xw5Var2 = oddVar.f(8);
        } else {
            xw5Var = xw5.e;
            xw5Var2 = xw5Var;
        }
        pn4 pn4Var = this.f;
        h46 h46Var2 = (h46) pn4Var.c;
        if (xw5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                h46Var = h46.d;
            } else {
                h46Var = h46.a;
            }
        } else if (z2) {
            h46Var = h46.c;
        } else {
            h46Var = h46.b;
        }
        if (h46Var2 != h46Var) {
            pn4Var.a(h46Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && xw5Var2.d > 0) {
            this.w = 0;
        }
        xw5 a = xw5.a(xw5Var2, xw5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        xw5 a2 = xw5.a(xw5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        rb4 rb4Var2 = this.a;
        onc oncVar = this.d;
        onc oncVar2 = this.c;
        nnc nncVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!nncVar.b(f)) {
                rb4Var = rb4Var2;
                i = i7;
                if (!oncVar2.b(i9, i8, i7, i6) && !oncVar.b(i4, i3, i2, i5)) {
                    if (h46Var2 != h46Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                rb4Var = rb4Var2;
            }
            rb4Var.b();
            nncVar.c(false);
            oncVar2.c(false);
            oncVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            nncVar.c = f2;
            oncVar2.e(i9, i8, i, i6);
            oncVar.e(i4, i3, i2, i5);
            rb4 rb4Var3 = rb4Var;
            rb4Var3.c(0.0f);
            rb4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            rb4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            nncVar.d(f3);
            oncVar2.d(i9, i8, i7, i6);
            oncVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(rdd rddVar) {
        int i;
        rdd b = b(rddVar);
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

    public rdd b(rdd rddVar) {
        return rddVar;
    }
}
