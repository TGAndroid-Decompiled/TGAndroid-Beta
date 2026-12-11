package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xh2 implements Runnable {
    public final byte a;
    public final yh2 b;
    public final String c;

    public xh2(yh2 yh2Var, String str, byte b) {
        this.a = b;
        this.b = yh2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        lp1 lp1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                yh2 yh2Var = this.b;
                yh2Var.getClass();
                am.f3(new xh2(yh2Var, this.c, (byte) 1));
                return;
            default:
                yh2 yh2Var2 = this.b;
                yh2Var2.n = null;
                zh2 zh2Var = yh2Var2.E;
                TLRPC.Chat chat = zh2Var.n;
                int i = zh2Var.e1;
                if (!ve2.T(chat) && zh2Var.r != null) {
                    arrayList = new ArrayList(zh2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(zh2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    yh2Var2.s = false;
                    lp1Var = null;
                } else {
                    lp1Var = new lp1(yh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                g3a g3aVar = yh2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (ve2.T(zh2Var.n)) {
                    j = zh2Var.N;
                } else {
                    j = 0;
                }
                g3aVar.h(str, z, false, true, false, false, j, false, zh2Var.O, 1, 0L, lp1Var);
                return;
        }
    }
}
