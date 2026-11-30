package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x36 implements wd2 {
    public final gk3 a;
    public final int b;

    public x36(gk3 gk3Var, int i) {
        this.a = gk3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        lq7.f(this.b).k(lq7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
