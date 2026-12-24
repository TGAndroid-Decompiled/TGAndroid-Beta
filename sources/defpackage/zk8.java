package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class zk8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        f31 f31Var;
        Drawable[] drawableArr = PhotoViewer.f9;
        b41 b41Var = b41.x;
        if (b41Var != null && (f31Var = b41Var.e) != null) {
            f31Var.updatePosition();
        }
    }
}
