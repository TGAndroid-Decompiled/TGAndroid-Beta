package defpackage;
public final class zwd implements hyd {
    public final byte a;

    public zwd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return hyd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hyd) {
                hyd hydVar = (hyd) obj;
                if (this.a == hydVar.zza() && byd.a.equals(hydVar.zzb())) {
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
        return (this.a ^ 14552422) + (byd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + byd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final byd zzb() {
        return byd.a;
    }
}
