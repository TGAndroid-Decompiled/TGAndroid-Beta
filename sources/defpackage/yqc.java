package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class yqc extends AnimatorListenerAdapter {
    public final zqc a;

    public yqc(zqc zqcVar) {
        this.a = zqcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        zqc zqcVar = this.a;
        zqcVar.e = zqcVar.c;
        zqcVar.f = zqcVar.d;
        SecureRandom secureRandom = Utilities.b;
        zqcVar.c = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        zqcVar.d = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        ValueAnimator valueAnimator = zqcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
