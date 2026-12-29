package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class zn6 implements Runnable {
    public final byte a;
    public final bo6 b;

    public zn6(bo6 bo6Var, byte b) {
        this.a = b;
        this.b = bo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bo6 bo6Var = this.b;
        switch (b) {
            case 0:
                lc9 lc9Var = bo6Var.h;
                lc9Var.getAnimatedDrawable().J(0, false, false);
                lc9Var.d();
                EditTextBoldCursor editTextBoldCursor = bo6Var.b;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                return;
            default:
                bo6Var.b.requestFocus();
                return;
        }
    }
}
