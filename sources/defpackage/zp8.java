package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class zp8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a41 a41Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        w41 w41Var = w41.x;
        if (w41Var != null && (a41Var = w41Var.e) != null) {
            a41Var.updatePosition();
        }
    }
}
