package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class wpd implements ValueAnimator.AnimatorUpdateListener {
    public final cqd a;
    public final rqd b;
    public final rqd c;
    public final int d;
    public final View e;

    public wpd(cqd cqdVar, rqd rqdVar, rqd rqdVar2, int i, View view) {
        this.a = cqdVar;
        this.b = rqdVar;
        this.c = rqdVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        hqd dqdVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        cqd cqdVar = this.a;
        bqd bqdVar = cqdVar.a;
        bqdVar.d(animatedFraction);
        float b = bqdVar.b();
        PathInterpolator pathInterpolator = ypd.e;
        int i = Build.VERSION.SDK_INT;
        rqd rqdVar = this.b;
        if (i >= 34) {
            dqdVar = new gqd(rqdVar);
        } else if (i >= 30) {
            dqdVar = new fqd(rqdVar);
        } else if (i >= 29) {
            dqdVar = new eqd(rqdVar);
        } else {
            dqdVar = new dqd(rqdVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            oqd oqdVar = rqdVar.a;
            if (i3 == 0) {
                dqdVar.c(i2, oqdVar.f(i2));
            } else {
                b36 f = oqdVar.f(i2);
                b36 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                dqdVar.c(i2, rqd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        ypd.g(this.e, dqdVar.b(), Collections.singletonList(cqdVar));
    }
}
