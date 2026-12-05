package defpackage;

import android.animation.ValueAnimator;
public final class yna implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xoa b;
    public final bqa c;

    public yna(bqa bqaVar, xoa xoaVar, byte b) {
        this.a = b;
        this.c = bqaVar;
        this.b = xoaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xoa xoaVar = this.b;
        bqa bqaVar = this.c;
        switch (b) {
            case 0:
                bqaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xoaVar.h.invalidate();
                return;
            default:
                bqaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xoaVar.h.invalidate();
                return;
        }
    }
}
