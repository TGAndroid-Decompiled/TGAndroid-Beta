package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xh2 implements ip6, o3a {
    public final zh2 a;

    public xh2(zh2 zh2Var) {
        this.a = zh2Var;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final boolean c(jp6 jp6Var, boolean z) {
        int intValue = ((Integer) jp6Var.getTag()).intValue();
        zh2 zh2Var = this.a;
        TLObject E = zh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return zh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, jp6Var);
        }
        return false;
    }

    @Override
    public final void p(int i) {
        zh2 zh2Var = this.a;
        ai2 ai2Var = zh2Var.E;
        if (!zh2Var.h.e()) {
            int i2 = zh2Var.r;
            zh2Var.f();
            if (zh2Var.r > i2) {
                ai2Var.C0(i2);
            }
            if (!zh2Var.s && zh2Var.r == 0 && i != 0) {
                ai2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }
}
