package defpackage;

import java.util.ListIterator;
public final class vy7 extends p46 implements bv4 {
    public final byte b;
    public final bz7 c;

    public vy7(bz7 bz7Var, byte b) {
        super(0);
        this.b = b;
        this.c = bz7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        mhc mhcVar = mhc.a;
        bz7 bz7Var = this.c;
        switch (b) {
            case 0:
                bz7Var.a();
                return mhcVar;
            case 1:
                kt4 kt4Var = bz7Var.c;
                if (kt4Var == null) {
                    jt jtVar = bz7Var.b;
                    ListIterator listIterator = jtVar.listIterator(jtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((kt4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    kt4Var = r3;
                }
                bz7Var.c = null;
                if (kt4Var != null) {
                    kt4Var.a();
                }
                return mhcVar;
            default:
                bz7Var.a();
                return mhcVar;
        }
    }
}
