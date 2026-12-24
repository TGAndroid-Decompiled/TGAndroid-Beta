package defpackage;

import org.telegram.tgnet.TLRPC;
public final class we7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final TLRPC.User c;

    public we7(pk7 pk7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.h3(user, pk7Var.m1, true, null);
                return;
            case 1:
                pk7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                pk7Var.getContactsController().a(user);
                return;
        }
    }
}
