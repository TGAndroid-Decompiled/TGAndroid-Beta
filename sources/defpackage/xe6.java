package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xe6 implements ai2 {
    public final gq3 a;
    public final int b;

    public xe6(gq3 gq3Var, int i) {
        this.a = gq3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        j38.f(this.b).k(j38.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
