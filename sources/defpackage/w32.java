package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w32 implements cc9, b42 {
    public final k42 a;

    public w32(k42 k42Var) {
        this.a = k42Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        k42 k42Var = this.a;
        k42Var.d.W(true);
        k42Var.V.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean c(int i, View view) {
        Object O;
        k42 k42Var = this.a;
        sc9 adapter = k42Var.L.getAdapter();
        g42 g42Var = k42Var.R;
        if (adapter == g42Var) {
            O = g42Var.E(i);
        } else {
            e42 e42Var = k42Var.Q;
            O = e42Var.O(e42Var.S(i), e42Var.Q(i));
        }
        if (O != null) {
            k42Var.d0((j42) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
