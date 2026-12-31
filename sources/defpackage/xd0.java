package defpackage;
public final class xd0 implements au2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public xd0(Object obj, Object obj2, byte b) {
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
                yd0 yd0Var = (yd0) obj3;
                ud0 ud0Var = (ud0) obj2;
                zd0[] zd0VarArr = ud0Var.i;
                td0 td0Var = ud0Var.j;
                if (!yd0Var.I) {
                    if (obj instanceof t8d) {
                        yd0Var.a(ud0.c((s8d) td0Var.c, (t8d) obj, zd0VarArr));
                        return;
                    } else if (obj instanceof lqb) {
                        yd0Var.a(ud0.a((iqb) td0Var.c, (lqb) obj, zd0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                yjf yjfVar = (yjf) obj2;
                zj0 zj0Var = (zj0) obj;
                if (((zj0) obj3).a == 0) {
                    pm.h3(new ap0(yjfVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                kp0 kp0Var = (kp0) obj2;
                zj0 zj0Var2 = (zj0) obj;
                if (((zj0) obj3).a == 0) {
                    pm.h3(new mz(kp0Var, (byte) 19));
                    return;
                }
                return;
            case 3:
                ((sdb) obj3).p0((jc8) obj2, (Integer) obj);
                return;
            case 4:
                ly4 ly4Var = (ly4) obj2;
                zj0 zj0Var3 = (zj0) obj;
                int i = ((zj0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = wj0.i(i);
                }
                pm.h3(new pv6(ly4Var, z, str, (byte) 28));
                return;
            default:
                ye2 ye2Var = (ye2) obj2;
                zj0 zj0Var4 = (zj0) obj;
                int i2 = ((zj0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = wj0.i(i2);
                }
                pm.h3(new pv6(ye2Var, z, str, (byte) 29));
                return;
        }
    }
}
