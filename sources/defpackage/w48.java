package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class w48 implements m8, vmc {
    public final s58 a;

    public w48(s58 s58Var) {
        this.a = s58Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        s58 s58Var = this.a;
        s58Var.Q1 = true;
        k58 e0 = s58Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        s58Var.U(e0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        s58 s58Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (s58Var = this.a).i1) != null && o8Var.isShowing()) {
            s58Var.i1.d(true);
        }
    }
}
