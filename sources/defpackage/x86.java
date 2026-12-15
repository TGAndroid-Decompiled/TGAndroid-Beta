package defpackage;
public final class x86 implements a69 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile a69 b;

    public x86(a69 a69Var) {
        this.b = a69Var;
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
