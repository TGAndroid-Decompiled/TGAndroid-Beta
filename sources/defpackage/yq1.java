package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yq1 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final TLRPC.User c;

    public yq1(wx1 wx1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.presentFragment(wx1.oa(user.id));
                return;
            default:
                wx1Var.Ka(user);
                return;
        }
    }
}
