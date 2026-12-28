package defpackage;
public final class wuh implements fwh {
    public fwh[] a;

    @Override
    public final boolean zza(Class cls) {
        for (fwh fwhVar : this.a) {
            if (fwhVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final tyh zzb(Class cls) {
        fwh[] fwhVarArr;
        String str;
        for (fwh fwhVar : this.a) {
            if (fwhVar.zza(cls)) {
                return fwhVar.zzb(cls);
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
