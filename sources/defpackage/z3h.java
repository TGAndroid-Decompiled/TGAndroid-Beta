package defpackage;
public final class z3h extends oph {
    private static final z3h zzh;
    private static volatile eyh zzi;
    private int zzc;
    private g3h zzd;
    private int zze;
    private q3h zzf;
    private f3h zzg;

    static {
        ?? ophVar = new oph();
        zzh = ophVar;
        oph.g(z3h.class, ophVar);
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new oph();
            case 2:
                return new kph(zzh);
            case 3:
                return new tyh(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                eyh eyhVar2 = zzi;
                if (eyhVar2 == null) {
                    synchronized (z3h.class) {
                        eyh eyhVar3 = zzi;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            eyhVar = obj;
                        }
                    }
                    return eyhVar;
                }
                return eyhVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i1g.a();
                break;
        }
        return null;
    }
}
