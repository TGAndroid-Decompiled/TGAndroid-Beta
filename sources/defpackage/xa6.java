package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class xa6 implements m8, mhe {
    public final rb6 a;

    public xa6(rb6 rb6Var) {
        this.a = rb6Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        hb6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        rb6 rb6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (rb6Var = this.a).w1) != null && o8Var.isShowing()) {
            rb6Var.w1.d(true);
        }
    }
}
