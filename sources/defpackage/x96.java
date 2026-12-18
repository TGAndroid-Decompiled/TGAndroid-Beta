package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class x96 implements m8, uvc {
    public final ra6 a;

    public x96(ra6 ra6Var) {
        this.a = ra6Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        ga6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        ra6 ra6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ra6Var = this.a).v1) != null && o8Var.isShowing()) {
            ra6Var.v1.d(true);
        }
    }
}
