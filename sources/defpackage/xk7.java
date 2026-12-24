package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xk7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final TLRPC.User c;

    public xk7(pq7 pq7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.j3(user, pq7Var.p1, true, null);
                return;
            case 1:
                pq7Var.m1.remove(Long.valueOf(user.id));
                return;
            default:
                pq7Var.getContactsController().a(user);
                return;
        }
    }
}
