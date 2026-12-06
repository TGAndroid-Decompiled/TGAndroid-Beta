package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class z25 extends i25 {
    public a35 E;
    public a35 F;
    public a35 G;
    public n35 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final l35 f;
    public final u25 h;
    public final jwe n;
    public final jwe r;
    public jwe s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public z25(l35 l35Var) {
        u25 u25Var;
        boolean z;
        jwe v25Var;
        a35 a35Var = a35.b;
        this.E = a35Var;
        this.F = a35Var;
        this.G = a35Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = l35Var;
        if (l35Var instanceof u25) {
            u25Var = (u25) l35Var;
        } else {
            u25Var = null;
        }
        this.h = u25Var;
        if (l35Var instanceof p35) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                v25Var = new w25(this);
            } else {
                v25Var = new v25(this, false);
            }
            this.n = v25Var;
            this.r = v25Var;
        } else if (i >= 33) {
            this.n = new y25(this);
            this.r = new w25(this);
        } else if (i >= 31) {
            this.n = new x25(this);
            this.r = new w25(this);
        } else {
            this.n = new v25(this, true);
            this.r = new v25(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z25.draw(android.graphics.Canvas):void");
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
    public final void g(k35 k35Var) {
        jwe jweVar;
        boolean z = k35Var.a;
        jwe jweVar2 = this.r;
        if (z) {
            jweVar = this.n;
        } else {
            jweVar = jweVar2;
        }
        jwe jweVar3 = this.s;
        if (jweVar3 != jweVar) {
            if (jweVar3 != null) {
                jweVar3.b();
            }
            this.s = jweVar;
            jweVar.e(this.c / 255.0f);
            if (this.s == jweVar2) {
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
        jwe jweVar = this.s;
        jweVar.getClass();
        return !(jweVar instanceof v25);
    }

    public final LinearGradient l(a35 a35Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (a35Var == null) {
            i3 = -1;
        } else {
            i3 = a35Var.a;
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
        m55.a(m55.i, i, iArr);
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
        n35 n35Var = this.H;
        if (n35Var != null) {
            this.I = svb.r1(this.J / 255.0f, n35Var.b);
            this.K = svb.r1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
