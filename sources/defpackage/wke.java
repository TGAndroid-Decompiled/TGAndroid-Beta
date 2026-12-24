package defpackage;
public final class wke extends q6f {
    private static final wke zzj;
    private static volatile gff zzk;
    private int zzc;
    private long zze;
    private cke zzf;
    private pke zzh;
    private eke zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        wke wkeVar = new wke();
        zzj = wkeVar;
        q6f.g(wke.class, wkeVar);
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new wke();
            case 2:
                return new m6f(zzj);
            case 3:
                return new vff(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                gff gffVar2 = zzk;
                if (gffVar2 == null) {
                    synchronized (wke.class) {
                        gff gffVar3 = zzk;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            gffVar = obj;
                        }
                    }
                    return gffVar;
                }
                return gffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
                break;
        }
        return null;
    }
}
