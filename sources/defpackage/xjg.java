package defpackage;
public final class xjg implements ykg {
    public final byte a;

    public xjg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ykg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ykg) {
                ykg ykgVar = (ykg) obj;
                if (this.a == ykgVar.zza() && qkg.a.equals(ykgVar.zzb())) {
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
        return (this.a ^ 14552422) + (qkg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + qkg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final qkg zzb() {
        return qkg.a;
    }
}
