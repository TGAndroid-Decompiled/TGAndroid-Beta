package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ya5 extends gf5 {
    public final dd5 R0;

    public ya5(dd5 dd5Var, LaunchActivity launchActivity, lc5 lc5Var, ua5 ua5Var, ArrayList arrayList, le2 le2Var, dd5 dd5Var2) {
        super(launchActivity, lc5Var, ua5Var, arrayList, le2Var, dd5Var2);
        this.R0 = dd5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g(boolean z) {
        dd5 dd5Var = this.R0;
        wb5 wb5Var = dd5Var.D1;
        lc5 lc5Var = dd5Var.F1;
        jd5 jd5Var = dd5Var.d4;
        ya5 ya5Var = dd5Var.P3;
        ua5 ua5Var = dd5Var.a4;
        dd5Var.h2 = z;
        int i = 0;
        if (dd5.r5) {
            if (!z && ya5Var.b) {
                dd5Var.c4.H(dd5Var.b4, false, true);
                return;
            }
            return;
        }
        if (z) {
            dd5Var.Y1[0].d(1, false);
            ya5Var.L0[0].d(2, false);
            if (!ya5Var.b) {
                lc5Var.setVisibility(0);
                wb5Var.setVisibility(0);
            }
            dd5Var.G1(true, false);
            dd5Var.k1.requestLayout();
            if (ua5Var.getVisibility() != 0) {
                ua5Var.setVisibility(0);
                jd5Var.F(ua5Var, true);
                jd5Var.G(ua5Var, false);
            } else {
                jd5Var.F(ua5Var, true);
                dd5Var.y0(true);
            }
        } else {
            if (!ya5Var.b) {
                ua5Var.setVisibility(8);
                jd5Var.F(ua5Var, false);
            } else {
                wb5Var.setVisibility(8);
                lc5Var.setVisibility(8);
            }
            if (ua5Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < ua5Var.getChildCount(); i2++) {
                    View childAt = ua5Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((id5) childAt).setProgressToFullscreen(ya5Var.c);
                }
            }
        }
        View view = dd5Var.w4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!dd5Var.h2) {
            dd5Var.y0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        dd5 dd5Var = this.R0;
        float f2 = dd5Var.J3;
        ya5 ya5Var = dd5Var.P3;
        if (ya5Var == null) {
            f = 0.0f;
        } else {
            f = ya5Var.c;
        }
        dd5Var.F0 = ol.S0(Math.max(f2, f), 1.0f, wtb.w0(null, wtb.ah, false), wtb.w0(null, wtb.Xg, false));
        dd5Var.b.invalidate();
        dd5Var.p1(dd5Var.J3);
    }
}
