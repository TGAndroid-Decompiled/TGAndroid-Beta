package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class ywc extends AnimatorListenerAdapter {
    public final zwc a;

    public ywc(zwc zwcVar) {
        this.a = zwcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        zwc zwcVar = this.a;
        zwcVar.e = zwcVar.c;
        zwcVar.f = zwcVar.d;
        SecureRandom secureRandom = Utilities.b;
        zwcVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        zwcVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = zwcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
