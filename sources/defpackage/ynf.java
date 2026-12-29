package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ynf extends AnimatorListenerAdapter {
    public final byte a;
    public final aof b;

    public ynf(aof aofVar, byte b) {
        this.a = b;
        this.b = aofVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aof aofVar = this.b;
        switch (b) {
            case 0:
                aofVar.r = 0;
                aofVar.invalidate();
                return;
            default:
                aofVar.s = 0;
                aofVar.invalidate();
                return;
        }
    }
}
