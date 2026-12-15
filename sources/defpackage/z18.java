package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class z18 implements Runnable {
    public final byte a;
    public final b28 b;

    public z18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = b28Var.n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 1:
                b1b b1bVar = b28Var.j1;
                if (b1bVar != null) {
                    b1bVar.run();
                }
                b28Var.dismiss();
                return;
            default:
                int i = b28Var.a;
                String str = b28Var.h1.slug;
                HashMap hashMap = e18.a;
                am7 a0 = am7.a0(i);
                a0.a.b(new gl7(a0, str, (byte) 1));
                return;
        }
    }
}
