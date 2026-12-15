package defpackage;
public final class y86 implements b69 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile b69 b;

    public y86(b69 b69Var) {
        this.b = b69Var;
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
