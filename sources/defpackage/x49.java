package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class x49 implements l45, ko9, zo5 {
    public final z49 a;

    public x49(z49 z49Var) {
        this.a = z49Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.h0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        z49 z49Var = this.a;
        if (i >= z49Var.r && i < z49Var.s) {
            if (z49Var.H) {
                z49Var.g0(Long.valueOf(z49Var.getMessagesController().C0.keyAt(i - z49Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object l(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(l8c.q1(0.12f, l8c.v0(null, l8c.j7, false)));
    }
}
