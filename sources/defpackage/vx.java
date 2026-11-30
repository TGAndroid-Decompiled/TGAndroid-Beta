package defpackage;
public final class vx implements c09 {
    public final byte a;

    public vx(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return c09.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c09) {
                c09 c09Var = (c09) obj;
                if (this.a == c09Var.tag() && b09.a.equals(c09Var.intEncoding())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int hashCode() {
        return (this.a ^ 14552422) + (b09.a.hashCode() ^ 2041407134);
    }

    @Override
    public final b09 intEncoding() {
        return b09.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + b09.a + ')';
    }
}
