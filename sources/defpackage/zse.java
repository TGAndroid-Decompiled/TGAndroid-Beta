package defpackage;
public final class zse extends p9e {
    private static final zse zzb;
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
        zse zseVar = new zse();
        zzb = zseVar;
        p9e.k(zse.class, zseVar);
    }

    public static void n(zse zseVar, int i) {
        zseVar.zzd |= 128;
        zseVar.zzl = i;
    }

    public static void o(zse zseVar, int i) {
        zseVar.zzd |= 256;
        zseVar.zzm = i;
    }

    public static void p(zse zseVar, int i) {
        zseVar.zzd |= 8;
        zseVar.zzh = i;
    }

    public static void q(zse zseVar, long j) {
        zseVar.zzd |= 16;
        zseVar.zzi = j;
    }

    public static void r(zse zseVar, long j) {
        zseVar.zzd |= 32;
        zseVar.zzj = j;
    }

    public static void s(zse zseVar) {
        zseVar.zzd |= 512;
        zseVar.zzn = 772604006L;
    }

    public static void t(zse zseVar, String str) {
        str.getClass();
        zseVar.zzd |= 4;
        zseVar.zzg = str;
    }

    public static void u(zse zseVar) {
        zseVar.zzd |= 64;
        zseVar.zzk = false;
    }

    public static void v(zse zseVar) {
        zseVar.zzd |= 1;
        zseVar.zze = "8.0.0";
    }

    public static void w(zse zseVar, String str) {
        zseVar.zzd |= 2;
        zseVar.zzf = str;
    }

    public static ose x() {
        return (ose) zzb.f();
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
                    return new r7e(zzb);
                }
                return new zse();
            }
            return new iie(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
