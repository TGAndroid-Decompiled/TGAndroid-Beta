package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class zs8 implements vx4, bc9, gg5 {
    public final ct8 a;

    public zs8(ct8 ct8Var) {
        this.a = ct8Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.a0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ct8 ct8Var = this.a;
        if (i >= ct8Var.r && i < ct8Var.s) {
            if (ct8Var.E) {
                ct8Var.Z(Long.valueOf(ct8Var.getMessagesController().x0.keyAt(i - ct8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(wtb.p1(0.12f, wtb.w0(null, wtb.p7, false)));
    }
}
