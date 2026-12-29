package defpackage;
public abstract class yyg {
    public static t21 a(int i, r21 r21Var, int i2) {
        int i3 = i2 & 2;
        r21 r21Var2 = r21.a;
        if (i3 != 0) {
            r21Var = r21Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (r21Var == r21Var2) {
                            return new t21(i);
                        }
                        return new pu2(i, r21Var);
                    }
                    return new t21(Integer.MAX_VALUE);
                } else if (r21Var == r21Var2) {
                    return new t21(0);
                } else {
                    return new pu2(1, r21Var);
                }
            } else if (r21Var == r21Var2) {
                return new pu2(1, r21.b);
            } else {
                ej6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (r21Var == r21Var2) {
            pg1.p.getClass();
            return new t21(og1.b);
        } else {
            return new pu2(1, r21Var);
        }
    }
}
