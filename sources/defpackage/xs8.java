package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xs8 extends be9 {
    public final nr8 c;

    public xs8(nr8 nr8Var) {
        this.c = nr8Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        nr8 nr8Var = this.c;
        ArrayList arrayList = nr8Var.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        zs8 zs8Var = (zs8) ef9Var.a;
        zs8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        zs8Var.s = true;
        zs8Var.a(!nr8Var.l3, false, false);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        zs8 zs8Var = new zs8(this.c, viewGroup.getContext());
        zs8Var.setLayoutParams(new qe9(-1, -2));
        return new ef9(zs8Var);
    }
}
