package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yc2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public yc2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        kea B = kea.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            wda wdaVar = (wda) arrayList.get(0);
            e97 e97Var = (e97) a10.g(1, wdaVar.x);
            wdaVar.G = e97Var.f1();
            e97Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(e97Var.k);
            if (!wdaVar.I && !wdaVar.J) {
                ak7 a0 = ak7.a0(k5Var.a);
                long j = wdaVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.j1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(wdaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.run():void");
    }

    public yc2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
