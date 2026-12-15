package defpackage;
public final class wld implements zmd {
    public final byte a;

    public wld(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return zmd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zmd) {
                zmd zmdVar = (zmd) obj;
                if (this.a == zmdVar.zza() && rmd.a.equals(zmdVar.zzb())) {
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
        return (this.a ^ 14552422) + (rmd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + rmd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final rmd zzb() {
        return rmd.a;
    }
}
