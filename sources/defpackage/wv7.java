package defpackage;

import java.util.ListIterator;
public final class wv7 extends d26 implements rt4 {
    public final byte b;
    public final cw7 c;

    public wv7(cw7 cw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = cw7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        jec jecVar = jec.a;
        cw7 cw7Var = this.c;
        switch (b) {
            case 0:
                cw7Var.a();
                return jecVar;
            case 1:
                bs4 bs4Var = cw7Var.c;
                if (bs4Var == null) {
                    js jsVar = cw7Var.b;
                    ListIterator listIterator = jsVar.listIterator(jsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((bs4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    bs4Var = r3;
                }
                cw7Var.c = null;
                if (bs4Var != null) {
                    bs4Var.a();
                }
                return jecVar;
            default:
                cw7Var.a();
                return jecVar;
        }
    }
}
