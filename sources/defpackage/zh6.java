package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class zh6 implements Runnable {
    public final byte a;
    public final kj6 b;

    public zh6(kj6 kj6Var, byte b) {
        this.a = b;
        this.b = kj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                kj6Var.N.m();
                return;
            case 1:
                kj6Var.O = null;
                kj6Var.P = null;
                kj6Var.o(true);
                kj6Var.e.n(null, null, kj6Var.f, null);
                ri1 ri1Var = kj6Var.n;
                r69 r69Var = kj6Var.K;
                ri1Var.setAnimation(r69Var);
                r69Var.H(0);
                kj6Var.M = true;
                return;
            case 2:
                kj6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = kj6Var.c;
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
