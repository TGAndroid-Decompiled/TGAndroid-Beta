package defpackage;
public final class wmd implements dod {
    public final byte a;

    public wmd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return dod.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dod) {
                dod dodVar = (dod) obj;
                if (this.a == dodVar.zza() && xnd.a.equals(dodVar.zzb())) {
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
        return (this.a ^ 14552422) + (xnd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + xnd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final xnd zzb() {
        return xnd.a;
    }
}
