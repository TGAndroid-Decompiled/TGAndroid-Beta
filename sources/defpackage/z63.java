package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class z63 extends AnimatorListenerAdapter {
    public final byte a;
    public final b73 b;

    public z63(b73 b73Var, byte b) {
        this.a = b;
        this.b = b73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b73 b73Var = this.b;
        switch (b) {
            case 0:
                b73Var.f();
                return;
            default:
                b73Var.a(false);
                b73Var.j = 0.0f;
                vc9 vc9Var = b73Var.n;
                vc9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                vc9Var.setSkipDraw(false);
                b73Var.c.setVisibility(8);
                b73Var.f();
                return;
        }
    }
}
