package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zd8 implements Runnable {
    public final byte a;
    public final me8 b;

    public zd8(me8 me8Var, byte b) {
        this.a = b;
        this.b = me8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        me8 me8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = me8Var.r;
                if (!me8Var.T && me8Var.isAttachedToWindow() && me8Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    cm.H3(editTextBoldCursor);
                    return;
                }
                return;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(me8Var.e0, 0.0f);
                me8Var.W = ofFloat;
                ofFloat.addUpdateListener(new ae8(me8Var, (byte) 0));
                ofFloat.addListener(new ra8(me8Var, (byte) 2));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(i83.h);
                ofFloat.start();
                return;
        }
    }
}
