package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y48 extends AnimatorListenerAdapter {
    public final byte a;
    public final z48 b;

    public y48(z48 z48Var, byte b) {
        this.a = b;
        this.b = z48Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        z48 z48Var = this.b;
        switch (b) {
            case 0:
                g58 g58Var = z48Var.d;
                if (!g58Var.T) {
                    g58Var.e0 = 1.0f;
                    g58Var.h(1.0f);
                    return;
                }
                return;
            default:
                g58 g58Var2 = z48Var.d;
                if (!g58Var2.T) {
                    b36 b36Var = z48Var.c;
                    if (b36Var != null) {
                        b36Var.run();
                    }
                    if (oia.p == 1 && g58Var2.y.getVisibility() != 0 && (editTextBoldCursor = g58Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        pm.J3(g58Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
