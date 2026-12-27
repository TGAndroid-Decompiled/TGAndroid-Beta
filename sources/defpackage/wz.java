package defpackage;
public final class wz implements be9 {
    public final byte a;

    public wz(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return be9.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof be9) {
                be9 be9Var = (be9) obj;
                if (this.a == be9Var.tag() && ae9.a.equals(be9Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (ae9.a.hashCode() ^ 2041407134);
    }

    @Override
    public final ae9 intEncoding() {
        return ae9.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ae9.a + ')';
    }
}
