package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class x98 implements Runnable {
    public final byte a;
    public final z98 b;

    public x98(z98 z98Var, byte b) {
        this.a = b;
        this.b = z98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z98 z98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = z98Var.q1;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                return;
            case 1:
                mab mabVar = z98Var.m1;
                if (mabVar != null) {
                    mabVar.run();
                }
                z98Var.dismiss();
                return;
            default:
                int i = z98Var.a;
                String str = z98Var.k1.slug;
                HashMap hashMap = b98.a;
                at7 b0 = at7.b0(i);
                b0.a.b(new vq7(b0, str, (byte) 12));
                return;
        }
    }
}
