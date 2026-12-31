package defpackage;
public final class xeh extends w0i {
    private static final xeh zzj;
    private static volatile m9i zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? w0iVar = new w0i();
        zzj = w0iVar;
        w0i.g(xeh.class, w0iVar);
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new w0i();
            case 2:
                return new s0i(zzj);
            case 3:
                return new bai(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", ngh.f, "zze", ngh.e, "zzf", ngh.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                m9i m9iVar2 = zzk;
                if (m9iVar2 == null) {
                    synchronized (xeh.class) {
                        m9i m9iVar3 = zzk;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            m9iVar = obj;
                        }
                    }
                    return m9iVar;
                }
                return m9iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                scg.a();
                break;
        }
        return null;
    }
}
