package defpackage;
public final class xtd implements dwd {
    public final short a;

    public xtd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return dwd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dwd) {
                dwd dwdVar = (dwd) obj;
                if (this.a == dwdVar.zza() && wvd.a.equals(dwdVar.zzb())) {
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
        return (this.a ^ 14552422) + (wvd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + wvd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final wvd zzb() {
        return wvd.a;
    }
}
