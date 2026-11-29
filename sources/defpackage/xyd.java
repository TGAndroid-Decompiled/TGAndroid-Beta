package defpackage;
public abstract class xyd {
    public static z11 a(int i, x11 x11Var, int i2) {
        int i3 = i2 & 2;
        x11 x11Var2 = x11.a;
        if (i3 != 0) {
            x11Var = x11Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (x11Var == x11Var2) {
                            return new z11(i);
                        }
                        return new vt2(i, x11Var);
                    }
                    return new z11(Integer.MAX_VALUE);
                } else if (x11Var == x11Var2) {
                    return new z11(0);
                } else {
                    return new vt2(1, x11Var);
                }
            } else if (x11Var == x11Var2) {
                return new vt2(1, x11.b);
            } else {
                no5.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (x11Var == x11Var2) {
            xf1.p.getClass();
            return new z11(wf1.b);
        } else {
            return new vt2(1, x11Var);
        }
    }
}
