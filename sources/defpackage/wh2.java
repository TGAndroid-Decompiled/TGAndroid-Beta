package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wh2 implements hp6, f3a {
    public final yh2 a;

    public wh2(yh2 yh2Var) {
        this.a = yh2Var;
    }

    @Override
    public final boolean A1(int i) {
        return true;
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final boolean c(ip6 ip6Var, boolean z) {
        int intValue = ((Integer) ip6Var.getTag()).intValue();
        yh2 yh2Var = this.a;
        TLObject E = yh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return yh2Var.E.j0((TLRPC.ChannelParticipant) E, !z, ip6Var);
        }
        return false;
    }

    @Override
    public final void o(int i) {
        yh2 yh2Var = this.a;
        zh2 zh2Var = yh2Var.E;
        if (!yh2Var.h.e()) {
            int i2 = yh2Var.r;
            yh2Var.f();
            if (yh2Var.r > i2) {
                zh2Var.D0(i2);
            }
            if (!yh2Var.s && yh2Var.r == 0 && i != 0) {
                zh2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}
