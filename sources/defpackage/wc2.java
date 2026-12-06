package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wc2 extends ClickableSpan {
    public final TLRPC.User a;
    public final xc2 b;

    public wc2(xc2 xc2Var, TLRPC.User user) {
        this.b = xc2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        qd2 qd2Var = this.b.a;
        kd2 kd2Var = qd2Var.hb;
        if (kd2Var != null) {
            kd2Var.V(qd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
