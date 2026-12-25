package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x52 implements kn9, c62 {
    public final l62 a;

    public x52(l62 l62Var) {
        this.a = l62Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        l62 l62Var = this.a;
        l62Var.d.V(true);
        l62Var.b0.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        l62 l62Var = this.a;
        zn9 adapter = l62Var.O.getAdapter();
        h62 h62Var = l62Var.U;
        if (adapter == h62Var) {
            O = h62Var.E(i);
        } else {
            f62 f62Var = l62Var.T;
            O = f62Var.O(f62Var.S(i), f62Var.Q(i));
        }
        if (O != null) {
            l62Var.d0((k62) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
