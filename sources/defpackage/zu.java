package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class zu extends ca5 {
    public final ev S;

    public zu(ev evVar) {
        super(true);
        this.S = evVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        ev evVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = evVar.s.items;
        dv dvVar = evVar.w;
        c97 c97Var = (c97) dvVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (c97Var.a != c97Var.b && (b = c97Var.c) == c97Var.d && b != 0) {
            int size = dvVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                c97 c97Var2 = (c97) dvVar.a.get(i2);
                if (c97Var2 != c97Var) {
                    byte b2 = c97Var2.c;
                    byte b3 = c97Var.c;
                    if (b2 <= b3 && c97Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
