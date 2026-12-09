package defpackage;

import sun.misc.Unsafe;
public class x06 extends j16 {
    public final boolean d;

    public x06() {
        super(true);
        wi2 wi2Var;
        wi2 wi2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = cy.a;
        long j = j16.a;
        vi2 vi2Var = (vi2) unsafe.getObjectVolatile(this, j);
        if (vi2Var instanceof wi2) {
            wi2Var = (wi2) vi2Var;
        } else {
            wi2Var = null;
        }
        if (wi2Var != null) {
            j16 j2 = wi2Var.j();
            while (!j2.s()) {
                vi2 vi2Var2 = (vi2) cy.a.getObjectVolatile(j2, j);
                if (vi2Var2 instanceof wi2) {
                    wi2Var2 = (wi2) vi2Var2;
                } else {
                    wi2Var2 = null;
                }
                if (wi2Var2 != null) {
                    j2 = wi2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override
    public final boolean s() {
        return this.d;
    }

    @Override
    public final boolean t() {
        return true;
    }
}
