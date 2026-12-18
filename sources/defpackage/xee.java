package defpackage;
public final class xee implements pge {
    public pge[] a;

    @Override
    public final boolean zza(Class cls) {
        for (pge pgeVar : this.a) {
            if (pgeVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final fke zzb(Class cls) {
        pge[] pgeVarArr;
        String str;
        for (pge pgeVar : this.a) {
            if (pgeVar.zza(cls)) {
                return pgeVar.zzb(cls);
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
