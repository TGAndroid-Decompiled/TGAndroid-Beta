package defpackage;
public final class yz implements fe9 {
    public final byte a;

    public yz(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return fe9.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fe9) {
                fe9 fe9Var = (fe9) obj;
                if (this.a == fe9Var.tag() && ee9.a.equals(fe9Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (ee9.a.hashCode() ^ 2041407134);
    }

    @Override
    public final ee9 intEncoding() {
        return ee9.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ee9.a + ')';
    }
}
