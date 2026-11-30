package defpackage;
public final class vx implements ty8 {
    public final byte a;

    public vx(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ty8.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ty8) {
                ty8 ty8Var = (ty8) obj;
                if (this.a == ty8Var.tag() && sy8.a.equals(ty8Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (sy8.a.hashCode() ^ 2041407134);
    }

    @Override
    public final sy8 intEncoding() {
        return sy8.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + sy8.a + ')';
    }
}
