package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class vyc extends AnimatorListenerAdapter {
    public final wyc a;

    public vyc(wyc wycVar) {
        this.a = wycVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        wyc wycVar = this.a;
        wycVar.e = wycVar.c;
        wycVar.f = wycVar.d;
        SecureRandom secureRandom = Utilities.b;
        wycVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        wycVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = wycVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
