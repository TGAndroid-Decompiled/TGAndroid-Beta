package defpackage;

import java.util.Map;
public final class wt5 extends saa {
    public final Map K;
    public xx3 L;

    public wt5(t63 t63Var, fy3 fy3Var, cy3 cy3Var, Map map) {
        super(t63Var, fy3Var, cy3Var);
        this.K = map;
    }

    @Override
    public final cx4 q(cx4 cx4Var) {
        xx3 xx3Var;
        xx3 xx3Var2 = this.L;
        if (xx3Var2 == null) {
            xx3Var2 = cx4Var.x;
        }
        if (xx3Var2 != null && (xx3Var = (xx3) this.K.get(xx3Var2.c)) != null) {
            xx3Var2 = xx3Var;
        }
        mt7 mt7Var = cx4Var.m;
        mt7 mt7Var2 = null;
        if (mt7Var != null) {
            kt7[] kt7VarArr = mt7Var.a;
            int length = kt7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    kt7 kt7Var = kt7VarArr[i];
                    if ((kt7Var instanceof z39) && "com.apple.streaming.transportStreamTimestamp".equals(((z39) kt7Var).b)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                if (length != 1) {
                    kt7[] kt7VarArr2 = new kt7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            kt7VarArr2[i2 < i ? i2 : i2 - 1] = kt7VarArr[i2];
                        }
                    }
                    mt7Var2 = new mt7(kt7VarArr2);
                }
            }
            if (xx3Var2 == cx4Var.x || mt7Var != cx4Var.m) {
                bx4 a = cx4Var.a();
                a.w = xx3Var2;
                a.l = mt7Var;
                cx4Var = new cx4(a);
            }
            return super.q(cx4Var);
        }
        mt7Var = mt7Var2;
        if (xx3Var2 == cx4Var.x) {
        }
        bx4 a2 = cx4Var.a();
        a2.w = xx3Var2;
        a2.l = mt7Var;
        cx4Var = new cx4(a2);
        return super.q(cx4Var);
    }
}
