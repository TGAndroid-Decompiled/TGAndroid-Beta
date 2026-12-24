package defpackage;
public final class xbf implements fdf {
    public fdf[] a;

    @Override
    public final boolean zza(Class cls) {
        for (fdf fdfVar : this.a) {
            if (fdfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final uff zzb(Class cls) {
        fdf[] fdfVarArr;
        String str;
        for (fdf fdfVar : this.a) {
            if (fdfVar.zza(cls)) {
                return fdfVar.zzb(cls);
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
