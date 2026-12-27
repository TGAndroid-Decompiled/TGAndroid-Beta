package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class yb1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final pj6 b;
    public final String c;

    public yb1(AtomicBoolean atomicBoolean, pj6 pj6Var, String str) {
        this.a = atomicBoolean;
        this.b = pj6Var;
        this.c = str;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        AtomicBoolean atomicBoolean = this.a;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            this.b.setText(this.c);
        }
    }
}
