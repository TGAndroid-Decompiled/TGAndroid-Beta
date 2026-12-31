package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class z47 implements Runnable {
    public final iqb a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final bm6 e;
    public final gg7 f;
    public final d57 h;

    public z47(d57 d57Var, iqb iqbVar, String str, long j, ArrayList arrayList, bm6 bm6Var, gg7 gg7Var) {
        this.h = d57Var;
        this.a = iqbVar;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = bm6Var;
        this.f = gg7Var;
    }

    @Override
    public final void run() {
        d57 d57Var = this.h;
        if (d57Var.I != this) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gg7.k1(this.a);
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
        int i2 = d57Var.m0 + 1;
        d57Var.m0 = i2;
        d57Var.n0 = ConnectionsManager.getInstance(d57Var.f).sendRequest(tLMethod, new kv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
