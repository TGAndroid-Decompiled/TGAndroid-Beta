package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class zr6 implements Runnable {
    public final byte a;
    public final nt6 b;

    public zr6(nt6 nt6Var, byte b) {
        this.a = b;
        this.b = nt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt6 nt6Var = this.b;
        switch (b) {
            case 0:
                nt6Var.R.m();
                return;
            case 1:
                nt6Var.S = null;
                nt6Var.T = null;
                nt6Var.o(true);
                nt6Var.e.m(null, null, nt6Var.f, null);
                fl1 fl1Var = nt6Var.n;
                vi9 vi9Var = nt6Var.O;
                fl1Var.setAnimation(vi9Var);
                vi9Var.I(0);
                nt6Var.Q = true;
                return;
            case 2:
                nt6Var.Q = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = nt6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cn.I3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
