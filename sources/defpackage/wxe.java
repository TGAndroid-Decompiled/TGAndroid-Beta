package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wxe extends k16 {
    public boolean e;
    public final xxe f;

    public wxe(xxe xxeVar) {
        this.f = xxeVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, ci9 ci9Var) {
        super.a(recyclerView, ci9Var);
        ci9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ci9 ci9Var) {
        xxe xxeVar = this.f;
        ArrayList arrayList = xxeVar.b;
        int m = k16.m(0, 0);
        int b = ci9Var.b();
        if (b >= 0 && b < arrayList.size() && ((qxe) arrayList.get(b)).c != null && qe2.y(15, xxeVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((qxe) arrayList.get(b)).c;
            if (xxeVar.e0.isEmpty()) {
                View view = ci9Var.a;
                if ((view instanceof uxe) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((uxe) view).setSliding(true);
                    return k16.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return k16.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2) {
        int b;
        xxe xxeVar = this.f;
        ArrayList arrayList = xxeVar.b;
        if (ci9Var.f == ci9Var2.f && (b = ci9Var2.b()) >= 0 && b < arrayList.size() && ((qxe) arrayList.get(b)).c != null && ((qxe) arrayList.get(b)).c.pinned) {
            pxe pxeVar = xxeVar.r;
            int b2 = ci9Var.b();
            int b3 = ci9Var2.b();
            xxe xxeVar2 = pxeVar.d;
            ArrayList arrayList2 = xxeVar2.b;
            arrayList2.add(b3, (qxe) arrayList2.remove(b2));
            lh9 itemAnimator = xxeVar2.R.getItemAnimator();
            mxe mxeVar = xxeVar2.M0;
            if (itemAnimator != mxeVar) {
                xxeVar2.R.setItemAnimator(mxeVar);
            }
            pxeVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(ci9 ci9Var, int i) {
        xxe xxeVar = this.f;
        if (i == 0) {
            ArrayList arrayList = xxeVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((qxe) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            xxeVar.getMessagesController().m4.x(arrayList2, xxeVar.a);
            return;
        }
        xxeVar.R.P0(false);
        ci9Var.a.setPressed(true);
    }

    @Override
    public final void r(ci9 ci9Var) {
        if (ci9Var != null) {
            uxe uxeVar = (uxe) ci9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = uxeVar.Q;
            xxe xxeVar = this.f;
            if (tL_forumTopic != null) {
                wwe wweVar = xxeVar.getMessagesController().m4;
                long j = xxeVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = uxeVar.Q;
                wweVar.B(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            xxeVar.g1 = uxeVar;
            int i = vxe.r3;
            xxeVar.R.K1(!uxeVar.Q.hidden, uxeVar);
            xxeVar.h1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = uxeVar.g5;
            if (tL_forumTopic3 != null) {
                uxeVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
