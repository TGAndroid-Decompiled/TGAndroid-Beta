package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class z87 implements Runnable {
    public final bxb a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final sp6 e;
    public final mk7 f;
    public final d97 h;

    public z87(d97 d97Var, bxb bxbVar, String str, long j, ArrayList arrayList, sp6 sp6Var, mk7 mk7Var) {
        this.h = d97Var;
        this.a = bxbVar;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = sp6Var;
        this.f = mk7Var;
    }

    @Override
    public final void run() {
        d97 d97Var = this.h;
        if (d97Var.I != this) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = mk7.k1(this.a);
        tLMethod.limit = 20;
        tLMethod.offset = 0;
        ?? tLObject = new TLObject();
        int i = tLObject.flags;
        tLObject.flags = i | 1;
        tLObject.q = this.b;
        long j = this.c;
        if (j != 0) {
            tLObject.flags = i | 3;
            tLObject.top_msg_id = (int) j;
        }
        tLMethod.filter = tLObject;
        int i2 = d97Var.m0 + 1;
        d97Var.m0 = i2;
        d97Var.n0 = ConnectionsManager.getInstance(d97Var.f).sendRequest(tLMethod, new vv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
