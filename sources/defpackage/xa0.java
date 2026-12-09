package defpackage;
public final class xa0 {
    public final Integer a;
    public final Object b;
    public final su8 c;
    public final rb0 d;

    public xa0(Integer num, Object obj, su8 su8Var, rb0 rb0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = su8Var;
            this.d = rb0Var;
            return;
        }
        c9d.i("Null payload");
        throw null;
    }

    public static xa0 a(Object obj) {
        return new xa0(null, obj, su8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof xa0) {
                xa0 xa0Var = (xa0) obj;
                Integer num = xa0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(xa0Var.b) && this.c.equals(xa0Var.c)) {
                    rb0 rb0Var = xa0Var.d;
                    rb0 rb0Var2 = this.d;
                    if (rb0Var2 == null) {
                        if (rb0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (rb0Var2.equals(rb0Var)) {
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
        rb0 rb0Var = this.d;
        if (rb0Var != null) {
            i = rb0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
