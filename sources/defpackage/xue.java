package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class xue extends AnimatorListenerAdapter {
    public final yue a;

    public xue(yue yueVar) {
        this.a = yueVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        yue yueVar = this.a;
        yueVar.e = yueVar.c;
        yueVar.f = yueVar.d;
        SecureRandom secureRandom = Utilities.b;
        yueVar.c = an.M(12.0f) + secureRandom.nextInt(an.M(16.0f));
        yueVar.d = an.M(12.0f) + secureRandom.nextInt(an.M(16.0f));
        ValueAnimator valueAnimator = yueVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
