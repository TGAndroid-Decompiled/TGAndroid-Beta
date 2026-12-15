package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y18 implements Runnable {
    public final byte a;
    public final a28 b;

    public y18(a28 a28Var, byte b) {
        this.a = b;
        this.b = a28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a28 a28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = a28Var.n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 1:
                a1b a1bVar = a28Var.j1;
                if (a1bVar != null) {
                    a1bVar.run();
                }
                a28Var.dismiss();
                return;
            default:
                int i = a28Var.a;
                String str = a28Var.h1.slug;
                HashMap hashMap = d18.a;
                zl7 a0 = zl7.a0(i);
                a0.a.b(new fl7(a0, str, (byte) 1));
                return;
        }
    }
}
