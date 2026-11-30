package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y18 implements Runnable {
    public final byte a;
    public final k28 b;

    public y18(k28 k28Var, byte b) {
        this.a = b;
        this.b = k28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k28 k28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = k28Var.r;
                if (!k28Var.Q && k28Var.isAttachedToWindow() && k28Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    hl.F3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(k28Var.b0, 0.0f);
                k28Var.T = ofFloat;
                ofFloat.addUpdateListener(new z18(k28Var, (byte) 0));
                ofFloat.addListener(new cf5(k28Var, (byte) 23));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(v43.h);
                ofFloat.start();
                return;
        }
    }
}
