package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class xvc extends AnimatorListenerAdapter {
    public final yvc a;

    public xvc(yvc yvcVar) {
        this.a = yvcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        yvc yvcVar = this.a;
        yvcVar.e = yvcVar.c;
        yvcVar.f = yvcVar.d;
        SecureRandom secureRandom = Utilities.b;
        yvcVar.c = pl.M(12.0f) + secureRandom.nextInt(pl.M(16.0f));
        yvcVar.d = pl.M(12.0f) + secureRandom.nextInt(pl.M(16.0f));
        ValueAnimator valueAnimator = yvcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
