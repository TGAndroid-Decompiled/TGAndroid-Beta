package defpackage;
public final class wq3 implements iz8 {
    public static final Object c = new Object();
    public volatile iz8 a;
    public volatile Object b;

    public static iz8 a(iz8 iz8Var) {
        if (iz8Var instanceof wq3) {
            return iz8Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = iz8Var;
        return obj;
    }

    @Override
    public final Object mo4get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo4get();
                    Object obj4 = this.b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.b = obj;
                    this.a = null;
                }
            }
            return obj;
        }
        return obj2;
    }
}
