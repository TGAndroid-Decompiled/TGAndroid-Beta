package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zz7 implements Runnable {
    public final byte a;
    public final b08 b;

    public zz7(b08 b08Var, byte b) {
        this.a = b;
        this.b = b08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b08 b08Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = b08Var.n1;
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                return;
            case 1:
                yya yyaVar = b08Var.j1;
                if (yyaVar != null) {
                    yyaVar.run();
                }
                b08Var.dismiss();
                return;
            default:
                int i = b08Var.a;
                String str = b08Var.h1.slug;
                HashMap hashMap = jz7.a;
                gk7 a0 = gk7.a0(i);
                a0.a.b(new od7(a0, str, (byte) 28));
                return;
        }
    }
}
