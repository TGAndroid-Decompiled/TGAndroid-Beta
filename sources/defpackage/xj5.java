package defpackage;

import java.util.Map;
public final class xj5 extends pw9 {
    public final Map K;
    public ur3 L;

    public xj5(wz6 wz6Var, cs3 cs3Var, zr3 zr3Var, Map map) {
        super(wz6Var, cs3Var, zr3Var);
        this.K = map;
    }

    @Override
    public final np4 q(np4 np4Var) {
        ur3 ur3Var;
        ur3 ur3Var2 = this.L;
        if (ur3Var2 == null) {
            ur3Var2 = np4Var.x;
        }
        if (ur3Var2 != null && (ur3Var = (ur3) this.K.get(ur3Var2.c)) != null) {
            ur3Var2 = ur3Var;
        }
        fi7 fi7Var = np4Var.m;
        fi7 fi7Var2 = null;
        if (fi7Var != null) {
            di7[] di7VarArr = fi7Var.a;
            int length = di7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    di7 di7Var = di7VarArr[i];
                    if ((di7Var instanceof lq8) && "com.apple.streaming.transportStreamTimestamp".equals(((lq8) di7Var).b)) {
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
                    di7[] di7VarArr2 = new di7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            di7VarArr2[i2 < i ? i2 : i2 - 1] = di7VarArr[i2];
                        }
                    }
                    fi7Var2 = new fi7(di7VarArr2);
                }
            }
            if (ur3Var2 == np4Var.x || fi7Var != np4Var.m) {
                mp4 a = np4Var.a();
                a.w = ur3Var2;
                a.l = fi7Var;
                np4Var = new np4(a);
            }
            return super.q(np4Var);
        }
        fi7Var = fi7Var2;
        if (ur3Var2 == np4Var.x) {
        }
        mp4 a2 = np4Var.a();
        a2.w = ur3Var2;
        a2.l = fi7Var;
        np4Var = new np4(a2);
        return super.q(np4Var);
    }
}
