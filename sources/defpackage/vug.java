package defpackage;
public final class vug implements nwg {
    public nwg[] a;

    @Override
    public final boolean zza(Class cls) {
        for (nwg nwgVar : this.a) {
            if (nwgVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final d0h zzb(Class cls) {
        nwg[] nwgVarArr;
        String str;
        for (nwg nwgVar : this.a) {
            if (nwgVar.zza(cls)) {
                return nwgVar.zzb(cls);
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
