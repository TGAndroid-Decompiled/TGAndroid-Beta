package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class ynd extends BasePendingResult {
    public qu8 o;
    public final boolean p;
    public final oe9 q;

    public ynd(oe9 oe9Var, boolean z) {
        super(null);
        this.q = oe9Var;
        this.p = z;
    }

    @Override
    public final dj9 d(Status status) {
        return new hnd(status, (byte) 1);
    }

    public abstract void n();

    public final qjd o() {
        qu8 qu8Var = this.o;
        if (qu8Var == null) {
            qu8 qu8Var2 = new qu8(this, (byte) 29);
            this.o = qu8Var2;
            return qu8Var2;
        }
        return qu8Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((ne9) it2.next()).f();
                }
            } else {
                throw sw6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (xid unused) {
            a(new hnd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
