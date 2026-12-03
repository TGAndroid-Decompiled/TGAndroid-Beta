package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class yod extends BasePendingResult {
    public v59 o;
    public final boolean p;
    public final ff9 q;

    public yod(ff9 ff9Var, boolean z) {
        super(null);
        this.q = ff9Var;
        this.p = z;
    }

    @Override
    public final tj9 d(Status status) {
        return new hod(status, (byte) 1);
    }

    public abstract void n();

    public final qkd o() {
        v59 v59Var = this.o;
        if (v59Var == null) {
            v59 v59Var2 = new v59(this, (byte) 26);
            this.o = v59Var2;
            return v59Var2;
        }
        return v59Var;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((ef9) it2.next()).f();
                }
            } else {
                throw x07.l(it);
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
