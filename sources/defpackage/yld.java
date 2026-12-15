package defpackage;
public final class yld implements bnd {
    public final byte a;

    public yld(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return bnd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bnd) {
                bnd bndVar = (bnd) obj;
                if (this.a == bndVar.zza() && tmd.a.equals(bndVar.zzb())) {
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
        return (this.a ^ 14552422) + (tmd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + tmd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final tmd zzb() {
        return tmd.a;
    }
}
