package defpackage;
public final class yj9 extends na {
    public final vk9 c;

    public yj9(int i, vk9 vk9Var) {
        super(i, false);
        this.c = vk9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yj9.class == obj.getClass()) {
            yj9 yj9Var = (yj9) obj;
            int i = this.a;
            int i2 = yj9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                vk9 vk9Var = this.c;
                if (vk9Var != null && vk9Var.equals(yj9Var.c)) {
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
