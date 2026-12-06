package defpackage;
public final class wr3 implements t39 {
    public static final Object c = new Object();
    public volatile t39 a;
    public volatile Object b;

    public static t39 a(t39 t39Var) {
        if (t39Var instanceof wr3) {
            return t39Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = t39Var;
        return obj;
    }

    @Override
    public final Object mo0get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo0get();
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
