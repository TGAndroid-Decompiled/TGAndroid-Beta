package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class yr1 extends fg8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof ec2) {
                ec2 ec2Var = (ec2) viewGroup;
                RectF rectF = gl.P;
                rectF.set(f2, (int) Math.max(f4, f3), ec2Var.getMeasuredWidth() + f2, (int) Math.min(f5, ec2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + ec2Var.getPaddingTop());
                ec2Var.Zb = true;
                ec2Var.j1(canvas);
                if (ec2Var.I3() && ec2Var.getCurrentMessagesGroup() == null) {
                    ec2Var.A1(1.0f, canvas, false);
                }
                ec2Var.Zb = false;
                canvas.restore();
            }
        }
    }
}
