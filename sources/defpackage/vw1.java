package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vw1 implements hn7, rl3 {
    public final ChatActivityEnterView a;
    public final k97 b;
    public final TL_keyboard.TL_buttonTypeRequestPeer c;

    public vw1(ChatActivityEnterView chatActivityEnterView, k97 k97Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = k97Var;
        this.c = tL_buttonTypeRequestPeer;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        int i = ChatActivityEnterView.W7;
        if (!arrayList.isEmpty()) {
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            ChatActivityEnterView chatActivityEnterView = this.a;
            qh7 s1 = qh7.s1(chatActivityEnterView.R);
            k97 k97Var = this.b;
            tL_messages_sendBotRequestedPeer.peer = s1.m1(k97Var.k.peer_id);
            tL_messages_sendBotRequestedPeer.flags |= 1;
            tL_messages_sendBotRequestedPeer.msg_id = k97Var.f1();
            tL_messages_sendBotRequestedPeer.button_id = this.c.button_id;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                tL_messages_sendBotRequestedPeer.requested_peers.add(qh7.s1(chatActivityEnterView.R).j1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer, null);
        }
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        int i3 = ChatActivityEnterView.W7;
        if (!arrayList.isEmpty()) {
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            ChatActivityEnterView chatActivityEnterView = this.a;
            qh7 s1 = qh7.s1(chatActivityEnterView.R);
            k97 k97Var = this.b;
            tL_messages_sendBotRequestedPeer.peer = s1.m1(k97Var.k.peer_id);
            tL_messages_sendBotRequestedPeer.flags |= 1;
            tL_messages_sendBotRequestedPeer.msg_id = k97Var.f1();
            tL_messages_sendBotRequestedPeer.button_id = this.c.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                hashSet.add(Long.valueOf(((fk7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(qh7.s1(chatActivityEnterView.R).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer, null);
        }
        xl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }
}
