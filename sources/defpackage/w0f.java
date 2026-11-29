package defpackage;
public abstract class w0f {
    public static final ah9 a(Throwable th) {
        th.getClass();
        return new ah9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof ah9)) {
            return;
        }
        throw ((ah9) obj).a;
    }
}
