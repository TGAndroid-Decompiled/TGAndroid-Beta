package defpackage;

import java.util.Iterator;
public final class vx9 extends wx9 implements Iterator {
    public ux9 a;
    public boolean b = true;
    public final xx9 c;

    public vx9(xx9 xx9Var) {
        this.c = xx9Var;
    }

    @Override
    public final void a(ux9 ux9Var) {
        boolean z;
        ux9 ux9Var2 = this.a;
        if (ux9Var == ux9Var2) {
            ux9 ux9Var3 = ux9Var2.d;
            this.a = ux9Var3;
            if (ux9Var3 == null) {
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
        ux9 ux9Var = this.a;
        if (ux9Var != null && ux9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        ux9 ux9Var;
        if (this.b) {
            this.b = false;
            ux9 ux9Var2 = this.c.a;
            this.a = ux9Var2;
            return ux9Var2;
        }
        ux9 ux9Var3 = this.a;
        if (ux9Var3 != null) {
            ux9Var = ux9Var3.c;
        } else {
            ux9Var = null;
        }
        this.a = ux9Var;
        return ux9Var;
    }
}
