package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y7c extends xz5 {
    public boolean e;
    public final z7c f;

    public y7c(z7c z7cVar) {
        this.f = z7cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, zf9 zf9Var) {
        super.a(recyclerView, zf9Var);
        zf9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, zf9 zf9Var) {
        z7c z7cVar = this.f;
        ArrayList arrayList = z7cVar.b;
        int m = xz5.m(0, 0);
        int b = zf9Var.b();
        if (b >= 0 && b < arrayList.size() && ((s7c) arrayList.get(b)).c != null && ve2.y(15, z7cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((s7c) arrayList.get(b)).c;
            if (z7cVar.b0.isEmpty()) {
                View view = zf9Var.a;
                if ((view instanceof w7c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((w7c) view).setSliding(true);
                    return xz5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return xz5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        int b;
        z7c z7cVar = this.f;
        ArrayList arrayList = z7cVar.b;
        if (zf9Var.f == zf9Var2.f && (b = zf9Var2.b()) >= 0 && b < arrayList.size() && ((s7c) arrayList.get(b)).c != null && ((s7c) arrayList.get(b)).c.pinned) {
            r7c r7cVar = z7cVar.r;
            int b2 = zf9Var.b();
            int b3 = zf9Var2.b();
            z7c z7cVar2 = r7cVar.d;
            ArrayList arrayList2 = z7cVar2.b;
            arrayList2.add(b3, (s7c) arrayList2.remove(b2));
            if9 itemAnimator = z7cVar2.O.getItemAnimator();
            o7c o7cVar = z7cVar2.J0;
            if (itemAnimator != o7cVar) {
                z7cVar2.O.setItemAnimator(o7cVar);
            }
            r7cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(zf9 zf9Var, int i) {
        z7c z7cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = z7cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((s7c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            z7cVar.getMessagesController().j4.w(arrayList2, z7cVar.a);
            return;
        }
        z7cVar.O.N0(false);
        zf9Var.a.setPressed(true);
    }

    @Override
    public final void r(zf9 zf9Var) {
        if (zf9Var != null) {
            w7c w7cVar = (w7c) zf9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = w7cVar.N;
            z7c z7cVar = this.f;
            if (tL_forumTopic != null) {
                z6c z6cVar = z7cVar.getMessagesController().j4;
                long j = z7cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = w7cVar.N;
                z6cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            z7cVar.d1 = w7cVar;
            int i = x7c.p3;
            z7cVar.O.I1(!w7cVar.N.hidden, w7cVar);
            z7cVar.a1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = w7cVar.c5;
            if (tL_forumTopic3 != null) {
                w7cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
