package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class ysa extends TimeAnimator {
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
                ysa ysaVar = ysa.this;
                int i2 = ysaVar.a;
                if (i2 > 0 && (i = ysaVar.b) > 0) {
                    int i3 = i2 - 1;
                    ysaVar.a = i3;
                    if (ysaVar.c != null) {
                        float[] fArr = ysaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = ysaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = ysaVar.e;
                            float f = fArr2[0];
                            ysaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            ysaVar.c.onAnimationUpdate(ysaVar);
                            return;
                        }
                        ysaVar.end();
                        return;
                    }
                    return;
                }
                ysaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / hm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
