package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class yk3 extends z2a {
    public final x45 b1;
    public final x45 c1;
    public final rl3 d1;

    public yk3(rl3 rl3Var, Activity activity, rl3 rl3Var2, int i, int i2, int i3, long j, uu2 uu2Var) {
        super(activity, rl3Var2, i, i2, i3, j, uu2Var);
        this.d1 = rl3Var;
        this.b1 = new x45(2);
        this.c1 = new x45(8);
    }

    public final void S() {
        e25 e25Var;
        e25Var = ((e) this.d1).glassEngine;
        e25Var.g++;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        int i;
        int i2;
        super.dispatchDraw(canvas);
        rl3 rl3Var = this.d1;
        if (rl3Var.b0 != null || rl3Var.a3 != 0) {
            int M = ol.M(54.0f);
            aVar = ((e) rl3Var).actionBar;
            int M2 = (ol.M(rl3Var.a) + aVar.getMeasuredHeight()) - ol.M(2.0f);
            if (rl3Var.a3 != 0) {
                i = M;
            } else {
                i = 0;
            }
            int i3 = M2 - i;
            ul3 ul3Var = rl3Var.L1;
            if (ul3Var != null) {
                i2 = (int) ul3Var.c(ol.M(7.0f));
            } else {
                i2 = 0;
            }
            int i4 = i3 + i2;
            int p1 = xtb.p1(0.7f, rl3Var.getThemedColor(xtb.d6));
            x45 x45Var = this.b1;
            x45Var.b(p1);
            x45Var.c(i4, 0);
            x45Var.setBounds(0, 0, getMeasuredWidth(), i4 + M);
            x45Var.draw(canvas);
        }
        if (rl3Var.m4 > ol.M(32.0f)) {
            int p12 = xtb.p1(0.9f, rl3Var.getThemedColor(xtb.d6));
            x45 x45Var2 = this.c1;
            x45Var2.b(p12);
            x45Var2.setBounds(0, getMeasuredHeight() - rl3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            x45Var2.draw(canvas);
        }
    }

    @Override
    public final void setAlpha(float f) {
        e25 e25Var;
        super.setAlpha(f);
        e25Var = ((e) this.d1).glassEngine;
        e25Var.g();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        p1a p1aVar = this.d1.a0;
        if (p1aVar != null) {
            p1aVar.setTranslationY(f);
        }
    }

    @Override
    public final void x(int i) {
        boolean z;
        yn0 yn0Var = this.W;
        if (yn0Var != null && yn0Var.h(i) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.d1.A5(z);
    }
}
