package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wf8 implements re8 {
    public final v30 a;

    public wf8(v30 v30Var) {
        this.a = v30Var;
    }

    public final void a() {
        gw1 gw1Var;
        TLRPC.Chat chat;
        zf8 zf8Var = (zf8) this.a.e;
        if (zf8Var.J && (gw1Var = zf8Var.V) != null && (chat = gw1Var.e) != null && !se2.N(chat) && chat.slowmode_enabled && zf8Var.X != 2) {
            xj.r0(zf8Var, fg6.M0(2131744983, null), fg6.M0(2131744976, null), null);
            if (zf8Var.X == 1) {
                zf8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void c(se8 se8Var) {
        boolean z;
        int intValue = ((Integer) se8Var.getTag()).intValue();
        zf8 zf8Var = (zf8) this.a.e;
        ss6 ss6Var = zf8Var.K;
        int i = -1;
        int i2 = 1;
        if (ss6Var != null) {
            ct6 ct6Var = (ct6) ss6Var.e.get(intValue);
            boolean containsKey = zf8Var.b.containsKey(Integer.valueOf(ct6Var.C));
            z = !containsKey;
            if (!containsKey && zf8Var.I > 0 && zf8Var.b.size() >= zf8Var.I) {
                a();
                return;
            }
            if (zf8Var.e && !containsKey) {
                i = zf8Var.c.size();
            }
            se8Var.c(i, z, true);
            zf8Var.b0(intValue, ct6Var);
        } else {
            ul.v1(zf8Var.getParentActivity().getCurrentFocus());
            gt6 gt6Var = (gt6) zf8Var.f.get(intValue);
            boolean containsKey2 = zf8Var.b.containsKey(gt6Var.B);
            z = !containsKey2;
            if (!containsKey2 && zf8Var.I > 0 && zf8Var.b.size() >= zf8Var.I) {
                a();
                return;
            }
            if (zf8Var.e && !containsKey2) {
                i = zf8Var.c.size();
            }
            se8Var.c(i, z, true);
            zf8Var.b0(intValue, gt6Var);
        }
        if (!z) {
            i2 = 2;
        }
        zf8Var.n0(i2);
        zf8Var.t0.g();
    }
}
