package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class zp8 implements kv4, b99, kd5 {
    public final bq8 a;

    public zp8(bq8 bq8Var) {
        this.a = bq8Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.Y();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        bq8 bq8Var = this.a;
        if (i >= bq8Var.r && i < bq8Var.s) {
            if (bq8Var.E) {
                bq8Var.X(Long.valueOf(bq8Var.getMessagesController().x0.keyAt(i - bq8Var.r)), view);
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
        return Integer.valueOf(pqb.p1(0.12f, pqb.w0(null, pqb.p7, false)));
    }
}
