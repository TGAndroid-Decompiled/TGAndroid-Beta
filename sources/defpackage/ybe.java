package defpackage;
public final class ybe extends txe {
    private static final ybe zzj;
    private static volatile i6f zzk;
    private int zzc;
    private long zze;
    private ebe zzf;
    private rbe zzh;
    private gbe zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        ybe ybeVar = new ybe();
        zzj = ybeVar;
        txe.g(ybe.class, ybeVar);
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new ybe();
            case 2:
                return new pxe(zzj);
            case 3:
                return new x6f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                i6f i6fVar2 = zzk;
                if (i6fVar2 == null) {
                    synchronized (ybe.class) {
                        i6f i6fVar3 = zzk;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            i6fVar = obj;
                        }
                    }
                    return i6fVar;
                }
                return i6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p5d.b();
                break;
        }
        return null;
    }
}
