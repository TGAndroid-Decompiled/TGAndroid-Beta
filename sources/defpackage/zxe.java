package defpackage;
public final class zxe extends dae {
    private static final zxe zzb;
    private int zzd;
    private fre zze;
    private long zzf;

    static {
        ?? daeVar = new dae();
        zzb = daeVar;
        dae.k(zxe.class, daeVar);
    }

    public static void n(zxe zxeVar, fre freVar) {
        zxeVar.zze = freVar;
        zxeVar.zzd |= 1;
    }

    public static void o(zxe zxeVar, long j) {
        zxeVar.zzd |= 2;
        zxeVar.zzf = j;
    }

    public static oxe p() {
        return (oxe) zzb.f();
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
                    return new f8e(zzb);
                }
                return new dae();
            }
            return new vie(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
