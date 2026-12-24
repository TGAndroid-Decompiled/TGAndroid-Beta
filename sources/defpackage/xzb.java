package defpackage;
public final class xzb implements vzb {
    public static final f70 d = new f70((byte) 7);
    public final Object a = new Object();
    public volatile vzb b;
    public Object c;

    public xzb(vzb vzbVar) {
        this.b = vzbVar;
    }

    @Override
    public final Object get() {
        vzb vzbVar = this.b;
        f70 f70Var = d;
        if (vzbVar != f70Var) {
            synchronized (this.a) {
                if (this.b != f70Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = f70Var;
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
