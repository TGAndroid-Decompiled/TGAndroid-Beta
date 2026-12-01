package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class yh6 implements Runnable {
    public final byte a;
    public final jj6 b;

    public yh6(jj6 jj6Var, byte b) {
        this.a = b;
        this.b = jj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                jj6Var.N.m();
                return;
            case 1:
                jj6Var.O = null;
                jj6Var.P = null;
                jj6Var.o(true);
                jj6Var.e.n(null, null, jj6Var.f, null);
                ri1 ri1Var = jj6Var.n;
                o69 o69Var = jj6Var.K;
                ri1Var.setAnimation(o69Var);
                o69Var.H(0);
                jj6Var.M = true;
                return;
            case 2:
                jj6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = jj6Var.c;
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
