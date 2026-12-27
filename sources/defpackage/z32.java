package defpackage;

import android.view.View;
public final class z32 extends rp {
    public final byte b;
    public final t42 c;

    public z32(t42 t42Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = t42Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = t42Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        t42 t42Var = this.c;
        switch (b) {
            case 0:
                h42 h42Var = (h42) obj;
                t42Var.l1 = f;
                h42 h42Var2 = t42Var.L1;
                if (h42Var2 != null) {
                    if (!(h42Var2 instanceof o92) && !(t42Var.K1 instanceof o92)) {
                        h42Var2.setAlpha(f);
                        t42Var.K1.setAlpha(1.0f - f);
                        t42Var.L1.D(f);
                        t42Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        n00 n00Var = t42Var.i3;
                        if (n00Var.m) {
                            n00Var.n = f;
                            n00Var.o = f;
                        }
                    } else {
                        int max = Math.max(h42Var2.getWidth(), t42Var.K1.getWidth());
                        boolean z = t42Var.L1 instanceof o92;
                        h42 h42Var3 = t42Var.K1;
                        if (z) {
                            h42Var3.setTranslationX((-max) * f);
                            t42Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            h42Var3.setTranslationX(max * f);
                            t42Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    t42Var.d.invalidate();
                    return;
                }
                return;
            default:
                t42 t42Var2 = (t42) obj;
                o32 o32Var = t42Var.F2;
                int childCount = o32Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = o32Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = d93.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(d93.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (d93.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof k42) {
                        ((k42) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                h42 h42Var = (h42) obj;
                return Float.valueOf(this.c.l1);
            default:
                t42 t42Var = (t42) obj;
                return Float.valueOf(0.0f);
        }
    }
}
