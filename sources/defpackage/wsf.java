package defpackage;
public final class wsf implements zsf {
    public final zsf[] a;

    public wsf(zsf... zsfVarArr) {
        this.a = zsfVarArr;
    }

    @Override
    public final otf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            zsf zsfVar = this.a[i];
            if (zsfVar.zzc(cls)) {
                return zsfVar.zzb(cls);
            }
        }
        ucc.f("No factory is available for message type: ".concat(cls.getName()));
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
