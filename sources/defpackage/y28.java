package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y28 implements Runnable {
    public final byte a;
    public final l38 b;

    public y28(l38 l38Var, byte b) {
        this.a = b;
        this.b = l38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l38 l38Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = l38Var.r;
                if (!l38Var.Q && l38Var.isAttachedToWindow() && l38Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(l38Var.b0, 0.0f);
                l38Var.T = ofFloat;
                ofFloat.addUpdateListener(new z28(l38Var, (byte) 0));
                ofFloat.addListener(new fd5(l38Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(q53.h);
                ofFloat.start();
                return;
        }
    }
}
