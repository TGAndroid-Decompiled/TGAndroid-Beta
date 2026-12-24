package defpackage;

import java.util.ListIterator;
public final class z78 extends dc6 implements a15 {
    public final byte b;
    public final f88 c;

    public z78(f88 f88Var, byte b) {
        super(0);
        this.b = b;
        this.c = f88Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        nuc nucVar = nuc.a;
        f88 f88Var = this.c;
        switch (b) {
            case 0:
                f88Var.a();
                return nucVar;
            case 1:
                zy4 zy4Var = f88Var.c;
                if (zy4Var == null) {
                    lu luVar = f88Var.b;
                    ListIterator listIterator = luVar.listIterator(luVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((zy4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    zy4Var = r3;
                }
                f88Var.c = null;
                if (zy4Var != null) {
                    zy4Var.a();
                }
                return nucVar;
            default:
                f88Var.a();
                return nucVar;
        }
    }
}
