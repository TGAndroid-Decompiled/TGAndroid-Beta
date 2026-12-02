package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class vv4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final aw4 b;

    public vv4(aw4 aw4Var, int i) {
        this.b = aw4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        aw4 aw4Var = this.b;
        ValueAnimator valueAnimator = aw4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            aw4Var.d0.cancel();
            aw4Var.d0 = null;
        }
        AnimatorSet animatorSet = aw4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            aw4Var.e0.cancel();
            aw4Var.e0 = null;
        }
        ol.r(aw4Var.f0);
        aw4Var.a = true;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        this.b.g();
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        qv4 qv4Var = this.b.b;
        if (this.a == 4) {
            qv4Var.d -= f * 0.5f;
            qv4Var.i -= f2 * 0.05f;
            return true;
        }
        qv4Var.d = (f * 0.5f) + qv4Var.d;
        qv4Var.i = (f2 * 0.05f) + qv4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        ol.e3(new uv4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
