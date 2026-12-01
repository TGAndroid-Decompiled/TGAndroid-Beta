package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class znd extends BasePendingResult {
    public ru8 o;
    public final boolean p;
    public final pe9 q;

    public znd(pe9 pe9Var, boolean z) {
        super(null);
        this.q = pe9Var;
        this.p = z;
    }

    @Override
    public final dj9 d(Status status) {
        return new ind(status, (byte) 1);
    }

    public abstract void n();

    public final rjd o() {
        ru8 ru8Var = this.o;
        if (ru8Var == null) {
            ru8 ru8Var2 = new ru8(this, (byte) 29);
            this.o = ru8Var2;
            return ru8Var2;
        }
        return ru8Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((oe9) it2.next()).f();
                }
            } else {
                throw rw6.l(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (yid unused) {
            a(new ind(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
