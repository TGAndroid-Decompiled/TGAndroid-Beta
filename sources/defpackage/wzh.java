package defpackage;
public abstract class wzh {
    public static final bo9 a(Throwable th) {
        th.getClass();
        return new bo9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof bo9)) {
            return;
        }
        throw ((bo9) obj).a;
    }
}
