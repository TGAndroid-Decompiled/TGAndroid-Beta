package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class zi8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        s31 s31Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        n41 n41Var = n41.x;
        if (n41Var != null && (s31Var = n41Var.e) != null) {
            s31Var.updatePosition();
        }
    }
}
