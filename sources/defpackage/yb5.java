package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class yb5 extends a {
    public final xi2 I1;
    public final fd5 J1;

    public yb5(fd5 fd5Var, LaunchActivity launchActivity, xi2 xi2Var) {
        super(launchActivity, null);
        this.J1 = fd5Var;
        this.I1 = xi2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - pl.M(1.0f));
            xi2 xi2Var = this.I1;
            xi2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            xi2Var.draw(canvas);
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
