package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class y85 extends gd5 {
    public final db5 R0;

    public y85(db5 db5Var, LaunchActivity launchActivity, la5 la5Var, u85 u85Var, ArrayList arrayList, be2 be2Var, db5 db5Var2) {
        super(launchActivity, la5Var, u85Var, arrayList, be2Var, db5Var2);
        this.R0 = db5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.O4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g(boolean z) {
        db5 db5Var = this.R0;
        w95 w95Var = db5Var.H1;
        la5 la5Var = db5Var.J1;
        jb5 jb5Var = db5Var.h4;
        y85 y85Var = db5Var.T3;
        u85 u85Var = db5Var.e4;
        db5Var.l2 = z;
        int i = 0;
        if (db5.v5) {
            if (!z && y85Var.b) {
                db5Var.g4.H(db5Var.f4, false, true);
                return;
            }
            return;
        }
        if (z) {
            db5Var.c2[0].d(1, false);
            y85Var.L0[0].d(2, false);
            if (!y85Var.b) {
                la5Var.setVisibility(0);
                w95Var.setVisibility(0);
            }
            db5Var.M1(true, false);
            db5Var.o1.requestLayout();
            if (u85Var.getVisibility() != 0) {
                u85Var.setVisibility(0);
                jb5Var.F(u85Var, true);
                jb5Var.G(u85Var, false);
            } else {
                jb5Var.F(u85Var, true);
                db5Var.E0(true);
            }
        } else {
            if (!y85Var.b) {
                u85Var.setVisibility(8);
                jb5Var.F(u85Var, false);
            } else {
                w95Var.setVisibility(8);
                la5Var.setVisibility(8);
            }
            if (u85Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < u85Var.getChildCount(); i2++) {
                    View childAt = u85Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((ib5) childAt).setProgressToFullscreen(y85Var.c);
                }
            }
        }
        View view = db5Var.A4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!db5Var.l2) {
            db5Var.E0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        db5 db5Var = this.R0;
        float f2 = db5Var.N3;
        y85 y85Var = db5Var.T3;
        if (y85Var == null) {
            f = 0.0f;
        } else {
            f = y85Var.c;
        }
        db5Var.H0 = hm.R0(Math.max(f2, f), 1.0f, brb.w0(null, brb.ah, false), brb.w0(null, brb.Xg, false));
        db5Var.b.invalidate();
        db5Var.v1(db5Var.N3);
    }
}
