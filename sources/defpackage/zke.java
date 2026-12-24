package defpackage;
public final class zke extends p6f {
    private static final zke zzh;
    private static volatile fff zzi;
    private int zzc;
    private gke zzd;
    private int zze;
    private qke zzf;
    private fke zzg;

    static {
        ?? p6fVar = new p6f();
        zzh = p6fVar;
        p6f.g(zke.class, p6fVar);
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new p6f();
            case 2:
                return new l6f(zzh);
            case 3:
                return new uff(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                fff fffVar2 = zzi;
                if (fffVar2 == null) {
                    synchronized (zke.class) {
                        fff fffVar3 = zzi;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            fffVar = obj;
                        }
                    }
                    return fffVar;
                }
                return fffVar2;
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
