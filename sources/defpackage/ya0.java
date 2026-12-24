package defpackage;
public final class ya0 {
    public final Integer a;
    public final Object b;
    public final fx8 c;
    public final sb0 d;

    public ya0(Integer num, Object obj, fx8 fx8Var, sb0 sb0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = fx8Var;
            this.d = sb0Var;
            return;
        }
        hed.e("Null payload");
        throw null;
    }

    public static ya0 a(Object obj) {
        return new ya0(null, obj, fx8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ya0) {
                ya0 ya0Var = (ya0) obj;
                Integer num = ya0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(ya0Var.b) && this.c.equals(ya0Var.c)) {
                    sb0 sb0Var = ya0Var.d;
                    sb0 sb0Var2 = this.d;
                    if (sb0Var2 == null) {
                        if (sb0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (sb0Var2.equals(sb0Var)) {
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
        sb0 sb0Var = this.d;
        if (sb0Var != null) {
            i = sb0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
