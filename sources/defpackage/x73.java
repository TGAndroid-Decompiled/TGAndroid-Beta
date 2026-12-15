package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class x73 extends AnimatorListenerAdapter {
    public final byte a;
    public final z73 b;

    public x73(z73 z73Var, byte b) {
        this.a = b;
        this.b = z73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z73 z73Var = this.b;
        switch (b) {
            case 0:
                z73Var.f();
                return;
            default:
                z73Var.a(false);
                z73Var.j = 0.0f;
                gd9 gd9Var = z73Var.n;
                gd9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                gd9Var.setSkipDraw(false);
                z73Var.c.setVisibility(8);
                z73Var.f();
                return;
        }
    }
}
