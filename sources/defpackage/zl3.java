package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class zl3 extends FrameLayout {
    public static final int M = 0;
    public ce9 E;
    public boolean F;
    public qk3 G;
    public lm3 H;
    public boolean I;
    public final ak3 J;
    public final ak3 K;
    public final am3 L;
    public wl3 a;
    public jq b;
    public bk3 c;
    public fk3 d;
    public a06 e;
    public yl3 f;
    public int h;
    public ek3 n;
    public n17 r;
    public int s;
    public byte w;
    public ao4 x;
    public zj3 y;

    public zl3(am3 am3Var, Context context) {
        super(context);
        this.L = am3Var;
        this.J = new ak3(this, (byte) 1);
        this.K = new ak3(this, (byte) 2);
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
        z2 = ((e) this.L).isPaused;
        if (!z2) {
            ak3 ak3Var = this.K;
            if (z) {
                am.r(ak3Var);
                this.a.setItemAnimator(this.y);
                ak3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                am.g3(ak3Var, 36L);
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
        y35 y35Var;
        zl3 zl3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            am3 am3Var = this.L;
            if (am3Var.j3 && (zl3Var = am3Var.f0[0]) == this) {
                am3Var.A0.j(Math.abs(zl3Var.getTranslationX()) / am3Var.f0[0].getMeasuredWidth(), am3Var.f0[1].h);
            }
            y35Var = ((e) am3Var).glassEngine;
            y35Var.g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        y35 y35Var;
        if (getTranslationY() != f) {
            y35Var = ((e) this.L).glassEngine;
            y35Var.g();
        }
        super.setTranslationY(f);
    }
}
