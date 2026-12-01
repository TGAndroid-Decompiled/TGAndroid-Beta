package defpackage;

import java.util.ListIterator;
public final class xv7 extends c26 implements qt4 {
    public final byte b;
    public final dw7 c;

    public xv7(dw7 dw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = dw7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        lec lecVar = lec.a;
        dw7 dw7Var = this.c;
        switch (b) {
            case 0:
                dw7Var.a();
                return lecVar;
            case 1:
                as4 as4Var = dw7Var.c;
                if (as4Var == null) {
                    js jsVar = dw7Var.b;
                    ListIterator listIterator = jsVar.listIterator(jsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((as4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    as4Var = r3;
                }
                dw7Var.c = null;
                if (as4Var != null) {
                    as4Var.a();
                }
                return lecVar;
            default:
                dw7Var.a();
                return lecVar;
        }
    }
}
