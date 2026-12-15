package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class wsd extends BasePendingResult {
    public rid o;
    public final boolean p;
    public final ri9 q;

    public wsd(ri9 ri9Var, boolean z) {
        super(null);
        this.q = ri9Var;
        this.p = z;
    }

    @Override
    public final an9 d(Status status) {
        return new fsd(status, (byte) 1);
    }

    public abstract void n();

    public final pod o() {
        rid ridVar = this.o;
        if (ridVar == null) {
            rid ridVar2 = new rid(this, (byte) 3);
            this.o = ridVar2;
            return ridVar2;
        }
        return ridVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((qi9) it2.next()).f();
                }
            } else {
                throw a37.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (wnd unused) {
            a(new fsd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
