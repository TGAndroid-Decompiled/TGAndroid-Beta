package defpackage;
public final class zff extends jte {
    private static final zff zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private qcf zzg;
    private cdf zzh;

    static {
        zff zffVar = new zff();
        zzb = zffVar;
        jte.k(zff.class, zffVar);
    }

    public static void n(zff zffVar, k8f k8fVar) {
        zffVar.zzf = k8fVar;
        zffVar.zze = 2;
    }

    public static void o(zff zffVar, k9f k9fVar) {
        zffVar.zzf = k9fVar;
        zffVar.zze = 3;
    }

    public static void p(zff zffVar, abf abfVar) {
        abfVar.getClass();
        zffVar.zzf = abfVar;
        zffVar.zze = 7;
    }

    public static void q(zff zffVar, qcf qcfVar) {
        qcfVar.getClass();
        zffVar.zzg = qcfVar;
        zffVar.zzd |= 1;
    }

    public static void r(zff zffVar, ehf ehfVar) {
        zffVar.zzf = ehfVar;
        zffVar.zze = 8;
    }

    public static void s(zff zffVar, thf thfVar) {
        zffVar.zzf = thfVar;
        zffVar.zze = 4;
    }

    public static qff t() {
        return (qff) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new lre(zzb);
                }
                return new zff();
            }
            return new a2f(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", k8f.class, k9f.class, thf.class, acf.class, "zzh", abf.class, ehf.class});
        }
        return (byte) 1;
    }
}
