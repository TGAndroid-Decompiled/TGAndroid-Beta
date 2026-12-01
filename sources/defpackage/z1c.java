package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z1c extends AnimatorListenerAdapter {
    public final byte a;
    public final a2c b;

    public z1c(a2c a2cVar, byte b) {
        this.a = b;
        this.b = a2cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a2c a2cVar = this.b;
        switch (b) {
            case 0:
                a2cVar.b.s.setVisibility(8);
                return;
            default:
                a2cVar.b.a.setVisibility(8);
                return;
        }
    }
}
