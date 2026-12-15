package defpackage;
public final class wvd implements byd {
    public final short a;

    public wvd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return byd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof byd) {
                byd bydVar = (byd) obj;
                if (this.a == bydVar.zza() && vxd.a.equals(bydVar.zzb())) {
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
        return (this.a ^ 14552422) + (vxd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + vxd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final vxd zzb() {
        return vxd.a;
    }
}
