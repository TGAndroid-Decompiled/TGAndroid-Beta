package defpackage;

import java.io.Serializable;
public final class w0c implements ef6, Serializable {
    public u05 a;
    public volatile Object b;
    public final Object c;

    public w0c(u05 u05Var) {
        u05Var.getClass();
        this.a = u05Var;
        this.b = yhg.c;
        this.c = this;
    }

    @Override
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        yhg yhgVar = yhg.c;
        if (obj2 != yhgVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == yhgVar) {
                u05 u05Var = this.a;
                u05Var.getClass();
                obj = u05Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != yhg.c) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
