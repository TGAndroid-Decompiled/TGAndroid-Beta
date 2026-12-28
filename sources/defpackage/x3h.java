package defpackage;
public final class x3h extends oph {
    private static final x3h zzf;
    private static volatile eyh zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? ophVar = new oph();
        zzf = ophVar;
        oph.g(x3h.class, ophVar);
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new oph();
            case 2:
                return new kph(zzf);
            case 3:
                return new tyh(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                eyh eyhVar2 = zzg;
                if (eyhVar2 == null) {
                    synchronized (x3h.class) {
                        eyh eyhVar3 = zzg;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
