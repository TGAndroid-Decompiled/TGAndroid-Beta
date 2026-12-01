package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x4c extends ka {
    public final z4c d;

    public x4c(z4c z4cVar) {
        this.d = z4cVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i == 1 || i == 2 || i == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.d.size();
    }

    @Override
    public final int d(int i) {
        return ((y4c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        long j;
        String M0;
        z4c z4cVar = this.d;
        ArrayList arrayList = z4cVar.d;
        if (((y4c) arrayList.get(i)).a == 2) {
            z2c z2cVar = (z2c) vc9Var.a;
            long j2 = z4cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((y4c) arrayList.get(i)).c;
            ne0 ne0Var = z2cVar.b;
            boolean z = false;
            qq4.q(ne0Var, tL_forumTopic, false, false, null);
            if (ne0Var != null && ne0Var.getImageReceiver() != null && (ne0Var.getImageReceiver().t() instanceof pq4)) {
                ((pq4) ne0Var.getImageReceiver().t()).a(zsb.w0(null, zsb.c9, false));
            }
            z2cVar.c.setText(tL_forumTopic.title);
            TextView textView = z2cVar.d;
            fg7 s1 = fg7.s1(yfc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + lt7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = ue6.a0("NotificationsMutedForHint", null, 2131747619, ue6.c0(i2));
                } else {
                    M0 = ue6.M0(2131747620, null);
                }
            } else {
                M0 = ue6.M0(2131747575, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((y4c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            z2cVar.a = z;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        spb spbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        spb spbVar2 = new spb(viewGroup.getContext());
                        spbVar2.k(ue6.M0(2131747634, null), false);
                        spbVar2.g(-1, zsb.p7);
                        xtb.h(zsb.d6, null, spbVar2);
                        spbVar = spbVar2;
                    }
                    return rw6.h(view, view, -1, -2);
                }
                spbVar = new lha(viewGroup.getContext(), (jm9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                ne0 ne0Var = new ne0(context);
                frameLayout.b = ne0Var;
                frameLayout.addView(ne0Var, rxe.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                nf4.x(textView, zsb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, rxe.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                xtb.X(textView2, zsb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, rxe.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                xtb.h(zsb.d6, null, frameLayout);
                spbVar = frameLayout;
            }
        } else {
            spb spbVar3 = new spb(viewGroup.getContext());
            spbVar3.o(2131232107, ue6.M0(2131747642, null), true);
            spbVar3.g(zsb.v6, zsb.u6);
            xtb.h(zsb.d6, null, spbVar3);
            spbVar = spbVar3;
        }
        view = spbVar;
        return rw6.h(view, view, -1, -2);
    }
}
