package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z34 {
    public final ArrayList a = new ArrayList();
    public final r44 b;

    public z34(r44 r44Var) {
        this.b = r44Var;
    }

    public final void a(String str, boolean z) {
        r44 r44Var = this.b;
        int i = r44Var.d1;
        String y = jg4.y("gif_search_", str, "_");
        if (!z || !r44Var.m0.containsKey(y)) {
            String str2 = str;
            tj1 tj1Var = new tj1(this, str2, z, y, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(y);
                pj7.a0(i).N(y, tj1Var);
                return;
            }
            zg7 s1 = zg7.s1(i);
            TLObject c2 = s1.c2(s1.p3);
            if (!(c2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(y);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = s1.q1((TLRPC.User) c2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, tj1Var, 2);
        }
    }
}
