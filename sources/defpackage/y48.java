package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class y48 implements m8, ymc {
    public final u58 a;

    public y48(u58 u58Var) {
        this.a = u58Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        u58 u58Var = this.a;
        u58Var.Q1 = true;
        m58 e0 = u58Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        u58Var.U(e0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        u58 u58Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (u58Var = this.a).i1) != null && o8Var.isShowing()) {
            u58Var.i1.d(true);
        }
    }
}
