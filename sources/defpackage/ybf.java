package defpackage;
public final class ybf implements gdf {
    public gdf[] a;

    @Override
    public final boolean zza(Class cls) {
        for (gdf gdfVar : this.a) {
            if (gdfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final vff zzb(Class cls) {
        gdf[] gdfVarArr;
        String str;
        for (gdf gdfVar : this.a) {
            if (gdfVar.zza(cls)) {
                return gdfVar.zzb(cls);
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
