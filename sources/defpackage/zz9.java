package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zz9 extends AnimatorListenerAdapter {
    public final byte a;
    public final f0a b;

    public zz9(f0a f0aVar, byte b) {
        this.a = b;
        this.b = f0aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f0a f0aVar = this.b;
        switch (b) {
            case 0:
                f0aVar.Y = null;
                return;
            case 1:
                f0aVar.V = null;
                return;
            default:
                f0aVar.p0 = null;
                return;
        }
    }
}
