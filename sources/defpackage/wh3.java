package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wh3 implements ml3, jw2 {
    public final ai3 a;

    public wh3(ai3 ai3Var) {
        this.a = ai3Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((oj7) arrayList.get(0)).a;
            if (vh3.D(j)) {
                ai3 ai3Var = this.a;
                ai3Var.q0(ai3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean t(sl3 sl3Var) {
        return false;
    }
}
