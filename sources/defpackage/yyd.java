package defpackage;
public final class yyd implements g0e {
    public final byte a;

    public yyd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return g0e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g0e) {
                g0e g0eVar = (g0e) obj;
                if (this.a == g0eVar.zza() && a0e.a.equals(g0eVar.zzb())) {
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
        return (this.a ^ 14552422) + (a0e.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + a0e.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final a0e zzb() {
        return a0e.a;
    }
}
