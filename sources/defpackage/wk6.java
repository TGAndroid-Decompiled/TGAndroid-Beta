package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class wk6 implements Runnable {
    public final byte a;
    public final xk6 b;

    public wk6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                g99 g99Var = xk6Var.h;
                g99Var.getAnimatedDrawable().J(0, false, false);
                g99Var.d();
                EditTextBoldCursor editTextBoldCursor = xk6Var.b;
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                return;
            default:
                xk6Var.b.requestFocus();
                return;
        }
    }
}
