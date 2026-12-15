package defpackage;

import java.util.ListIterator;
public final class xz7 extends n56 implements qv4 {
    public final byte b;
    public final d08 c;

    public xz7(d08 d08Var, byte b) {
        super(0);
        this.b = b;
        this.c = d08Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        mjc mjcVar = mjc.a;
        d08 d08Var = this.c;
        switch (b) {
            case 0:
                d08Var.a();
                return mjcVar;
            case 1:
                zt4 zt4Var = d08Var.c;
                if (zt4Var == null) {
                    kt ktVar = d08Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((zt4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    zt4Var = r3;
                }
                d08Var.c = null;
                if (zt4Var != null) {
                    zt4Var.a();
                }
                return mjcVar;
            default:
                d08Var.a();
                return mjcVar;
        }
    }
}
