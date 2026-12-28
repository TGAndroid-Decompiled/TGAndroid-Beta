package defpackage;

import java.io.Serializable;
public final class yob implements c96, Serializable {
    public uw4 a;
    public volatile Object b;
    public final Object c;

    public yob(uw4 uw4Var) {
        uw4Var.getClass();
        this.a = uw4Var;
        this.b = g8h.c;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        g8h g8hVar = g8h.c;
        if (obj2 != g8hVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == g8hVar) {
                uw4 uw4Var = this.a;
                uw4Var.getClass();
                obj = uw4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != g8h.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
