package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yn1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final TLRPC.User c;

    public yn1(cv1 cv1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.presentFragment(cv1.ga(user.id));
                return;
            default:
                cv1Var.Ca(user);
                return;
        }
    }
}
