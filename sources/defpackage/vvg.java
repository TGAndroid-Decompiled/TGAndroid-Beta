package defpackage;
public abstract class vvg {
    public static s21 a(int i, q21 q21Var, int i2) {
        int i3 = i2 & 2;
        q21 q21Var2 = q21.a;
        if (i3 != 0) {
            q21Var = q21Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (q21Var == q21Var2) {
                            return new s21(i);
                        }
                        return new ou2(i, q21Var);
                    }
                    return new s21(Integer.MAX_VALUE);
                } else if (q21Var == q21Var2) {
                    return new s21(0);
                } else {
                    return new ou2(1, q21Var);
                }
            } else if (q21Var == q21Var2) {
                return new ou2(1, q21.b);
            } else {
                ji6.l("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (q21Var == q21Var2) {
            og1.p.getClass();
            return new s21(ng1.b);
        } else {
            return new ou2(1, q21Var);
        }
    }
}
