package defpackage;

import java.util.Iterator;
public final class vu9 extends wu9 implements Iterator {
    public uu9 a;
    public boolean b = true;
    public final xu9 c;

    public vu9(xu9 xu9Var) {
        this.c = xu9Var;
    }

    @Override
    public final void a(uu9 uu9Var) {
        boolean z;
        uu9 uu9Var2 = this.a;
        if (uu9Var == uu9Var2) {
            uu9 uu9Var3 = uu9Var2.d;
            this.a = uu9Var3;
            if (uu9Var3 == null) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b) {
            if (this.c.a != null) {
                return true;
            }
            return false;
        }
        uu9 uu9Var = this.a;
        if (uu9Var != null && uu9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        uu9 uu9Var;
        if (this.b) {
            this.b = false;
            uu9 uu9Var2 = this.c.a;
            this.a = uu9Var2;
            return uu9Var2;
        }
        uu9 uu9Var3 = this.a;
        if (uu9Var3 != null) {
            uu9Var = uu9Var3.c;
        } else {
            uu9Var = null;
        }
        this.a = uu9Var;
        return uu9Var;
    }
}
