package defpackage;

import org.telegram.ui.ActionBar.a;
public final class x62 {
    public static final qn i = new qn("headerAlpha", (byte) 9);
    public final a a;
    public final z2b b;
    public final y2a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public x62(a aVar, z2b z2bVar, y2a y2aVar) {
        this.a = aVar;
        this.b = z2bVar;
        this.c = y2aVar;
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
        z2b z2bVar = this.b;
        z2bVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        z2bVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            d42 d42Var = (d42) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                r32 r32Var = d42Var.L1;
                if (r32Var == null) {
                    r32Var = d42Var.K1;
                }
                d42Var.p1(r32Var);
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
                d42Var.D(true);
            }
            m32 m32Var = d42Var.d;
            x22 x22Var = d42Var.P1;
            x22 x22Var2 = d42Var.E2;
            if (m32Var != null) {
                m32Var.invalidate();
            }
            if (x22Var != null && x22Var2 != null) {
                Object tag = x22Var.getTag();
                r32 r32Var2 = d42Var.K1;
                if (tag == null) {
                    if (r32Var2 == null || r32Var2.X()) {
                        x22Var2.setAlpha(1.0f - f);
                        x22Var2.setTranslationY(cm.M(44.0f) * f);
                    }
                    x22Var.setTranslationY(cm.M(48.0f) * f);
                } else if (r32Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (x22Var2.getAlpha() != f3) {
                        x22Var2.setAlpha(f3);
                    }
                }
            }
            w62 w62Var = d42Var.F1;
            if (w62Var != null && d42Var.K1 == w62Var) {
                w62Var.invalidate();
            }
        }
    }
}
