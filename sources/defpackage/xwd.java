package defpackage;
public final class xwd implements pyd {
    public pyd[] a;

    @Override
    public final boolean zza(Class cls) {
        for (pyd pydVar : this.a) {
            if (pydVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final f2e zzb(Class cls) {
        pyd[] pydVarArr;
        String str;
        for (pyd pydVar : this.a) {
            if (pydVar.zza(cls)) {
                return pydVar.zzb(cls);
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
