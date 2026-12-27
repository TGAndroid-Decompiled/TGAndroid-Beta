package defpackage;
public final class zmg extends uuf {
    private static volatile x4g zzbg;
    private static final zmg zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        zmg zmgVar = new zmg();
        zzbiv = zmgVar;
        uuf.c(zmg.class, zmgVar);
    }

    public static ymg j() {
        return (ymg) ((suf) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        x4g x4gVar;
        switch (kng.a[i - 1]) {
            case 1:
                return new zmg();
            case 2:
                return new suf(zzbiv);
            case 3:
                return new c6g(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                x4g x4gVar2 = zzbg;
                if (x4gVar2 == null) {
                    synchronized (zmg.class) {
                        x4g x4gVar3 = zzbg;
                        x4gVar = x4gVar3;
                        if (x4gVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            x4gVar = obj;
                        }
                    }
                    return x4gVar;
                }
                return x4gVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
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
