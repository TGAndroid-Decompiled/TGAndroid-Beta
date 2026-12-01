package defpackage;
public final class wq3 implements m19 {
    public static final Object c = new Object();
    public volatile m19 a;
    public volatile Object b;

    public static m19 a(m19 m19Var) {
        if (m19Var instanceof wq3) {
            return m19Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = m19Var;
        return obj;
    }

    @Override
    public final Object mo14get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo14get();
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
