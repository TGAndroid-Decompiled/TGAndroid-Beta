package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class z04 extends FrameLayout {
    public final boolean a;
    public final t34 b;

    public z04(t34 t34Var, Context context, boolean z) {
        super(context);
        this.b = t34Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t34 t34Var = this.b;
        g14 g14Var = t34Var.C0;
        b14 b14Var = t34Var.E0;
        f14 f14Var = t34Var.H0;
        if (!this.a && (view == b14Var || view == f14Var)) {
            canvas.save();
            float y = g14Var.getY() + g14Var.getMeasuredHeight() + 1.0f;
            if (view == b14Var) {
                y = Math.max(y, f14Var.getY() + f14Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (hm.L(16.0f) * t34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t34 t34Var = this.b;
        t34Var.L0 = true;
        t34Var.Z();
        m14 m14Var = t34Var.U0;
        if (m14Var != null) {
            m14Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t34 t34Var = this.b;
        t34Var.L0 = false;
        t34Var.Z();
        m14 m14Var = t34Var.U0;
        if (m14Var != null) {
            m14Var.a();
        }
    }
}
