package defpackage;
public final class znf implements cof {
    public final cof[] a;

    public znf(cof... cofVarArr) {
        this.a = cofVarArr;
    }

    @Override
    public final rof zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            cof cofVar = this.a[i];
            if (cofVar.zzc(cls)) {
                return cofVar.zzb(cls);
            }
        }
        xjc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
