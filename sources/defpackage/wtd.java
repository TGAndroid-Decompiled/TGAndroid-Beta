package defpackage;
public final class wtd {
    public static final wtd b = new wtd(new vtd("Failure occurred while trying to finish a future.", (byte) 0));
    public static final wtd c = new wtd(new vtd("Failure.exception is unexpectedly null.", (byte) 1));
    public final Throwable a;

    public wtd(Throwable th) {
        th.getClass();
        this.a = th;
    }
}
