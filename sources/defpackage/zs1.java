package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class zs1 extends om8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof od2) {
                od2 od2Var = (od2) viewGroup;
                RectF rectF = nm.P;
                rectF.set(f2, (int) Math.max(f4, f3), od2Var.getMeasuredWidth() + f2, (int) Math.min(f5, od2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + od2Var.getPaddingTop());
                od2Var.lc = true;
                od2Var.l1(canvas);
                if (od2Var.Z3() && od2Var.getCurrentMessagesGroup() == null) {
                    od2Var.C1(1.0f, canvas, false);
                }
                od2Var.lc = false;
                canvas.restore();
            }
        }
    }
}
