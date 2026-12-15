package defpackage;
public final class wyd implements e0e {
    public final byte a;

    public wyd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return e0e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e0e) {
                e0e e0eVar = (e0e) obj;
                if (this.a == e0eVar.zza() && yzd.a.equals(e0eVar.zzb())) {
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
        return (this.a ^ 14552422) + (yzd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + yzd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final yzd zzb() {
        return yzd.a;
    }
}
