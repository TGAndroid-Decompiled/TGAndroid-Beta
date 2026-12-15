package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xd7 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final TLRPC.User c;

    public xd7(oj7 oj7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.f3(user, oj7Var.m1, true, null);
                return;
            case 1:
                oj7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                oj7Var.getContactsController().a(user);
                return;
        }
    }
}
