package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ym3 extends FrameLayout {
    public static final int P = 0;
    public pe9 H;
    public boolean I;
    public rl3 J;
    public kn3 K;
    public boolean L;
    public final bl3 M;
    public final bl3 N;
    public final zm3 O;
    public vm3 a;
    public wq b;
    public cl3 c;
    public gl3 d;
    public m16 e;
    public xm3 f;
    public int h;
    public fl3 n;
    public m27 r;
    public int s;
    public byte w;
    public kp4 x;
    public al3 y;

    public ym3(zm3 zm3Var, Context context) {
        super(context);
        this.O = zm3Var;
        this.M = new bl3(this, (byte) 1);
        this.N = new bl3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        boolean z2;
        z2 = ((e) this.O).isPaused;
        if (!z2) {
            bl3 bl3Var = this.N;
            if (z) {
                nm.r(bl3Var);
                this.a.setItemAnimator(this.y);
                bl3Var.run();
            } else if (this.L) {
            } else {
                this.L = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                nm.i3(bl3Var, 36L);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override
    public void setTranslationX(float f) {
        c65 c65Var;
        ym3 ym3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            zm3 zm3Var = this.O;
            if (zm3Var.m3 && (ym3Var = zm3Var.i0[0]) == this) {
                zm3Var.D0.j(Math.abs(ym3Var.getTranslationX()) / zm3Var.i0[0].getMeasuredWidth(), zm3Var.i0[1].h);
            }
            c65Var = ((e) zm3Var).glassEngine;
            c65Var.g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        c65 c65Var;
        if (getTranslationY() != f) {
            c65Var = ((e) this.O).glassEngine;
            c65Var.g();
        }
        super.setTranslationY(f);
    }
}
