package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class zm6 implements Runnable {
    public final byte a;
    public final an6 b;

    public zm6(an6 an6Var, byte b) {
        this.a = b;
        this.b = an6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an6 an6Var = this.b;
        switch (b) {
            case 0:
                gb9 gb9Var = an6Var.h;
                gb9Var.getAnimatedDrawable().J(0, false, false);
                gb9Var.d();
                EditTextBoldCursor editTextBoldCursor = an6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                an6Var.b.requestFocus();
                return;
        }
    }
}
