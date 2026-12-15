package defpackage;

import java.util.ListIterator;
public final class yz7 extends o56 implements rv4 {
    public final byte b;
    public final e08 c;

    public yz7(e08 e08Var, byte b) {
        super(0);
        this.b = b;
        this.c = e08Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        ojc ojcVar = ojc.a;
        e08 e08Var = this.c;
        switch (b) {
            case 0:
                e08Var.a();
                return ojcVar;
            case 1:
                au4 au4Var = e08Var.c;
                if (au4Var == null) {
                    kt ktVar = e08Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((au4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    au4Var = r3;
                }
                e08Var.c = null;
                if (au4Var != null) {
                    au4Var.a();
                }
                return ojcVar;
            default:
                e08Var.a();
                return ojcVar;
        }
    }
}
