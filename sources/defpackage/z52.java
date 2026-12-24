package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z52 implements ko9, e62 {
    public final n62 a;

    public z52(n62 n62Var) {
        this.a = n62Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        n62 n62Var = this.a;
        n62Var.d.V(true);
        n62Var.b0.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        n62 n62Var = this.a;
        zo9 adapter = n62Var.O.getAdapter();
        j62 j62Var = n62Var.U;
        if (adapter == j62Var) {
            O = j62Var.E(i);
        } else {
            h62 h62Var = n62Var.T;
            O = h62Var.O(h62Var.S(i), h62Var.Q(i));
        }
        if (O != null) {
            n62Var.d0((m62) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
