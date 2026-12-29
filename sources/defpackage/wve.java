package defpackage;

import org.telegram.ui.ActionBar.e;
public final class wve implements Runnable {
    public final byte a;
    public final cwe b;

    public wve(cwe cweVar, byte b) {
        this.a = b;
        this.b = cweVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cwe cweVar = this.b;
        switch (b) {
            case 0:
                new dv8((e) cweVar, 11, false).show();
                return;
            default:
                cweVar.e.requestFocus();
                nm.J3(cweVar.e);
                return;
        }
    }
}
