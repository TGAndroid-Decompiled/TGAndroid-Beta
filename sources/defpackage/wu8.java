package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wu8 extends cg9 {
    public final lt8 c;

    public wu8(lt8 lt8Var) {
        this.c = lt8Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        lt8 lt8Var = this.c;
        ArrayList arrayList = lt8Var.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        yu8 yu8Var = (yu8) eh9Var.a;
        yu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        yu8Var.s = true;
        yu8Var.a(!lt8Var.l3, false, false);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        yu8 yu8Var = new yu8(this.c, viewGroup.getContext());
        yu8Var.setLayoutParams(new qg9(-1, -2));
        return new eh9(yu8Var);
    }
}
