package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class zw4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final ex4 b;

    public zw4(ex4 ex4Var, int i) {
        this.b = ex4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ex4 ex4Var = this.b;
        ValueAnimator valueAnimator = ex4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ex4Var.d0.cancel();
            ex4Var.d0 = null;
        }
        AnimatorSet animatorSet = ex4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            ex4Var.e0.cancel();
            ex4Var.e0 = null;
        }
        bm.r(ex4Var.f0);
        ex4Var.a = true;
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
        uw4 uw4Var = this.b.b;
        if (this.a == 4) {
            uw4Var.d -= f * 0.5f;
            uw4Var.i -= f2 * 0.05f;
            return true;
        }
        uw4Var.d = (f * 0.5f) + uw4Var.d;
        uw4Var.i = (f2 * 0.05f) + uw4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        bm.g3(new yw4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
