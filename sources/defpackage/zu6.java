package defpackage;

import java.util.ArrayList;
public final class zu6 implements yjf {
    public final byte a;
    public final cw6 b;
    public final rzc c;

    public zu6(cw6 cw6Var, rzc rzcVar, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = rzcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rzc rzcVar = this.c;
        cw6 cw6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                cw6Var.j1(rzcVar.id, false);
                return;
            default:
                cw6Var.i1(rzcVar.id, false);
                return;
        }
    }
}
