package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class wf6 implements Runnable {
    public final byte a;
    public final hh6 b;

    public wf6(hh6 hh6Var, byte b) {
        this.a = b;
        this.b = hh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hh6 hh6Var = this.b;
        switch (b) {
            case 0:
                hh6Var.N.m();
                return;
            case 1:
                hh6Var.O = null;
                hh6Var.P = null;
                hh6Var.o(true);
                hh6Var.e.n(null, null, hh6Var.f, null);
                fi1 fi1Var = hh6Var.n;
                j49 j49Var = hh6Var.K;
                fi1Var.setAnimation(j49Var);
                j49Var.H(0);
                hh6Var.M = true;
                return;
            case 2:
                hh6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = hh6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    gl.F3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
