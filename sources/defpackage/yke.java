package defpackage;
public final class yke extends q6f {
    private static final yke zzf;
    private static volatile gff zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        ?? q6fVar = new q6f();
        zzf = q6fVar;
        q6f.g(yke.class, q6fVar);
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new q6f();
            case 2:
                return new m6f(zzf);
            case 3:
                return new vff(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                gff gffVar2 = zzg;
                if (gffVar2 == null) {
                    synchronized (yke.class) {
                        gff gffVar3 = zzg;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
