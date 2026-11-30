package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w08 extends AnimatorListenerAdapter {
    public final byte a;
    public final x08 b;

    public w08(x08 x08Var, byte b) {
        this.a = b;
        this.b = x08Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        x08 x08Var = this.b;
        switch (b) {
            case 0:
                e18 e18Var = x08Var.d;
                if (!e18Var.Q) {
                    e18Var.b0 = 1.0f;
                    e18Var.h(1.0f);
                    return;
                }
                return;
            default:
                e18 e18Var2 = x08Var.d;
                if (!e18Var2.Q) {
                    sh5 sh5Var = x08Var.c;
                    if (sh5Var != null) {
                        sh5Var.run();
                    }
                    if (kha.q == 1 && e18Var2.y.getVisibility() != 0 && (editTextBoldCursor = e18Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(e18Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
