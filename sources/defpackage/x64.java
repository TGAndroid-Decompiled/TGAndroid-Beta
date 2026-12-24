package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class x64 extends FrameLayout {
    public final boolean a;
    public final p94 b;

    public x64(p94 p94Var, Context context, boolean z) {
        super(context);
        this.b = p94Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p94 p94Var = this.b;
        d74 d74Var = p94Var.F0;
        z64 z64Var = p94Var.H0;
        c74 c74Var = p94Var.K0;
        if (!this.a && (view == z64Var || view == c74Var)) {
            canvas.save();
            float y = d74Var.getY() + d74Var.getMeasuredHeight() + 1.0f;
            if (view == z64Var) {
                y = Math.max(y, c74Var.getY() + c74Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (cn.M(16.0f) * p94Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p94 p94Var = this.b;
        p94Var.O0 = true;
        p94Var.Y();
        j74 j74Var = p94Var.X0;
        if (j74Var != null) {
            j74Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p94 p94Var = this.b;
        p94Var.O0 = false;
        p94Var.Y();
        j74 j74Var = p94Var.X0;
        if (j74Var != null) {
            j74Var.a();
        }
    }
}
