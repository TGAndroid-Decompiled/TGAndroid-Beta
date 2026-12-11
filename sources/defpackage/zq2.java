package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zq2 implements tk7, qk7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final nu7 d;
    public final Object e;

    public zq2(ce ceVar, e eVar, int i, long j, boolean z) {
        this.d = ceVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void f(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((am3) this.d).a4(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((ce) this.d).dismiss();
        if (j == 0) {
            return;
        }
        li7.s1(this.a).Z2(-j, this.b, false, this.c, new sz(eVar, j, (byte) 1));
    }

    public zq2(am3 am3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = am3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
