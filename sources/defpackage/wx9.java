package defpackage;

import java.util.Iterator;
public final class wx9 extends xx9 implements Iterator {
    public vx9 a;
    public boolean b = true;
    public final yx9 c;

    public wx9(yx9 yx9Var) {
        this.c = yx9Var;
    }

    @Override
    public final void a(vx9 vx9Var) {
        boolean z;
        vx9 vx9Var2 = this.a;
        if (vx9Var == vx9Var2) {
            vx9 vx9Var3 = vx9Var2.d;
            this.a = vx9Var3;
            if (vx9Var3 == null) {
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
        vx9 vx9Var = this.a;
        if (vx9Var != null && vx9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        vx9 vx9Var;
        if (this.b) {
            this.b = false;
            vx9 vx9Var2 = this.c.a;
            this.a = vx9Var2;
            return vx9Var2;
        }
        vx9 vx9Var3 = this.a;
        if (vx9Var3 != null) {
            vx9Var = vx9Var3.c;
        } else {
            vx9Var = null;
        }
        this.a = vx9Var;
        return vx9Var;
    }
}
