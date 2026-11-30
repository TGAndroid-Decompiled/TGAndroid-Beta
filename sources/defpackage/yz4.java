package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class yz4 extends hz4 {
    public zz4 E;
    public zz4 F;
    public zz4 G;
    public l05 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final j05 f;
    public final tz4 h;
    public final oqe n;
    public final oqe r;
    public oqe s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public yz4(j05 j05Var) {
        tz4 tz4Var;
        boolean z;
        oqe uz4Var;
        zz4 zz4Var = zz4.b;
        this.E = zz4Var;
        this.F = zz4Var;
        this.G = zz4Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = j05Var;
        if (j05Var instanceof tz4) {
            tz4Var = (tz4) j05Var;
        } else {
            tz4Var = null;
        }
        this.h = tz4Var;
        if (j05Var instanceof n05) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                uz4Var = new vz4(this);
            } else {
                uz4Var = new uz4(this, false);
            }
            this.n = uz4Var;
            this.r = uz4Var;
        } else if (i >= 33) {
            this.n = new xz4(this);
            this.r = new vz4(this);
        } else if (i >= 31) {
            this.n = new wz4(this);
            this.r = new vz4(this);
        } else {
            this.n = new uz4(this, true);
            this.r = new uz4(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        float f2;
        float f3;
        return (((float) Math.floor((f - f2) / f3)) * i2) + i;
    }

    @Override
    public final void a() {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            this.s.b();
            return;
        }
        RectF rectF = this.M;
        rectF.set(bounds);
        rectF.offset(this.d, this.e);
        this.s.a(bounds, rectF);
    }

    @Override
    public final void draw(android.graphics.Canvas r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz4.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean e() {
        return this.s.d();
    }

    @Override
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override
    public final void g(i05 i05Var) {
        oqe oqeVar;
        boolean z = i05Var.a;
        oqe oqeVar2 = this.r;
        if (z) {
            oqeVar = this.n;
        } else {
            oqeVar = oqeVar2;
        }
        oqe oqeVar3 = this.s;
        if (oqeVar3 != oqeVar) {
            if (oqeVar3 != null) {
                oqeVar3.b();
            }
            this.s = oqeVar;
            oqeVar.e(this.c / 255.0f);
            if (this.s == oqeVar2) {
                this.x = true;
            } else {
                this.w = true;
            }
            invalidateSelf();
        }
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final boolean j() {
        oqe oqeVar = this.s;
        oqeVar.getClass();
        return !(oqeVar instanceof uz4);
    }

    public final LinearGradient l(zz4 zz4Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (zz4Var == null) {
            i3 = -1;
        } else {
            i3 = zz4Var.a;
        }
        float f3 = 0.0f;
        float f4 = f - 0.0f;
        float max = Math.max(0.0f, f4 - f2);
        if (i3 != -1) {
            max = Math.min(i3, max);
        }
        float f5 = 1.0f;
        float f6 = 1.0f / i2;
        int i4 = this.y;
        if (i4 != 1 && i4 != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            f3 = -0.0f;
        } else {
            f4 = 0.0f;
        }
        float f7 = (f4 + f3) * f6;
        if (z) {
            f5 = -1.0f;
        }
        float max2 = (Math.max(max * f6, 0.001f) * f5) + f7;
        int[] iArr = new int[8];
        k25.a(k25.i, i, iArr);
        int i5 = this.y;
        if (i5 != 1 && i5 != 4) {
            return new LinearGradient(max2, 0.0f, f7, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
        }
        return new LinearGradient(0.0f, max2, 0.0f, f7, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override
    public final void updateColors() {
        l05 l05Var = this.H;
        if (l05Var != null) {
            this.I = pqb.p1(this.J / 255.0f, l05Var.b);
            this.K = pqb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
