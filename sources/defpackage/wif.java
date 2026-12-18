package defpackage;
public final class wif implements fkf {
    public fkf[] a;

    @Override
    public final boolean zza(Class cls) {
        for (fkf fkfVar : this.a) {
            if (fkfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final smf zzb(Class cls) {
        fkf[] fkfVarArr;
        String str;
        for (fkf fkfVar : this.a) {
            if (fkfVar.zza(cls)) {
                return fkfVar.zzb(cls);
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
