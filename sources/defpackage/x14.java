package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class x14 extends FrameLayout {
    public final boolean a;
    public final r44 b;

    public x14(r44 r44Var, Context context, boolean z) {
        super(context);
        this.b = r44Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r44 r44Var = this.b;
        e24 e24Var = r44Var.C0;
        z14 z14Var = r44Var.E0;
        d24 d24Var = r44Var.H0;
        if (!this.a && (view == z14Var || view == d24Var)) {
            canvas.save();
            float y = e24Var.getY() + e24Var.getMeasuredHeight() + 1.0f;
            if (view == z14Var) {
                y = Math.max(y, d24Var.getY() + d24Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (ol.M(16.0f) * r44Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r44 r44Var = this.b;
        r44Var.L0 = true;
        r44Var.Z();
        k24 k24Var = r44Var.U0;
        if (k24Var != null) {
            k24Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r44 r44Var = this.b;
        r44Var.L0 = false;
        r44Var.Z();
        k24 k24Var = r44Var.U0;
        if (k24Var != null) {
            k24Var.a();
        }
    }
}
