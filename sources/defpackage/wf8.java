package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class wf8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        h31 h31Var;
        Drawable[] drawableArr = PhotoViewer.m9;
        c41 c41Var = c41.x;
        if (c41Var != null && (h31Var = c41Var.e) != null) {
            h31Var.updatePosition();
        }
    }
}
