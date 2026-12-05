package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class y9d implements ValueAnimator.AnimatorUpdateListener {
    public final ead a;
    public final tad b;
    public final tad c;
    public final int d;
    public final View e;

    public y9d(ead eadVar, tad tadVar, tad tadVar2, int i, View view) {
        this.a = eadVar;
        this.b = tadVar;
        this.c = tadVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        jad fadVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ead eadVar = this.a;
        dad dadVar = eadVar.a;
        dadVar.d(animatedFraction);
        float b = dadVar.b();
        PathInterpolator pathInterpolator = aad.e;
        int i = Build.VERSION.SDK_INT;
        tad tadVar = this.b;
        if (i >= 34) {
            fadVar = new iad(tadVar);
        } else if (i >= 30) {
            fadVar = new had(tadVar);
        } else if (i >= 29) {
            fadVar = new gad(tadVar);
        } else {
            fadVar = new fad(tadVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            qad qadVar = tadVar.a;
            if (i3 == 0) {
                fadVar.c(i2, qadVar.f(i2));
            } else {
                nu5 f = qadVar.f(i2);
                nu5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                fadVar.c(i2, tad.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        aad.g(this.e, fadVar.b(), Collections.singletonList(eadVar));
    }
}
