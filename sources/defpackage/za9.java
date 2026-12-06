package defpackage;
public final class za9 extends ma {
    public final wb9 c;

    public za9(int i, wb9 wb9Var) {
        super(i, false);
        this.c = wb9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && za9.class == obj.getClass()) {
            za9 za9Var = (za9) obj;
            int i = this.a;
            int i2 = za9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                wb9 wb9Var = this.c;
                if (wb9Var != null && wb9Var.equals(za9Var.c)) {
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
