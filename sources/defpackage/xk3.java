package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class xk3 extends FrameLayout {
    public static final int M = 0;
    public ua9 E;
    public boolean F;
    public oj3 G;
    public jl3 H;
    public boolean I;
    public final yi3 J;
    public final yi3 K;
    public final yk3 L;
    public uk3 a;
    public jp b;
    public zi3 c;
    public dj3 d;
    public nx5 e;
    public wk3 f;
    public int h;
    public cj3 n;
    public kz6 r;
    public int s;
    public byte w;
    public rm4 x;
    public xi3 y;

    public xk3(yk3 yk3Var, Context context) {
        super(context);
        this.L = yk3Var;
        this.J = new yi3(this, (byte) 1);
        this.K = new yi3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!((e) this.L).isPaused) {
            yi3 yi3Var = this.K;
            if (z) {
                gl.r(yi3Var);
                this.a.setItemAnimator(this.y);
                yi3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                gl.e3(yi3Var, 36L);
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
        xk3 xk3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            yk3 yk3Var = this.L;
            if (yk3Var.j3 && (xk3Var = yk3Var.f0[0]) == this) {
                yk3Var.A0.j(Math.abs(xk3Var.getTranslationX()) / yk3Var.f0[0].getMeasuredWidth(), yk3Var.f0[1].h);
            }
            ((e) yk3Var).glassEngine.g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            ((e) this.L).glassEngine.g();
        }
        super.setTranslationY(f);
    }
}
