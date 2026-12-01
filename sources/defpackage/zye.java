package defpackage;
public final class zye extends ice {
    private static final zye zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private rve zzg;
    private dwe zzh;

    static {
        zye zyeVar = new zye();
        zzb = zyeVar;
        ice.k(zye.class, zyeVar);
    }

    public static void n(zye zyeVar, kre kreVar) {
        zyeVar.zzf = kreVar;
        zyeVar.zze = 2;
    }

    public static void o(zye zyeVar, kse kseVar) {
        zyeVar.zzf = kseVar;
        zyeVar.zze = 3;
    }

    public static void p(zye zyeVar, bue bueVar) {
        bueVar.getClass();
        zyeVar.zzf = bueVar;
        zyeVar.zze = 7;
    }

    public static void q(zye zyeVar, rve rveVar) {
        rveVar.getClass();
        zyeVar.zzg = rveVar;
        zyeVar.zzd |= 1;
    }

    public static void r(zye zyeVar, f0f f0fVar) {
        zyeVar.zzf = f0fVar;
        zyeVar.zze = 8;
    }

    public static void s(zye zyeVar, u0f u0fVar) {
        zyeVar.zzf = u0fVar;
        zyeVar.zze = 4;
    }

    public static rye t() {
        return (rye) zzb.f();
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
                    return new kae(zzb);
                }
                return new zye();
            }
            return new ale(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", kre.class, kse.class, u0f.class, bve.class, "zzh", bue.class, f0f.class});
        }
        return (byte) 1;
    }
}
