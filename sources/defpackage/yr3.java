package defpackage;
public final class yr3 implements t49 {
    public static final Object c = new Object();
    public volatile t49 a;
    public volatile Object b;

    public static t49 a(t49 t49Var) {
        if (t49Var instanceof yr3) {
            return t49Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = t49Var;
        return obj;
    }

    @Override
    public final Object mo8get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo8get();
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
