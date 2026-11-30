package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class yr1 extends nh8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof fc2) {
                fc2 fc2Var = (fc2) viewGroup;
                RectF rectF = hl.P;
                rectF.set(f2, (int) Math.max(f4, f3), fc2Var.getMeasuredWidth() + f2, (int) Math.min(f5, fc2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + fc2Var.getPaddingTop());
                fc2Var.Zb = true;
                fc2Var.j1(canvas);
                if (fc2Var.I3() && fc2Var.getCurrentMessagesGroup() == null) {
                    fc2Var.A1(1.0f, canvas, false);
                }
                fc2Var.Zb = false;
                canvas.restore();
            }
        }
    }
}
