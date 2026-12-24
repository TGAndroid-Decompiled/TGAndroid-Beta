package defpackage;
public final class zvf extends h7g {
    private static final zvf zzb;
    private int zzd;
    private uyf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private g2g zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? h7gVar = new h7g();
        zzb = h7gVar;
        h7g.e(zvf.class, h7gVar);
    }

    public static yvf l() {
        return (yvf) zzb.j();
    }

    public static yvf m(zvf zvfVar) {
        g7g j = zzb.j();
        h7g h7gVar = j.a;
        if (!h7gVar.equals(zvfVar)) {
            if (!j.b.g()) {
                h7g h7gVar2 = (h7g) h7gVar.h(4, null);
                c9g.c.a(h7gVar2.getClass()).c(h7gVar2, j.b);
                j.b = h7gVar2;
            }
            h7g h7gVar3 = j.b;
            c9g.c.a(h7gVar3.getClass()).c(h7gVar3, zvfVar);
        }
        return (yvf) j;
    }

    public static zvf n() {
        return zzb;
    }

    public static void o(zvf zvfVar, uyf uyfVar) {
        zvfVar.zze = uyfVar;
        zvfVar.zzd |= 1;
    }

    public static void p(zvf zvfVar, boolean z) {
        zvfVar.zzd |= 2;
        zvfVar.zzf = z;
    }

    public static void q(zvf zvfVar, long j) {
        zvfVar.zzd |= 4;
        zvfVar.zzg = j;
    }

    public static void r(zvf zvfVar, int i) {
        zvfVar.zzd |= 64;
        zvfVar.zzk = i;
    }

    public static void s(zvf zvfVar, int i) {
        zvfVar.zzd |= 128;
        zvfVar.zzl = i;
    }

    public static void t(zvf zvfVar, int i) {
        zvfVar.zzd |= 1024;
        zvfVar.zzo = i;
    }

    public static void u(zvf zvfVar, boolean z) {
        zvfVar.zzd |= 2048;
        zvfVar.zzp = z;
    }

    public static void v(zvf zvfVar, int i) {
        zvfVar.zzd |= 4096;
        zvfVar.zzq = i;
    }

    public static void w(zvf zvfVar, int i) {
        zvfVar.zzd |= 8192;
        zvfVar.zzr = i;
    }

    public static void x(zvf zvfVar, boolean z) {
        zvfVar.zzd |= 16384;
        zvfVar.zzs = z;
    }

    @Override
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new g7g(zzb);
                }
                return new h7g();
            }
            return new e9g(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", cyf.n, "zzj", wuf.n, "zzk", "zzl", "zzm", "zzn", vrf.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
