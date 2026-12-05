package defpackage;

import java.util.ListIterator;
public final class wx7 extends h36 implements tu4 {
    public final byte b;
    public final cy7 c;

    public wx7(cy7 cy7Var, byte b) {
        super(0);
        this.b = b;
        this.c = cy7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        vgc vgcVar = vgc.a;
        cy7 cy7Var = this.c;
        switch (b) {
            case 0:
                cy7Var.a();
                return vgcVar;
            case 1:
                dt4 dt4Var = cy7Var.c;
                if (dt4Var == null) {
                    xs xsVar = cy7Var.b;
                    ListIterator listIterator = xsVar.listIterator(xsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((dt4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    dt4Var = r3;
                }
                cy7Var.c = null;
                if (dt4Var != null) {
                    dt4Var.a();
                }
                return vgcVar;
            default:
                cy7Var.a();
                return vgcVar;
        }
    }
}
