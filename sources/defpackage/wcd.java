package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class wcd implements ValueAnimator.AnimatorUpdateListener {
    public final cdd a;
    public final rdd b;
    public final rdd c;
    public final int d;
    public final View e;

    public wcd(cdd cddVar, rdd rddVar, rdd rddVar2, int i, View view) {
        this.a = cddVar;
        this.b = rddVar;
        this.c = rddVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        hdd dddVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        cdd cddVar = this.a;
        bdd bddVar = cddVar.a;
        bddVar.d(animatedFraction);
        float b = bddVar.b();
        PathInterpolator pathInterpolator = ycd.e;
        int i = Build.VERSION.SDK_INT;
        rdd rddVar = this.b;
        if (i >= 34) {
            dddVar = new gdd(rddVar);
        } else if (i >= 30) {
            dddVar = new fdd(rddVar);
        } else if (i >= 29) {
            dddVar = new edd(rddVar);
        } else {
            dddVar = new ddd(rddVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            odd oddVar = rddVar.a;
            if (i3 == 0) {
                dddVar.c(i2, oddVar.f(i2));
            } else {
                xw5 f = oddVar.f(i2);
                xw5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                dddVar.c(i2, rdd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        ycd.g(this.e, dddVar.b(), Collections.singletonList(cddVar));
    }
}
