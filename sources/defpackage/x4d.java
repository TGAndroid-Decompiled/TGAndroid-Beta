package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x4d implements xmc {
    public final byte a;
    public final b5d b;

    public x4d(b5d b5dVar, byte b) {
        this.a = b;
        this.b = b5dVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        b5d b5dVar = this.b;
        switch (b) {
            case 0:
                b5dVar.g0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!b5dVar.isFinished && (n7Var = b5dVar.O) != null) {
                    if (user == null) {
                        bm.f3(new y4d(b5dVar, (byte) 1));
                        return;
                    }
                    bm.w1(n7Var);
                    b5dVar.n0(null, user);
                    return;
                }
                return;
        }
    }
}
