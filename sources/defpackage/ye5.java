package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ye5 extends hi5 {
    public final og5 U0;

    public ye5(og5 og5Var, LaunchActivity launchActivity, qx qxVar, ov ovVar, ArrayList arrayList, oe2 oe2Var, og5 og5Var2) {
        super(launchActivity, qxVar, ovVar, arrayList, oe2Var, og5Var2);
        this.U0 = og5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g(boolean z) {
        og5 og5Var = this.U0;
        a01 a01Var = og5Var.G1;
        qx qxVar = og5Var.I1;
        tg5 tg5Var = og5Var.g4;
        ye5 ye5Var = og5Var.S3;
        ov ovVar = og5Var.d4;
        og5Var.k2 = z;
        int i = 0;
        if (og5.u5) {
            if (!z && ye5Var.b) {
                og5Var.f4.H(og5Var.e4, false, true);
                return;
            }
            return;
        }
        if (z) {
            og5Var.b2[0].d(1, false);
            ye5Var.O0[0].d(2, false);
            if (!ye5Var.b) {
                qxVar.setVisibility(0);
                a01Var.setVisibility(0);
            }
            og5Var.H1(true, false);
            og5Var.n1.requestLayout();
            if (ovVar.getVisibility() != 0) {
                ovVar.setVisibility(0);
                tg5Var.F(ovVar, true);
                tg5Var.G(ovVar, false);
            } else {
                tg5Var.F(ovVar, true);
                og5Var.z0(true);
            }
        } else {
            if (!ye5Var.b) {
                ovVar.setVisibility(8);
                tg5Var.F(ovVar, false);
            } else {
                a01Var.setVisibility(8);
                qxVar.setVisibility(8);
            }
            if (ovVar.getVisibility() == 0) {
                for (int i2 = 0; i2 < ovVar.getChildCount(); i2++) {
                    View childAt = ovVar.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((sg5) childAt).setProgressToFullscreen(ye5Var.c);
                }
            }
        }
        View view = og5Var.z4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!og5Var.k2) {
            og5Var.z0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        og5 og5Var = this.U0;
        float f2 = og5Var.M3;
        ye5 ye5Var = og5Var.S3;
        if (ye5Var == null) {
            f = 0.0f;
        } else {
            f = ye5Var.c;
        }
        og5Var.I0 = nm.U0(Math.max(f2, f), 1.0f, yle.v0(null, yle.Sg, false), yle.v0(null, yle.Pg, false));
        og5Var.b.invalidate();
        og5Var.q1(og5Var.M3);
    }
}
