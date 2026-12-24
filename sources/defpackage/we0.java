package defpackage;

import org.telegram.tgnet.TLRPC;
public final class we0 implements oy2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public we0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = null;
        boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                xe0 xe0Var = (xe0) obj3;
                se0 se0Var = (se0) obj2;
                ye0[] ye0VarArr = se0Var.i;
                ue0 ue0Var = se0Var.j;
                if (!xe0Var.I) {
                    if (obj instanceof TLRPC.UserFull) {
                        xe0Var.a(se0.c((TLRPC.User) ue0Var.c, (TLRPC.UserFull) obj, ye0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        xe0Var.a(se0.a((TLRPC.Chat) ue0Var.c, (TLRPC.ChatFull) obj, ye0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                kyc kycVar = (kyc) obj2;
                bl0 bl0Var = (bl0) obj;
                if (((bl0) obj3).a == 0) {
                    cn.g3(new iq0(kycVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                sq0 sq0Var = (sq0) obj2;
                bl0 bl0Var2 = (bl0) obj;
                if (((bl0) obj3).a == 0) {
                    cn.g3(new h00(sq0Var, (byte) 19));
                    return;
                }
                return;
            case 3:
                ((xub) obj3).p0((vn8) obj2, (Integer) obj);
                return;
            case 4:
                g55 g55Var = (g55) obj2;
                bl0 bl0Var3 = (bl0) obj;
                int i = ((bl0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = yk0.i(i);
                }
                cn.g3(new f57(g55Var, z, str, (byte) 28));
                return;
            default:
                ej2 ej2Var = (ej2) obj2;
                bl0 bl0Var4 = (bl0) obj;
                int i2 = ((bl0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = yk0.i(i2);
                }
                cn.g3(new f57(ej2Var, z, str, (byte) 29));
                return;
        }
    }
}
