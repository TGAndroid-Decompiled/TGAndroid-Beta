package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class y14 extends FrameLayout {
    public final boolean a;
    public final s44 b;

    public y14(s44 s44Var, Context context, boolean z) {
        super(context);
        this.b = s44Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s44 s44Var = this.b;
        f24 f24Var = s44Var.C0;
        a24 a24Var = s44Var.E0;
        e24 e24Var = s44Var.H0;
        if (!this.a && (view == a24Var || view == e24Var)) {
            canvas.save();
            float y = f24Var.getY() + f24Var.getMeasuredHeight() + 1.0f;
            if (view == a24Var) {
                y = Math.max(y, e24Var.getY() + e24Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (pl.M(16.0f) * s44Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s44 s44Var = this.b;
        s44Var.L0 = true;
        s44Var.Z();
        l24 l24Var = s44Var.U0;
        if (l24Var != null) {
            l24Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s44 s44Var = this.b;
        s44Var.L0 = false;
        s44Var.Z();
        l24 l24Var = s44Var.U0;
        if (l24Var != null) {
            l24Var.a();
        }
    }
}
