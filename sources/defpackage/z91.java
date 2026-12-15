package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class z91 implements View.OnClickListener {
    public final byte a;
    public final wa1 b;

    public z91(wa1 wa1Var, byte b) {
        this.a = b;
        this.b = wa1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                wa1 wa1Var = this.b;
                ze2 g1 = wa1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = wa1Var.getMessagesController().M0(l);
                wa1Var.M = M0;
                if (g1 != null) {
                    hvc.l(M0, null, false, null, wa1Var.getParentActivity(), wa1Var, wa1Var.getAccountInstance());
                    return;
                }
                wa1Var.N = l;
                wa1Var.getMessagesController().e3(0, l.longValue(), true);
                return;
            default:
                wa1.l0(this.b);
                return;
        }
    }
}
