package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
public abstract class yg5 extends of9 implements GroupCallMessagesController.CallMessageListener {
    public List c;
    public boolean d;
    public int e;
    public h4c f;

    @Override
    public final int b() {
        List list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(0, groupCallMessage);
        i(0);
    }

    @Override
    public final void onPopGroupCallMessage() {
        List list = this.c;
        if (list != null && !list.isEmpty()) {
            int size = this.c.size() - 1;
            this.c.remove(size);
            s(size);
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        wg5 wg5Var = (wg5) kg9Var;
        List list = this.c;
        if (list != null && list.size() > i) {
            ((xg5) wg5Var.a).set((GroupCallMessage) this.c.get(i));
        }
    }
}
