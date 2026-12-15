package defpackage;
public final class zqe extends ryd {
    private static volatile v8e zzbg;
    private static final zqe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        zqe zqeVar = new zqe();
        zzbiv = zqeVar;
        ryd.c(zqe.class, zqeVar);
    }

    public static yqe j() {
        return (yqe) ((pyd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        v8e v8eVar;
        switch (kre.a[i - 1]) {
            case 1:
                return new zqe();
            case 2:
                return new pyd(zzbiv);
            case 3:
                return new aae(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                v8e v8eVar2 = zzbg;
                if (v8eVar2 == null) {
                    synchronized (zqe.class) {
                        v8e v8eVar3 = zzbg;
                        v8eVar = v8eVar3;
                        if (v8eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            v8eVar = obj;
                        }
                    }
                    return v8eVar;
                }
                return v8eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                bbd.b();
                break;
        }
        return null;
    }

    public final int e() {
        return this.zzya;
    }

    public final boolean f() {
        if ((this.zzbb & 1) == 1) {
            return true;
        }
        return false;
    }

    public final String g() {
        return this.zzbis;
    }

    public final long h() {
        return this.zzbit;
    }

    public final long i() {
        return this.zzbiu;
    }

    public final void k(String str) {
        this.zzbb |= 2;
        this.zzbis = str;
    }

    public final void l(long j) {
        this.zzbb |= 4;
        this.zzbit = j;
    }

    public final void m(long j) {
        this.zzbb |= 8;
        this.zzbiu = j;
    }
}
