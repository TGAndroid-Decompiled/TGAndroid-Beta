package defpackage;
public final class zge extends t2f {
    private static final zge zzj;
    private static volatile jbf zzk;
    private int zzc;
    private long zze;
    private fge zzf;
    private sge zzh;
    private hge zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        zge zgeVar = new zge();
        zzj = zgeVar;
        t2f.g(zge.class, zgeVar);
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new zge();
            case 2:
                return new p2f(zzj);
            case 3:
                return new ybf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                jbf jbfVar2 = zzk;
                if (jbfVar2 == null) {
                    synchronized (zge.class) {
                        jbf jbfVar3 = zzk;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            jbfVar = obj;
                        }
                    }
                    return jbfVar;
                }
                return jbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
                break;
        }
        return null;
    }
}
