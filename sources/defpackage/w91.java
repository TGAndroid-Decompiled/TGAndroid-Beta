package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class w91 implements View.OnClickListener {
    public final byte a;
    public final ta1 b;

    public w91(ta1 ta1Var, byte b) {
        this.a = b;
        this.b = ta1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ta1 ta1Var = this.b;
                ze2 g1 = ta1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = ta1Var.getMessagesController().M0(l);
                ta1Var.M = M0;
                if (g1 != null) {
                    syc.l(M0, null, false, null, ta1Var.getParentActivity(), ta1Var, ta1Var.getAccountInstance());
                    return;
                }
                ta1Var.N = l;
                ta1Var.getMessagesController().g3(0, l.longValue(), true);
                return;
            default:
                ta1.k0(this.b);
                return;
        }
    }
}
