package defpackage;
public final class yz implements fd9 {
    public final byte a;

    public yz(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return fd9.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fd9) {
                fd9 fd9Var = (fd9) obj;
                if (this.a == fd9Var.tag() && ed9.a.equals(fd9Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (ed9.a.hashCode() ^ 2041407134);
    }

    @Override
    public final ed9 intEncoding() {
        return ed9.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ed9.a + ')';
    }
}
