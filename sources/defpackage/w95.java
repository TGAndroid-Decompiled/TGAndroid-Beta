package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class w95 extends a {
    public final oi2 H1;
    public final db5 I1;

    public w95(db5 db5Var, LaunchActivity launchActivity, oi2 oi2Var) {
        super(launchActivity, null);
        this.I1 = db5Var;
        this.H1 = oi2Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - hm.L(1.0f));
            oi2 oi2Var = this.H1;
            oi2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            oi2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.b.invalidate();
        }
    }
}
