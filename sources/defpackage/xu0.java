package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xu0 implements am7, sk3 {
    public final cw0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final aw0 e;

    public xu0(cw0 cw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, aw0 aw0Var) {
        this.a = cw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = aw0Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            cw0 cw0Var = this.a;
            fg7.s1(cw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = fg7.n1(cw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tL_messages_sendBotRequestedPeer.requested_peers.add(fg7.s1(cw0Var.N).j1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(cw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new hc((byte) 0), new pu0(cw0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            cw0 cw0Var = this.a;
            fg7.s1(cw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = fg7.n1(cw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((ui7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(fg7.s1(cw0Var.N).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(cw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new hc((byte) 0), new pu0(cw0Var, this.e, str, (byte) 1));
        }
        yk3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }
}
