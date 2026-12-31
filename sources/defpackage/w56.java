package defpackage;
public final class w56 implements x19 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile x19 b;

    public w56(x19 x19Var) {
        this.b = x19Var;
    }

    @Override
    public final Object get() {
        Object obj;
        Object obj2 = this.a;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.a;
                if (obj == obj3) {
                    obj = this.b.get();
                    this.a = obj;
                    this.b = null;
                }
            }
            return obj;
        }
        return obj2;
    }
}
