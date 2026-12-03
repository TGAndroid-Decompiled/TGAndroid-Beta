package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class wb5 extends a {
    public final wi2 I1;
    public final dd5 J1;

    public wb5(dd5 dd5Var, LaunchActivity launchActivity, wi2 wi2Var) {
        super(launchActivity, null);
        this.J1 = dd5Var;
        this.I1 = wi2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - ol.M(1.0f));
            wi2 wi2Var = this.I1;
            wi2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            wi2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.J1.b.invalidate();
        }
    }
}
