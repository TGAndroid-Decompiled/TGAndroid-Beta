package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xhd implements kyc {
    public final byte a;
    public final cid b;

    public xhd(cid cidVar, byte b) {
        this.a = b;
        this.b = cidVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        cid cidVar = this.b;
        switch (b) {
            case 0:
                cidVar.m0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!cidVar.isFinished && (n7Var = cidVar.R) != null) {
                    if (user == null) {
                        cn.g3(new yhd(cidVar, (byte) 1));
                        return;
                    }
                    cn.x1(n7Var);
                    cidVar.t0(null, user);
                    return;
                }
                return;
        }
    }
}
