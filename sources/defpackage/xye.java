package defpackage;
public final class xye extends vhe {
    private static final xye zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        xye xyeVar = new xye();
        zzb = xyeVar;
        vhe.k(xye.class, xyeVar);
    }

    public static void n(xye xyeVar, String str) {
        xyeVar.zzd |= 8;
        xyeVar.zzh = str;
    }

    public static void o(xye xyeVar, String str) {
        str.getClass();
        xyeVar.zzd |= 2;
        xyeVar.zzf = str;
    }

    public static void p(xye xyeVar, int i) {
        xyeVar.zzd |= 16;
        xyeVar.zzi = i;
    }

    public static void q(xye xyeVar, int i) {
        xyeVar.zzg = l4c.e(i);
        xyeVar.zzd |= 4;
    }

    public static void r(xye xyeVar, int i) {
        xyeVar.zzd |= 1;
        xyeVar.zze = i;
    }

    public static eye s() {
        return (eye) zzb.f();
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
                    return new xfe(zzb);
                }
                return new xye();
            }
            return new nqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", r6e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
