package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w38 extends AnimatorListenerAdapter {
    public final byte a;
    public final x38 b;

    public w38(x38 x38Var, byte b) {
        this.a = b;
        this.b = x38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        x38 x38Var = this.b;
        switch (b) {
            case 0:
                e48 e48Var = x38Var.d;
                if (!e48Var.Q) {
                    e48Var.b0 = 1.0f;
                    e48Var.h(1.0f);
                    return;
                }
                return;
            default:
                e48 e48Var2 = x38Var.d;
                if (!e48Var2.Q) {
                    ok5 ok5Var = x38Var.c;
                    if (ok5Var != null) {
                        ok5Var.run();
                    }
                    if (mka.p == 1 && e48Var2.y.getVisibility() != 0 && (editTextBoldCursor = e48Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        ol.F3(e48Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
