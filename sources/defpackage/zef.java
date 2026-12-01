package defpackage;
public final class zef extends zof {
    private static final zef zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? zofVar = new zof();
        zzb = zofVar;
        zof.e(zef.class, zofVar);
    }

    public static xef l() {
        return (xef) zzb.j();
    }

    public static void m(zef zefVar, int i) {
        zefVar.zzd |= 2;
        zefVar.zzf = i;
    }

    public static void n(zef zefVar, int i) {
        zefVar.zze = i - 1;
        zefVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, zof zofVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new yof(zzb);
                }
                return new zof();
            }
            return new wqf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", tff.y, "zzf"});
        }
        return (byte) 1;
    }
}
