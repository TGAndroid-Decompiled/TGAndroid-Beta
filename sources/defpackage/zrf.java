package defpackage;
public final class zrf implements euf {
    public final short a;

    public zrf(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return euf.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof euf) {
                euf eufVar = (euf) obj;
                if (this.a == eufVar.zza() && ytf.a.equals(eufVar.zzb())) {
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
        return (this.a ^ 14552422) + (ytf.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ytf.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ytf zzb() {
        return ytf.a;
    }
}
