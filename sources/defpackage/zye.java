package defpackage;
public final class zye extends xhe {
    private static final zye zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        zye zyeVar = new zye();
        zzb = zyeVar;
        xhe.k(zye.class, zyeVar);
    }

    public static void n(zye zyeVar, String str) {
        zyeVar.zzd |= 8;
        zyeVar.zzh = str;
    }

    public static void o(zye zyeVar, String str) {
        str.getClass();
        zyeVar.zzd |= 2;
        zyeVar.zzf = str;
    }

    public static void p(zye zyeVar, int i) {
        zyeVar.zzd |= 16;
        zyeVar.zzi = i;
    }

    public static void q(zye zyeVar, int i) {
        zyeVar.zzg = n4c.e(i);
        zyeVar.zzd |= 4;
    }

    public static void r(zye zyeVar, int i) {
        zyeVar.zzd |= 1;
        zyeVar.zze = i;
    }

    public static gye s() {
        return (gye) zzb.f();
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
                    return new zfe(zzb);
                }
                return new zye();
            }
            return new pqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", t6e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
