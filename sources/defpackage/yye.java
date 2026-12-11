package defpackage;
public final class yye extends rfe {
    private static final yye zzb;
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
        yye yyeVar = new yye();
        zzb = yyeVar;
        rfe.k(yye.class, yyeVar);
    }

    public static void n(yye yyeVar, int i) {
        yyeVar.zzd |= 128;
        yyeVar.zzl = i;
    }

    public static void o(yye yyeVar, int i) {
        yyeVar.zzd |= 256;
        yyeVar.zzm = i;
    }

    public static void p(yye yyeVar, int i) {
        yyeVar.zzd |= 8;
        yyeVar.zzh = i;
    }

    public static void q(yye yyeVar, long j) {
        yyeVar.zzd |= 16;
        yyeVar.zzi = j;
    }

    public static void r(yye yyeVar, long j) {
        yyeVar.zzd |= 32;
        yyeVar.zzj = j;
    }

    public static void s(yye yyeVar) {
        yyeVar.zzd |= 512;
        yyeVar.zzn = 772604006L;
    }

    public static void t(yye yyeVar, String str) {
        str.getClass();
        yyeVar.zzd |= 4;
        yyeVar.zzg = str;
    }

    public static void u(yye yyeVar) {
        yyeVar.zzd |= 64;
        yyeVar.zzk = false;
    }

    public static void v(yye yyeVar) {
        yyeVar.zzd |= 1;
        yyeVar.zze = "8.0.0";
    }

    public static void w(yye yyeVar, String str) {
        yyeVar.zzd |= 2;
        yyeVar.zzf = str;
    }

    public static nye x() {
        return (nye) zzb.f();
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
                    return new tde(zzb);
                }
                return new yye();
            }
            return new ioe(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
