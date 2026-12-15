package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z4d implements zmc {
    public final byte a;
    public final d5d b;

    public z4d(d5d d5dVar, byte b) {
        this.a = b;
        this.b = d5dVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        d5d d5dVar = this.b;
        switch (b) {
            case 0:
                d5dVar.g0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!d5dVar.isFinished && (n7Var = d5dVar.O) != null) {
                    if (user == null) {
                        bm.f3(new a5d(d5dVar, (byte) 1));
                        return;
                    }
                    bm.w1(n7Var);
                    d5dVar.n0(null, user);
                    return;
                }
                return;
        }
    }
}
