package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class xza extends TimeAnimator {
    public int a;
    public int b;
    public ValueAnimator.AnimatorUpdateListener c;
    public Float d;
    public float[] e;

    @Override
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.c = animatorUpdateListener;
    }

    @Override
    public final void end() {
        this.c = null;
        super.end();
    }

    @Override
    public final Object getAnimatedValue() {
        return this.d;
    }

    @Override
    public final void setFloatValues(float[] fArr) {
        super.setFloatValues(fArr);
        this.e = fArr;
    }

    @Override
    public final void start() {
        setTimeListener(new TimeAnimator.TimeListener() {
            @Override
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                xza xzaVar = xza.this;
                int i2 = xzaVar.a;
                if (i2 > 0 && (i = xzaVar.b) > 0) {
                    int i3 = i2 - 1;
                    xzaVar.a = i3;
                    if (xzaVar.c != null) {
                        float[] fArr = xzaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = xzaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = xzaVar.e;
                            float f = fArr2[0];
                            xzaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            xzaVar.c.onAnimationUpdate(xzaVar);
                            return;
                        }
                        xzaVar.end();
                        return;
                    }
                    return;
                }
                xzaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
