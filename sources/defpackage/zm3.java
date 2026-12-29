package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class zm3 extends FrameLayout {
    public static final int P = 0;
    public hg9 H;
    public boolean I;
    public sl3 J;
    public ln3 K;
    public boolean L;
    public final cl3 M;
    public final cl3 N;
    public final an3 O;
    public wm3 a;
    public wq b;
    public dl3 c;
    public hl3 d;
    public n16 e;
    public ym3 f;
    public int h;
    public gl3 n;
    public t37 r;
    public int s;
    public byte w;
    public lp4 x;
    public bl3 y;

    public zm3(an3 an3Var, Context context) {
        super(context);
        this.O = an3Var;
        this.M = new cl3(this, (byte) 1);
        this.N = new cl3(this, (byte) 2);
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
            cl3 cl3Var = this.N;
            if (z) {
                nm.r(cl3Var);
                this.a.setItemAnimator(this.y);
                cl3Var.run();
            } else if (this.L) {
            } else {
                this.L = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                nm.i3(cl3Var, 36L);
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
        d65 d65Var;
        zm3 zm3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            an3 an3Var = this.O;
            if (an3Var.m3 && (zm3Var = an3Var.i0[0]) == this) {
                an3Var.D0.j(Math.abs(zm3Var.getTranslationX()) / an3Var.i0[0].getMeasuredWidth(), an3Var.i0[1].h);
            }
            d65Var = ((e) an3Var).glassEngine;
            d65Var.g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        d65 d65Var;
        if (getTranslationY() != f) {
            d65Var = ((e) this.O).glassEngine;
            d65Var.g();
        }
        super.setTranslationY(f);
    }
}
