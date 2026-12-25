package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
public abstract class w4e extends BasePendingResult {
    public awd o;
    public final boolean p;
    public final lq9 q;

    public w4e(lq9 lq9Var, boolean z) {
        super(null);
        this.q = lq9Var;
        this.p = z;
    }

    @Override
    public final vu9 d(Status status) {
        return new f4e(status, (byte) 1);
    }

    public abstract void n();

    public final q0e o() {
        awd awdVar = this.o;
        if (awdVar == null) {
            awd awdVar2 = new awd(this, (byte) 2);
            this.o = awdVar2;
            return awdVar2;
        }
        return awdVar;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((kq9) it2.next()).f();
                }
            } else {
                throw jz6.k(it);
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (yzd unused) {
            a(new f4e(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
