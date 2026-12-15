package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wh8 implements sg8 {
    public final t82 a;

    public wh8(t82 t82Var) {
        this.a = t82Var;
    }

    public final void a() {
        gw1 gw1Var;
        TLRPC.Chat chat;
        zh8 zh8Var = (zh8) this.a.e;
        if (zh8Var.J && (gw1Var = zh8Var.V) != null && (chat = gw1Var.e) != null && !bf2.N(chat) && chat.slowmode_enabled && zh8Var.X != 2) {
            dk.r0(zh8Var, hi6.M0(2131744944, null), hi6.M0(2131744937, null), null);
            if (zh8Var.X == 1) {
                zh8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void d(tg8 tg8Var) {
        boolean z;
        int intValue = ((Integer) tg8Var.getTag()).intValue();
        zh8 zh8Var = (zh8) this.a.e;
        iu6 iu6Var = zh8Var.K;
        int i = -1;
        int i2 = 1;
        if (iu6Var != null) {
            tu6 tu6Var = (tu6) iu6Var.e.get(intValue);
            boolean containsKey = zh8Var.b.containsKey(Integer.valueOf(tu6Var.C));
            z = !containsKey;
            if (!containsKey && zh8Var.I > 0 && zh8Var.b.size() >= zh8Var.I) {
                a();
                return;
            }
            if (zh8Var.e && !containsKey) {
                i = zh8Var.c.size();
            }
            tg8Var.d(i, z, true);
            zh8Var.c0(intValue, tu6Var);
        } else {
            bm.w1(zh8Var.getParentActivity().getCurrentFocus());
            xu6 xu6Var = (xu6) zh8Var.f.get(intValue);
            boolean containsKey2 = zh8Var.b.containsKey(xu6Var.B);
            z = !containsKey2;
            if (!containsKey2 && zh8Var.I > 0 && zh8Var.b.size() >= zh8Var.I) {
                a();
                return;
            }
            if (zh8Var.e && !containsKey2) {
                i = zh8Var.c.size();
            }
            tg8Var.d(i, z, true);
            zh8Var.c0(intValue, xu6Var);
        }
        if (!z) {
            i2 = 2;
        }
        zh8Var.o0(i2);
        zh8Var.t0.h();
    }
}
