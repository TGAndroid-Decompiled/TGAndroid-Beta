package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class wx8 implements g05, sg9, gj5 {
    public final xx8 a;

    public wx8(xx8 xx8Var) {
        this.a = xx8Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.i0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean f(int i, View view) {
        xx8 xx8Var = this.a;
        if (i >= xx8Var.r && i < xx8Var.s) {
            if (xx8Var.H) {
                xx8Var.h0(Long.valueOf(xx8Var.getMessagesController().C0.keyAt(i - xx8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(yle.q1(0.12f, yle.v0(null, yle.j7, false)));
    }
}
