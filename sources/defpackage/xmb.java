package defpackage;
public final class xmb implements vmb {
    public static final j50 d = new j50((byte) 7);
    public final Object a = new Object();
    public volatile vmb b;
    public Object c;

    public xmb(vmb vmbVar) {
        this.b = vmbVar;
    }

    @Override
    public final Object get() {
        vmb vmbVar = this.b;
        j50 j50Var = d;
        if (vmbVar != j50Var) {
            synchronized (this.a) {
                if (this.b != j50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = j50Var;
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
