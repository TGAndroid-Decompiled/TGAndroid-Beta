package defpackage;
public final class xa0 extends ga4 {
    public final Integer a;

    public xa0(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ga4)) {
            return false;
        }
        Integer num = this.a;
        xa0 xa0Var = (xa0) ((ga4) obj);
        if (num == null) {
            if (xa0Var.a == null) {
                return true;
            }
            return false;
        }
        return num.equals(xa0Var.a);
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return 1000003 ^ hashCode;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.a + "}";
    }
}
