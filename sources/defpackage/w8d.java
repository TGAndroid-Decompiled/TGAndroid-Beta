package defpackage;
public final class w8d implements a9d {
    public static final Object c = new Object();
    public volatile x8d a;
    public volatile Object b;

    public static w8d b(x8d x8dVar) {
        if (x8dVar instanceof w8d) {
            return (w8d) x8dVar;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = x8dVar;
        return obj;
    }

    @Override
    public final Object a() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.a();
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
