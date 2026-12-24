package defpackage;
public final class zdf extends sue {
    private static final zdf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        zdf zdfVar = new zdf();
        zzb = zdfVar;
        sue.k(zdf.class, zdfVar);
    }

    public static void n(zdf zdfVar, int i) {
        zdfVar.zzd |= 128;
        zdfVar.zzl = i;
    }

    public static void o(zdf zdfVar, int i) {
        zdfVar.zzd |= 256;
        zdfVar.zzm = i;
    }

    public static void p(zdf zdfVar, int i) {
        zdfVar.zzd |= 8;
        zdfVar.zzh = i;
    }

    public static void q(zdf zdfVar, long j) {
        zdfVar.zzd |= 16;
        zdfVar.zzi = j;
    }

    public static void r(zdf zdfVar, long j) {
        zdfVar.zzd |= 32;
        zdfVar.zzj = j;
    }

    public static void s(zdf zdfVar) {
        zdfVar.zzd |= 512;
        zdfVar.zzn = 772604006L;
    }

    public static void t(zdf zdfVar, String str) {
        str.getClass();
        zdfVar.zzd |= 4;
        zdfVar.zzg = str;
    }

    public static void u(zdf zdfVar) {
        zdfVar.zzd |= 64;
        zdfVar.zzk = false;
    }

    public static void v(zdf zdfVar) {
        zdfVar.zzd |= 1;
        zdfVar.zze = "8.0.0";
    }

    public static void w(zdf zdfVar, String str) {
        zdfVar.zzd |= 2;
        zdfVar.zzf = str;
    }

    public static odf x() {
        return (odf) zzb.f();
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
                    return new use(zzb);
                }
                return new zdf();
            }
            return new j3f(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
