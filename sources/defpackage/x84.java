package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
public final class x84 {
    public final ArrayList a = new ArrayList();
    public final p94 b;

    public x84(p94 p94Var) {
        this.b = p94Var;
    }

    public final void a(String str, boolean z) {
        p94 p94Var = this.b;
        int i = p94Var.g1;
        String m = yz6.m("gif_search_", str, "_");
        if (!z || !p94Var.p0.containsKey(m)) {
            String str2 = str;
            zl1 zl1Var = new zl1(this, str2, z, m, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(m);
                et7.a0(i).N(m, zl1Var);
                return;
            }
            pq7 v1 = pq7.v1(i);
            TLObject f2 = v1.f2(v1.u3);
            if (!(f2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(m);
            TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tLMethod_messages_getInlineBotResults.query = str2;
            tLMethod_messages_getInlineBotResults.bot = v1.t1((TLRPC.User) f2);
            tLMethod_messages_getInlineBotResults.offset = "";
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getInlineBotResults, zl1Var, 2);
        }
    }
}
