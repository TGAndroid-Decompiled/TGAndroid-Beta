package defpackage;
public final class wzd implements d1e {
    public final byte a;

    public wzd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return d1e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d1e) {
                d1e d1eVar = (d1e) obj;
                if (this.a == d1eVar.zza() && x0e.a.equals(d1eVar.zzb())) {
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
        return (this.a ^ 14552422) + (x0e.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + x0e.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final x0e zzb() {
        return x0e.a;
    }
}
