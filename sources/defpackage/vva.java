package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class vva extends TimeAnimator {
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
                vva vvaVar = vva.this;
                int i2 = vvaVar.a;
                if (i2 > 0 && (i = vvaVar.b) > 0) {
                    int i3 = i2 - 1;
                    vvaVar.a = i3;
                    if (vvaVar.c != null) {
                        float[] fArr = vvaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = vvaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = vvaVar.e;
                            float f = fArr2[0];
                            vvaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            vvaVar.c.onAnimationUpdate(vvaVar);
                            return;
                        }
                        vvaVar.end();
                        return;
                    }
                    return;
                }
                vvaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / ol.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
