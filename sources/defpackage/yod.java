package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class yod extends BasePendingResult {
    public u59 o;
    public final boolean p;
    public final ef9 q;

    public yod(ef9 ef9Var, boolean z) {
        super(null);
        this.q = ef9Var;
        this.p = z;
    }

    @Override
    public final sj9 d(Status status) {
        return new hod(status, (byte) 1);
    }

    public abstract void n();

    public final qkd o() {
        u59 u59Var = this.o;
        if (u59Var == null) {
            u59 u59Var2 = new u59(this, (byte) 26);
            this.o = u59Var2;
            return u59Var2;
        }
        return u59Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((df9) it2.next()).f();
                }
            } else {
                throw my6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (wjd unused) {
            a(new hod(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
