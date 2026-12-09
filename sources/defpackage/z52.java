package defpackage;

import org.telegram.ui.ActionBar.a;
public final class z52 {
    public static final pn i = new pn("headerAlpha", (byte) 9);
    public final a a;
    public final xta b;
    public final fid c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public z52(a aVar, xta xtaVar, fid fidVar) {
        this.a = aVar;
        this.b = xtaVar;
        this.c = fidVar;
        a();
    }

    public final void a() {
        float f;
        float f2;
        int i2;
        boolean z = this.h;
        if (!z && this.g) {
            f = this.d;
        } else {
            f = 0.0f;
        }
        if (z && this.g) {
            f2 = Math.max(this.d, this.e);
        } else {
            f2 = 0.0f;
        }
        a aVar = this.a;
        aVar.setAlpha(f);
        int i3 = 4;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        aVar.setVisibility(i2);
        xta xtaVar = this.b;
        xtaVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        xtaVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            f32 f32Var = (f32) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                t22 t22Var = f32Var.I1;
                if (t22Var == null) {
                    t22Var = f32Var.H1;
                }
                f32Var.p1(t22Var);
            }
            boolean z2 = false;
            if (f2 < 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (f < 0.5f) {
                z2 = true;
            }
            if (z != z2 || i2 == 0) {
                f32Var.F(true);
            }
            o22 o22Var = f32Var.d;
            z12 z12Var = f32Var.M1;
            z12 z12Var2 = f32Var.B2;
            if (o22Var != null) {
                o22Var.invalidate();
            }
            if (z12Var != null && z12Var2 != null) {
                Object tag = z12Var.getTag();
                t22 t22Var2 = f32Var.H1;
                if (tag == null) {
                    if (t22Var2 == null || t22Var2.X()) {
                        z12Var2.setAlpha(1.0f - f);
                        z12Var2.setTranslationY(bm.M(44.0f) * f);
                    }
                    z12Var.setTranslationY(bm.M(48.0f) * f);
                } else if (t22Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (z12Var2.getAlpha() != f3) {
                        z12Var2.setAlpha(f3);
                    }
                }
            }
            y52 y52Var = f32Var.C1;
            if (y52Var != null && f32Var.H1 == y52Var) {
                y52Var.invalidate();
            }
        }
    }
}
