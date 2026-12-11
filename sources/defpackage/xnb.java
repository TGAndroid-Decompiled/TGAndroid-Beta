package defpackage;
public final class xnb implements vnb {
    public static final t50 d = new t50((byte) 7);
    public final Object a = new Object();
    public volatile vnb b;
    public Object c;

    public xnb(vnb vnbVar) {
        this.b = vnbVar;
    }

    @Override
    public final Object get() {
        vnb vnbVar = this.b;
        t50 t50Var = d;
        if (vnbVar != t50Var) {
            synchronized (this.a) {
                if (this.b != t50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = t50Var;
                    return obj;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == d) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
