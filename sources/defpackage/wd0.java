package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wd0 implements lx2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public wd0(Object obj, Object obj2, byte b) {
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
                xd0 xd0Var = (xd0) obj3;
                sd0 sd0Var = (sd0) obj2;
                yd0[] yd0VarArr = sd0Var.i;
                ud0 ud0Var = sd0Var.j;
                if (!xd0Var.I) {
                    if (obj instanceof TLRPC.UserFull) {
                        xd0Var.a(sd0.c((TLRPC.User) ud0Var.c, (TLRPC.UserFull) obj, yd0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        xd0Var.a(sd0.a((TLRPC.Chat) ud0Var.c, (TLRPC.ChatFull) obj, yd0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                yvc yvcVar = (yvc) obj2;
                bk0 bk0Var = (bk0) obj;
                if (((bk0) obj3).a == 0) {
                    cm.f3(new ip0(yvcVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                sp0 sp0Var = (sp0) obj2;
                bk0 bk0Var2 = (bk0) obj;
                if (((bk0) obj3).a == 0) {
                    cm.f3(new a00(sp0Var, (byte) 17));
                    return;
                }
                return;
            case 3:
                ((vsb) obj3).p0((jm8) obj2, (Integer) obj);
                return;
            case 4:
                c45 c45Var = (c45) obj2;
                bk0 bk0Var3 = (bk0) obj;
                int i = ((bk0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = yj0.i(i);
                }
                cm.f3(new w37(c45Var, z, str, (byte) 27));
                return;
            default:
                ai2 ai2Var = (ai2) obj2;
                bk0 bk0Var4 = (bk0) obj;
                int i2 = ((bk0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = yj0.i(i2);
                }
                cm.f3(new w37(ai2Var, z, str, (byte) 28));
                return;
        }
    }
}
