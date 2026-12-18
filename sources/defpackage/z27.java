package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z27 implements Runnable {
    public final byte a;
    public final l47 b;
    public final ArrayList c;

    public z27(l47 l47Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = l47Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        l47 l47Var = this.b;
        switch (b) {
            case 0:
                l47Var.getNotificationCenter().k(59, Long.valueOf(ug7.B0(((ug7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    cu6 cu6Var = new cu6();
                    cu6 cu6Var2 = new cu6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            sr7.c((TLRPC.Message) arrayList.get(i), cu6Var, cu6Var2);
                        } catch (Exception e) {
                            l47Var.getMessagesStorage().p(e, true);
                        }
                    }
                    l47Var.getMessagesStorage().N0(cu6Var, cu6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
