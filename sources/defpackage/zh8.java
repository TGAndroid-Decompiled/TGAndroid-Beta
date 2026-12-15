package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zh8 implements vg8 {
    public final t82 a;

    public zh8(t82 t82Var) {
        this.a = t82Var;
    }

    public final void a() {
        gw1 gw1Var;
        TLRPC.Chat chat;
        ci8 ci8Var = (ci8) this.a.e;
        if (ci8Var.J && (gw1Var = ci8Var.V) != null && (chat = gw1Var.e) != null && !bf2.N(chat) && chat.slowmode_enabled && ci8Var.X != 2) {
            dk.r0(ci8Var, ki6.M0(2131744944, null), ki6.M0(2131744937, null), null);
            if (ci8Var.X == 1) {
                ci8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void d(wg8 wg8Var) {
        boolean z;
        int intValue = ((Integer) wg8Var.getTag()).intValue();
        ci8 ci8Var = (ci8) this.a.e;
        lu6 lu6Var = ci8Var.K;
        int i = -1;
        int i2 = 1;
        if (lu6Var != null) {
            wu6 wu6Var = (wu6) lu6Var.e.get(intValue);
            boolean containsKey = ci8Var.b.containsKey(Integer.valueOf(wu6Var.C));
            z = !containsKey;
            if (!containsKey && ci8Var.I > 0 && ci8Var.b.size() >= ci8Var.I) {
                a();
                return;
            }
            if (ci8Var.e && !containsKey) {
                i = ci8Var.c.size();
            }
            wg8Var.d(i, z, true);
            ci8Var.c0(intValue, wu6Var);
        } else {
            bm.w1(ci8Var.getParentActivity().getCurrentFocus());
            av6 av6Var = (av6) ci8Var.f.get(intValue);
            boolean containsKey2 = ci8Var.b.containsKey(av6Var.B);
            z = !containsKey2;
            if (!containsKey2 && ci8Var.I > 0 && ci8Var.b.size() >= ci8Var.I) {
                a();
                return;
            }
            if (ci8Var.e && !containsKey2) {
                i = ci8Var.c.size();
            }
            wg8Var.d(i, z, true);
            ci8Var.c0(intValue, av6Var);
        }
        if (!z) {
            i2 = 2;
        }
        ci8Var.o0(i2);
        ci8Var.t0.h();
    }
}
