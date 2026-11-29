package defpackage;
public final class wy implements cz8 {
    public final byte a;

    public wy(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return cz8.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cz8) {
                cz8 cz8Var = (cz8) obj;
                if (this.a == cz8Var.tag() && bz8.a.equals(cz8Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (bz8.a.hashCode() ^ 2041407134);
    }

    @Override
    public final bz8 intEncoding() {
        return bz8.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + bz8.a + ')';
    }
}
