package defpackage;
public final class z90 {
    public final Integer a;
    public final Object b;
    public final gr8 c;
    public final ta0 d;

    public z90(Integer num, Object obj, gr8 gr8Var, ta0 ta0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = gr8Var;
            this.d = ta0Var;
            return;
        }
        s5d.j("Null payload");
        throw null;
    }

    public static z90 a(Object obj) {
        return new z90(null, obj, gr8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z90) {
                z90 z90Var = (z90) obj;
                Integer num = z90Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(z90Var.b) && this.c.equals(z90Var.c)) {
                    ta0 ta0Var = z90Var.d;
                    ta0 ta0Var2 = this.d;
                    if (ta0Var2 == null) {
                        if (ta0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (ta0Var2.equals(ta0Var)) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        Integer num = this.a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode2 = (((((hashCode ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        ta0 ta0Var = this.d;
        if (ta0Var != null) {
            i = ta0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
