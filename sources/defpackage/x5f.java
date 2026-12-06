package defpackage;
public final class x5f implements f7f {
    public f7f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (f7f f7fVar : this.a) {
            if (f7fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final u9f zzb(Class cls) {
        f7f[] f7fVarArr;
        String str;
        for (f7f f7fVar : this.a) {
            if (f7fVar.zza(cls)) {
                return f7fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        if (name.length() != 0) {
            str = "No factory is available for message type: ".concat(name);
        } else {
            str = new String("No factory is available for message type: ");
        }
        throw new UnsupportedOperationException(str);
    }
}
