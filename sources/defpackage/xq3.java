package defpackage;
public final class xq3 implements j19 {
    public static final Object c = new Object();
    public volatile j19 a;
    public volatile Object b;

    public static j19 a(j19 j19Var) {
        if (j19Var instanceof xq3) {
            return j19Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = j19Var;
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
