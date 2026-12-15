package defpackage;

import java.io.Serializable;
public final class yqb implements x86, Serializable {
    public rv4 a;
    public volatile Object b;
    public final Object c;

    public yqb(rv4 rv4Var) {
        rv4Var.getClass();
        this.a = rv4Var;
        this.b = am5.d;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        am5 am5Var = am5.d;
        if (obj2 != am5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == am5Var) {
                rv4 rv4Var = this.a;
                rv4Var.getClass();
                obj = rv4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != am5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
