package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class wl3 extends FrameLayout {
    public static final int M = 0;
    public gd9 E;
    public boolean F;
    public nk3 G;
    public im3 H;
    public boolean I;
    public final xj3 J;
    public final xj3 K;
    public final xl3 L;
    public tl3 a;
    public cq b;
    public yj3 c;
    public ck3 d;
    public yy5 e;
    public vl3 f;
    public int h;
    public bk3 n;
    public v07 r;
    public int s;
    public byte w;
    public wn4 x;
    public wj3 y;

    public wl3(xl3 xl3Var, Context context) {
        super(context);
        this.L = xl3Var;
        this.J = new xj3(this, (byte) 1);
        this.K = new xj3(this, (byte) 2);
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
            xj3 xj3Var = this.K;
            if (z) {
                ul.r(xj3Var);
                this.a.setItemAnimator(this.y);
                xj3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                ul.f3(xj3Var, 36L);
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
        t25 t25Var;
        wl3 wl3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            xl3 xl3Var = this.L;
            if (xl3Var.j3 && (wl3Var = xl3Var.f0[0]) == this) {
                xl3Var.A0.j(Math.abs(wl3Var.getTranslationX()) / xl3Var.f0[0].getMeasuredWidth(), xl3Var.f0[1].h);
            }
            t25Var = ((e) xl3Var).glassEngine;
            t25Var.g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        t25 t25Var;
        if (getTranslationY() != f) {
            t25Var = ((e) this.L).glassEngine;
            t25Var.g();
        }
        super.setTranslationY(f);
    }
}
