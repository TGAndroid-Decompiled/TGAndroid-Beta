package defpackage;

import java.io.Serializable;
public final class wzb implements jf6, Serializable {
    public y05 a;
    public volatile Object b;
    public final Object c;

    public wzb(y05 y05Var) {
        y05Var.getClass();
        this.a = y05Var;
        this.b = jxe.c;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        jxe jxeVar = jxe.c;
        if (obj2 != jxeVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == jxeVar) {
                y05 y05Var = this.a;
                y05Var.getClass();
                obj = y05Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != jxe.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
