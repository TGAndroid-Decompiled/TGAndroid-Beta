package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class wv4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final bw4 b;

    public wv4(bw4 bw4Var, int i) {
        this.b = bw4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        bw4 bw4Var = this.b;
        ValueAnimator valueAnimator = bw4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            bw4Var.d0.cancel();
            bw4Var.d0 = null;
        }
        AnimatorSet animatorSet = bw4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            bw4Var.e0.cancel();
            bw4Var.e0 = null;
        }
        pl.r(bw4Var.f0);
        bw4Var.a = true;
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
        rv4 rv4Var = this.b.b;
        if (this.a == 4) {
            rv4Var.d -= f * 0.5f;
            rv4Var.i -= f2 * 0.05f;
            return true;
        }
        rv4Var.d = (f * 0.5f) + rv4Var.d;
        rv4Var.i = (f2 * 0.05f) + rv4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        pl.f3(new vv4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
