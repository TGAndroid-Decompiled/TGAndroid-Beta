package defpackage;
public final class zug extends ydg {
    private static final zug zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        zug zugVar = new zug();
        zzb = zugVar;
        ydg.k(zug.class, zugVar);
    }

    public static void n(zug zugVar, String str) {
        zugVar.zzd |= 8;
        zugVar.zzh = str;
    }

    public static void o(zug zugVar, String str) {
        str.getClass();
        zugVar.zzd |= 2;
        zugVar.zzf = str;
    }

    public static void p(zug zugVar, int i) {
        zugVar.zzd |= 16;
        zugVar.zzi = i;
    }

    public static void q(zug zugVar, int i) {
        zugVar.zzg = kuf.c(i);
        zugVar.zzd |= 4;
    }

    public static void r(zug zugVar, int i) {
        zugVar.zzd |= 1;
        zugVar.zze = i;
    }

    public static gug s() {
        return (gug) zzb.f();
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
                    return new acg(zzb);
                }
                return new zug();
            }
            return new pmg(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", u2g.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
