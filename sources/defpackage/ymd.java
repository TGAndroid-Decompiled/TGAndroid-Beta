package defpackage;
public final class ymd implements fod {
    public final byte a;

    public ymd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return fod.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fod) {
                fod fodVar = (fod) obj;
                if (this.a == fodVar.zza() && znd.a.equals(fodVar.zzb())) {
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
        return (this.a ^ 14552422) + (znd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + znd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final znd zzb() {
        return znd.a;
    }
}
