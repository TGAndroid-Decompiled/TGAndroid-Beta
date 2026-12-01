package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class y81 implements View.OnClickListener {
    public final byte a;
    public final w91 b;

    public y81(w91 w91Var, byte b) {
        this.a = b;
        this.b = w91Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                w91 w91Var = this.b;
                yd2 g1 = w91Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = w91Var.getMessagesController().M0(l);
                w91Var.M = M0;
                if (g1 != null) {
                    dqc.l(M0, null, false, null, w91Var.getParentActivity(), w91Var, w91Var.getAccountInstance());
                    return;
                }
                w91Var.N = l;
                w91Var.getMessagesController().e3(0, l.longValue(), true);
                return;
            default:
                w91.j0(this.b);
                return;
        }
    }
}
