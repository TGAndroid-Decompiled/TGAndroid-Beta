package defpackage;
public final class vye extends the {
    private static final vye zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        vye vyeVar = new vye();
        zzb = vyeVar;
        the.k(vye.class, vyeVar);
    }

    public static void n(vye vyeVar, String str) {
        vyeVar.zzd |= 8;
        vyeVar.zzh = str;
    }

    public static void o(vye vyeVar, String str) {
        str.getClass();
        vyeVar.zzd |= 2;
        vyeVar.zzf = str;
    }

    public static void p(vye vyeVar, int i) {
        vyeVar.zzd |= 16;
        vyeVar.zzi = i;
    }

    public static void q(vye vyeVar, int i) {
        vyeVar.zzg = j4c.e(i);
        vyeVar.zzd |= 4;
    }

    public static void r(vye vyeVar, int i) {
        vyeVar.zzd |= 1;
        vyeVar.zze = i;
    }

    public static cye s() {
        return (cye) zzb.f();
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
                    return new vfe(zzb);
                }
                return new vye();
            }
            return new lqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", p6e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
