package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xu8 extends dg9 {
    public final mt8 c;

    public xu8(mt8 mt8Var) {
        this.c = mt8Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        mt8 mt8Var = this.c;
        ArrayList arrayList = mt8Var.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        zu8 zu8Var = (zu8) fh9Var.a;
        zu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        zu8Var.s = true;
        zu8Var.a(!mt8Var.l3, false, false);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        zu8 zu8Var = new zu8(this.c, viewGroup.getContext());
        zu8Var.setLayoutParams(new rg9(-1, -2));
        return new fh9(zu8Var);
    }
}
