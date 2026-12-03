package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zc0 implements lv2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public zc0(Object obj, Object obj2, byte b) {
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
                ad0 ad0Var = (ad0) obj3;
                vc0 vc0Var = (vc0) obj2;
                bd0[] bd0VarArr = vc0Var.i;
                xc0 xc0Var = vc0Var.j;
                if (!ad0Var.F) {
                    if (obj instanceof TLRPC.UserFull) {
                        ad0Var.a(vc0.c((TLRPC.User) xc0Var.c, (TLRPC.UserFull) obj, bd0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        ad0Var.a(vc0.a((TLRPC.Chat) xc0Var.c, (TLRPC.ChatFull) obj, bd0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                pic picVar = (pic) obj2;
                ej0 ej0Var = (ej0) obj;
                if (((ej0) obj3).a == 0) {
                    ol.d3(new go0(picVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                qo0 qo0Var = (qo0) obj2;
                ej0 ej0Var2 = (ej0) obj;
                if (((ej0) obj3).a == 0) {
                    ol.d3(new e00(qo0Var, (byte) 17));
                    return;
                }
                return;
            case 3:
                ((rgb) obj3).x0((zb8) obj2, (Integer) obj);
                return;
            case 4:
                qy4 qy4Var = (qy4) obj2;
                ej0 ej0Var3 = (ej0) obj;
                int i = ((ej0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = aj0.i(i);
                }
                ol.d3(new rv6(qy4Var, z, str, (byte) 24));
                return;
            default:
                gg2 gg2Var = (gg2) obj2;
                ej0 ej0Var4 = (ej0) obj;
                int i2 = ((ej0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = aj0.i(i2);
                }
                ol.d3(new rv6(gg2Var, z, str, (byte) 25));
                return;
        }
    }
}
