package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yh2 implements Runnable {
    public final byte a;
    public final zh2 b;
    public final String c;

    public yh2(zh2 zh2Var, String str, byte b) {
        this.a = b;
        this.b = zh2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        np1 np1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                zh2 zh2Var = this.b;
                zh2Var.getClass();
                bm.f3(new yh2(zh2Var, this.c, (byte) 1));
                return;
            default:
                zh2 zh2Var2 = this.b;
                zh2Var2.n = null;
                ai2 ai2Var = zh2Var2.E;
                TLRPC.Chat chat = ai2Var.n;
                int i = ai2Var.e1;
                if (!we2.T(chat) && ai2Var.r != null) {
                    arrayList = new ArrayList(ai2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(ai2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    zh2Var2.s = false;
                    np1Var = null;
                } else {
                    np1Var = new np1(zh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                p3a p3aVar = zh2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (we2.T(ai2Var.n)) {
                    j = ai2Var.N;
                } else {
                    j = 0;
                }
                p3aVar.h(str, z, false, true, false, false, j, false, ai2Var.O, 1, 0L, np1Var);
                return;
        }
    }
}
