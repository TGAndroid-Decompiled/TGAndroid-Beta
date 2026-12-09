package defpackage;
public final class zkd implements gmd {
    public final byte a;

    public zkd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return gmd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gmd) {
                gmd gmdVar = (gmd) obj;
                if (this.a == gmdVar.zza() && amd.a.equals(gmdVar.zzb())) {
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
        return (this.a ^ 14552422) + (amd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + amd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final amd zzb() {
        return amd.a;
    }
}
