package defpackage;
public final class xc9 extends na {
    public final ud9 c;

    public xc9(int i, ud9 ud9Var) {
        super(i, false);
        this.c = ud9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xc9.class == obj.getClass()) {
            xc9 xc9Var = (xc9) obj;
            int i = this.a;
            int i2 = xc9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                ud9 ud9Var = this.c;
                if (ud9Var != null && ud9Var.equals(xc9Var.c)) {
                    return true;
                }
                return false;
            } else if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
