package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class w39 implements j45, kn9, vo5 {
    public final a49 a;

    public w39(a49 a49Var) {
        this.a = a49Var;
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
        a49 a49Var = this.a;
        if (i >= a49Var.r && i < a49Var.s) {
            if (a49Var.H) {
                a49Var.g0(Long.valueOf(a49Var.getMessagesController().C0.keyAt(i - a49Var.r)), view);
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
        return Integer.valueOf(d7c.q1(0.12f, d7c.v0(null, d7c.j7, false)));
    }
}
