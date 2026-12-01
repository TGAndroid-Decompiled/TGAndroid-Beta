package defpackage;
public final class vve extends mce {
    private static final vve zzb;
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
        vve vveVar = new vve();
        zzb = vveVar;
        mce.k(vve.class, vveVar);
    }

    public static void n(vve vveVar, int i) {
        vveVar.zzd |= 128;
        vveVar.zzl = i;
    }

    public static void o(vve vveVar, int i) {
        vveVar.zzd |= 256;
        vveVar.zzm = i;
    }

    public static void p(vve vveVar, int i) {
        vveVar.zzd |= 8;
        vveVar.zzh = i;
    }

    public static void q(vve vveVar, long j) {
        vveVar.zzd |= 16;
        vveVar.zzi = j;
    }

    public static void r(vve vveVar, long j) {
        vveVar.zzd |= 32;
        vveVar.zzj = j;
    }

    public static void s(vve vveVar) {
        vveVar.zzd |= 512;
        vveVar.zzn = 772604006L;
    }

    public static void t(vve vveVar, String str) {
        str.getClass();
        vveVar.zzd |= 4;
        vveVar.zzg = str;
    }

    public static void u(vve vveVar) {
        vveVar.zzd |= 64;
        vveVar.zzk = false;
    }

    public static void v(vve vveVar) {
        vveVar.zzd |= 1;
        vveVar.zze = "8.0.0";
    }

    public static void w(vve vveVar, String str) {
        vveVar.zzd |= 2;
        vveVar.zzf = str;
    }

    public static kve x() {
        return (kve) zzb.f();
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
                    return new oae(zzb);
                }
                return new vve();
            }
            return new ele(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
