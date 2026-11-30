package defpackage;
public final class zaf extends imf {
    private static final zaf zzb;
    private int zzd;
    private vdf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private hhf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? imfVar = new imf();
        zzb = imfVar;
        imf.e(zaf.class, imfVar);
    }

    public static yaf l() {
        return (yaf) zzb.j();
    }

    public static yaf m(zaf zafVar) {
        hmf j = zzb.j();
        imf imfVar = j.a;
        if (!imfVar.equals(zafVar)) {
            if (!j.b.g()) {
                imf imfVar2 = (imf) imfVar.h(4, null);
                dof.c.a(imfVar2.getClass()).c(imfVar2, j.b);
                j.b = imfVar2;
            }
            imf imfVar3 = j.b;
            dof.c.a(imfVar3.getClass()).c(imfVar3, zafVar);
        }
        return (yaf) j;
    }

    public static zaf n() {
        return zzb;
    }

    public static void o(zaf zafVar, vdf vdfVar) {
        zafVar.zze = vdfVar;
        zafVar.zzd |= 1;
    }

    public static void p(zaf zafVar, boolean z) {
        zafVar.zzd |= 2;
        zafVar.zzf = z;
    }

    public static void q(zaf zafVar, long j) {
        zafVar.zzd |= 4;
        zafVar.zzg = j;
    }

    public static void r(zaf zafVar, int i) {
        zafVar.zzd |= 64;
        zafVar.zzk = i;
    }

    public static void s(zaf zafVar, int i) {
        zafVar.zzd |= 128;
        zafVar.zzl = i;
    }

    public static void t(zaf zafVar, int i) {
        zafVar.zzd |= 1024;
        zafVar.zzo = i;
    }

    public static void u(zaf zafVar, boolean z) {
        zafVar.zzd |= 2048;
        zafVar.zzp = z;
    }

    public static void v(zaf zafVar, int i) {
        zafVar.zzd |= 4096;
        zafVar.zzq = i;
    }

    public static void w(zaf zafVar, int i) {
        zafVar.zzd |= 8192;
        zafVar.zzr = i;
    }

    public static void x(zaf zafVar, boolean z) {
        zafVar.zzd |= 16384;
        zafVar.zzs = z;
    }

    @Override
    public final Object h(int i, imf imfVar) {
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
                    return new hmf(zzb);
                }
                return new imf();
            }
            return new fof(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", w6f.n, "zzj", pde.f, "zzk", "zzl", "zzm", "zzn", zh7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
