package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class xm6 implements Runnable {
    public final byte a;
    public final ym6 b;

    public xm6(ym6 ym6Var, byte b) {
        this.a = b;
        this.b = ym6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym6 ym6Var = this.b;
        switch (b) {
            case 0:
                db9 db9Var = ym6Var.h;
                db9Var.getAnimatedDrawable().J(0, false, false);
                db9Var.d();
                EditTextBoldCursor editTextBoldCursor = ym6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                ym6Var.b.requestFocus();
                return;
        }
    }
}
