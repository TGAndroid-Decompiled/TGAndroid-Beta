package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class xad implements ValueAnimator.AnimatorUpdateListener {
    public final dbd a;
    public final sbd b;
    public final sbd c;
    public final int d;
    public final View e;

    public xad(dbd dbdVar, sbd sbdVar, sbd sbdVar2, int i, View view) {
        this.a = dbdVar;
        this.b = sbdVar;
        this.c = sbdVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ibd ebdVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        dbd dbdVar = this.a;
        cbd cbdVar = dbdVar.a;
        cbdVar.d(animatedFraction);
        float b = cbdVar.b();
        PathInterpolator pathInterpolator = zad.e;
        int i = Build.VERSION.SDK_INT;
        sbd sbdVar = this.b;
        if (i >= 34) {
            ebdVar = new hbd(sbdVar);
        } else if (i >= 30) {
            ebdVar = new gbd(sbdVar);
        } else if (i >= 29) {
            ebdVar = new fbd(sbdVar);
        } else {
            ebdVar = new ebd(sbdVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            pbd pbdVar = sbdVar.a;
            if (i3 == 0) {
                ebdVar.c(i2, pbdVar.f(i2));
            } else {
                yv5 f = pbdVar.f(i2);
                yv5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                ebdVar.c(i2, sbd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        zad.g(this.e, ebdVar.b(), Collections.singletonList(dbdVar));
    }
}
