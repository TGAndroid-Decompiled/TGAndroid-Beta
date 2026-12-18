package defpackage;
public final class yy implements nc9 {
    public final byte a;

    public yy(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return nc9.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nc9) {
                nc9 nc9Var = (nc9) obj;
                if (this.a == nc9Var.tag() && mc9.a.equals(nc9Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (mc9.a.hashCode() ^ 2041407134);
    }

    @Override
    public final mc9 intEncoding() {
        return mc9.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + mc9.a + ')';
    }
}
