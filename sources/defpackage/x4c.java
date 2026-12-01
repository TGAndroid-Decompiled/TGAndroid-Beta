package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x4c extends kx5 {
    public boolean e;
    public final y4c f;

    public x4c(y4c y4cVar) {
        this.f = y4cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, zc9 zc9Var) {
        super.a(recyclerView, zc9Var);
        zc9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, zc9 zc9Var) {
        y4c y4cVar = this.f;
        ArrayList arrayList = y4cVar.b;
        int m = kx5.m(0, 0);
        int b = zc9Var.b();
        if (b >= 0 && b < arrayList.size() && ((q4c) arrayList.get(b)).c != null && ae2.y(15, y4cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((q4c) arrayList.get(b)).c;
            if (y4cVar.b0.isEmpty()) {
                View view = zc9Var.a;
                if ((view instanceof v4c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((v4c) view).setSliding(true);
                    return kx5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return kx5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, zc9 zc9Var, zc9 zc9Var2) {
        int b;
        y4c y4cVar = this.f;
        ArrayList arrayList = y4cVar.b;
        if (zc9Var.f == zc9Var2.f && (b = zc9Var2.b()) >= 0 && b < arrayList.size() && ((q4c) arrayList.get(b)).c != null && ((q4c) arrayList.get(b)).c.pinned) {
            p4c p4cVar = y4cVar.r;
            int b2 = zc9Var.b();
            int b3 = zc9Var2.b();
            y4c y4cVar2 = p4cVar.d;
            ArrayList arrayList2 = y4cVar2.b;
            arrayList2.add(b3, (q4c) arrayList2.remove(b2));
            hc9 itemAnimator = y4cVar2.O.getItemAnimator();
            m4c m4cVar = y4cVar2.J0;
            if (itemAnimator != m4cVar) {
                y4cVar2.O.setItemAnimator(m4cVar);
            }
            p4cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(zc9 zc9Var, int i) {
        y4c y4cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = y4cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((q4c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            y4cVar.getMessagesController().h4.w(arrayList2, y4cVar.a);
            return;
        }
        y4cVar.O.M0(false);
        zc9Var.a.setPressed(true);
    }

    @Override
    public final void r(zc9 zc9Var) {
        if (zc9Var != null) {
            v4c v4cVar = (v4c) zc9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = v4cVar.O;
            y4c y4cVar = this.f;
            if (tL_forumTopic != null) {
                x3c x3cVar = y4cVar.getMessagesController().h4;
                long j = y4cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = v4cVar.O;
                x3cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            y4cVar.d1 = v4cVar;
            int i = w4c.o3;
            y4cVar.O.H1(!v4cVar.O.hidden, v4cVar);
            y4cVar.Z0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = v4cVar.d5;
            if (tL_forumTopic3 != null) {
                v4cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
