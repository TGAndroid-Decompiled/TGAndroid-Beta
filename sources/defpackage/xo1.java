package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xo1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final TLRPC.User c;

    public xo1(bw1 bw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.presentFragment(bw1.ga(user.id));
                return;
            default:
                bw1Var.Ca(user);
                return;
        }
    }
}
