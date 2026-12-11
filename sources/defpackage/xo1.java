package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xo1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final TLRPC.User c;

    public xo1(hw1 hw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.presentFragment(hw1.ha(user.id));
                return;
            default:
                hw1Var.Da(user);
                return;
        }
    }
}
