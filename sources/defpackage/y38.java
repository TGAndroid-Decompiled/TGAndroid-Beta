package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y38 implements Runnable {
    public final byte a;
    public final a48 b;

    public y38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = a48Var.q1;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                return;
            case 1:
                f1b f1bVar = a48Var.m1;
                if (f1bVar != null) {
                    f1bVar.run();
                }
                a48Var.dismiss();
                return;
            default:
                int i = a48Var.a;
                String str = a48Var.k1.slug;
                HashMap hashMap = d38.a;
                cn7 c0 = cn7.c0(i);
                c0.a.b(new fk7(c0, str, (byte) 14));
                return;
        }
    }
}
