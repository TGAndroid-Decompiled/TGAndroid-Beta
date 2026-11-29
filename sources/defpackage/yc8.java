package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class yc8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        z21 z21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        v31 v31Var = v31.x;
        if (v31Var != null && (z21Var = v31Var.e) != null) {
            z21Var.updatePosition();
        }
    }
}
