package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class ws8 implements qx4, hb9, hg5 {
    public final xs8 a;

    public ws8(xs8 xs8Var) {
        this.a = xs8Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.f0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean f(int i, View view) {
        xs8 xs8Var = this.a;
        if (i >= xs8Var.r && i < xs8Var.s) {
            if (xs8Var.H) {
                xs8Var.e0(Long.valueOf(xs8Var.getMessagesController().C0.keyAt(i - xs8Var.r)), view);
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
        return Integer.valueOf(ave.q1(0.12f, ave.v0(null, ave.j7, false)));
    }
}
