package defpackage;
public final class xr3 implements u39 {
    public static final Object c = new Object();
    public volatile u39 a;
    public volatile Object b;

    public static u39 a(u39 u39Var) {
        if (u39Var instanceof xr3) {
            return u39Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = u39Var;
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
