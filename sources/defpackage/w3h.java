package defpackage;
public final class w3h extends oph {
    private static final w3h zzj;
    private static volatile eyh zzk;
    private int zzc;
    private long zze;
    private c3h zzf;
    private p3h zzh;
    private e3h zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        w3h w3hVar = new w3h();
        zzj = w3hVar;
        oph.g(w3h.class, w3hVar);
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new w3h();
            case 2:
                return new kph(zzj);
            case 3:
                return new tyh(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                eyh eyhVar2 = zzk;
                if (eyhVar2 == null) {
                    synchronized (w3h.class) {
                        eyh eyhVar3 = zzk;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
