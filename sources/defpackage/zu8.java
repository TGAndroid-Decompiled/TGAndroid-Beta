package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zu8 extends fg9 {
    public final ot8 c;

    public zu8(ot8 ot8Var) {
        this.c = ot8Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        ot8 ot8Var = this.c;
        ArrayList arrayList = ot8Var.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        bv8 bv8Var = (bv8) hh9Var.a;
        bv8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        bv8Var.s = true;
        bv8Var.a(!ot8Var.l3, false, false);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        bv8 bv8Var = new bv8(this.c, viewGroup.getContext());
        bv8Var.setLayoutParams(new tg9(-1, -2));
        return new hh9(bv8Var);
    }
}
