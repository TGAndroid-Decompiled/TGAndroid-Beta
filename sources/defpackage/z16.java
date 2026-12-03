package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class z16 implements k8, lic {
    public final s26 a;

    public z16(s26 s26Var) {
        this.a = s26Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        i26 g0 = this.a.g0(obj, document, true);
        if (bool.booleanValue()) {
            g0.setScale(1.5f);
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        s26 s26Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (s26Var = this.a).L1) != null && m8Var.isShowing()) {
            s26Var.L1.d(true);
        }
    }
}
