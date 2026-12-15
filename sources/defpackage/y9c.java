package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y9c extends v06 {
    public boolean e;
    public final z9c f;

    public y9c(z9c z9cVar) {
        this.f = z9cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, eh9 eh9Var) {
        super.a(recyclerView, eh9Var);
        eh9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, eh9 eh9Var) {
        z9c z9cVar = this.f;
        ArrayList arrayList = z9cVar.b;
        int m = v06.m(0, 0);
        int b = eh9Var.b();
        if (b >= 0 && b < arrayList.size() && ((s9c) arrayList.get(b)).c != null && bf2.y(15, z9cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((s9c) arrayList.get(b)).c;
            if (z9cVar.b0.isEmpty()) {
                View view = eh9Var.a;
                if ((view instanceof w9c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((w9c) view).setSliding(true);
                    return v06.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return v06.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2) {
        int b;
        z9c z9cVar = this.f;
        ArrayList arrayList = z9cVar.b;
        if (eh9Var.f == eh9Var2.f && (b = eh9Var2.b()) >= 0 && b < arrayList.size() && ((s9c) arrayList.get(b)).c != null && ((s9c) arrayList.get(b)).c.pinned) {
            r9c r9cVar = z9cVar.r;
            int b2 = eh9Var.b();
            int b3 = eh9Var2.b();
            z9c z9cVar2 = r9cVar.d;
            ArrayList arrayList2 = z9cVar2.b;
            arrayList2.add(b3, (s9c) arrayList2.remove(b2));
            ng9 itemAnimator = z9cVar2.O.getItemAnimator();
            o9c o9cVar = z9cVar2.J0;
            if (itemAnimator != o9cVar) {
                z9cVar2.O.setItemAnimator(o9cVar);
            }
            r9cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(eh9 eh9Var, int i) {
        z9c z9cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = z9cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((s9c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            z9cVar.getMessagesController().j4.w(arrayList2, z9cVar.a);
            return;
        }
        z9cVar.O.O0(false);
        eh9Var.a.setPressed(true);
    }

    @Override
    public final void r(eh9 eh9Var) {
        if (eh9Var != null) {
            w9c w9cVar = (w9c) eh9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = w9cVar.N;
            z9c z9cVar = this.f;
            if (tL_forumTopic != null) {
                z8c z8cVar = z9cVar.getMessagesController().j4;
                long j = z9cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = w9cVar.N;
                z8cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            z9cVar.d1 = w9cVar;
            int i = x9c.p3;
            z9cVar.O.I1(!w9cVar.N.hidden, w9cVar);
            z9cVar.a1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = w9cVar.c5;
            if (tL_forumTopic3 != null) {
                w9cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
