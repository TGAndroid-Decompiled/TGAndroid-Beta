package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class x44 {
    public final ArrayList a = new ArrayList();
    public final p54 b;

    public x44(p54 p54Var) {
        this.b = p54Var;
    }

    public final void a(String str, boolean z) {
        p54 p54Var = this.b;
        int i = p54Var.d1;
        String x = jo4.x("gif_search_", str, "_");
        if (!z || !p54Var.m0.containsKey(x)) {
            String str2 = str;
            ek1 ek1Var = new ek1(this, str2, z, x, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(x);
                cm7.a0(i).N(x, ek1Var);
                return;
            }
            oj7 s1 = oj7.s1(i);
            TLObject c2 = s1.c2(s1.r3);
            if (!(c2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(x);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = s1.q1((TLRPC.User) c2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, ek1Var, 2);
        }
    }
}
