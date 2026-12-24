package defpackage;
public final class zke extends q6f {
    private static final zke zzh;
    private static volatile gff zzi;
    private int zzc;
    private gke zzd;
    private int zze;
    private qke zzf;
    private fke zzg;

    static {
        ?? q6fVar = new q6f();
        zzh = q6fVar;
        q6f.g(zke.class, q6fVar);
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new q6f();
            case 2:
                return new m6f(zzh);
            case 3:
                return new vff(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                gff gffVar2 = zzi;
                if (gffVar2 == null) {
                    synchronized (zke.class) {
                        gff gffVar3 = zzi;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
