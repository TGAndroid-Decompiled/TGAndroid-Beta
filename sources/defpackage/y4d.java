package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class y4d implements ValueAnimator.AnimatorUpdateListener {
    public final e5d a;
    public final t5d b;
    public final t5d c;
    public final int d;
    public final View e;

    public y4d(e5d e5dVar, t5d t5dVar, t5d t5dVar2, int i, View view) {
        this.a = e5dVar;
        this.b = t5dVar;
        this.c = t5dVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        j5d f5dVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        e5d e5dVar = this.a;
        d5d d5dVar = e5dVar.a;
        d5dVar.d(animatedFraction);
        float b = d5dVar.b();
        PathInterpolator pathInterpolator = a5d.e;
        int i = Build.VERSION.SDK_INT;
        t5d t5dVar = this.b;
        if (i >= 34) {
            f5dVar = new i5d(t5dVar);
        } else if (i >= 30) {
            f5dVar = new h5d(t5dVar);
        } else if (i >= 29) {
            f5dVar = new g5d(t5dVar);
        } else {
            f5dVar = new f5d(t5dVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            q5d q5dVar = t5dVar.a;
            if (i3 == 0) {
                f5dVar.c(i2, q5dVar.f(i2));
            } else {
                gs5 f = q5dVar.f(i2);
                gs5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                f5dVar.c(i2, t5d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        a5d.g(this.e, f5dVar.b(), Collections.singletonList(e5dVar));
    }
}
