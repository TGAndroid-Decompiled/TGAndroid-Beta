package defpackage;

import java.util.Map;
public final class ys5 extends m9a {
    public final Map K;
    public vw3 L;

    public ys5(re3 re3Var, dx3 dx3Var, ax3 ax3Var, Map map) {
        super(re3Var, dx3Var, ax3Var);
        this.K = map;
    }

    @Override
    public final ew4 q(ew4 ew4Var) {
        vw3 vw3Var;
        vw3 vw3Var2 = this.L;
        if (vw3Var2 == null) {
            vw3Var2 = ew4Var.x;
        }
        if (vw3Var2 != null && (vw3Var = (vw3) this.K.get(vw3Var2.c)) != null) {
            vw3Var2 = vw3Var;
        }
        es7 es7Var = ew4Var.m;
        es7 es7Var2 = null;
        if (es7Var != null) {
            cs7[] cs7VarArr = es7Var.a;
            int length = cs7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    cs7 cs7Var = cs7VarArr[i];
                    if ((cs7Var instanceof r29) && "com.apple.streaming.transportStreamTimestamp".equals(((r29) cs7Var).b)) {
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
                    cs7[] cs7VarArr2 = new cs7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            cs7VarArr2[i2 < i ? i2 : i2 - 1] = cs7VarArr[i2];
                        }
                    }
                    es7Var2 = new es7(cs7VarArr2);
                }
            }
            if (vw3Var2 == ew4Var.x || es7Var != ew4Var.m) {
                dw4 a = ew4Var.a();
                a.w = vw3Var2;
                a.l = es7Var;
                ew4Var = new ew4(a);
            }
            return super.q(ew4Var);
        }
        es7Var = es7Var2;
        if (vw3Var2 == ew4Var.x) {
        }
        dw4 a2 = ew4Var.a();
        a2.w = vw3Var2;
        a2.l = es7Var;
        ew4Var = new ew4(a2);
        return super.q(ew4Var);
    }
}
