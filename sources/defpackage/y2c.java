package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y2c extends la {
    public final a3c d;

    public y2c(a3c a3cVar) {
        this.d = a3cVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        return ((z2c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        long j;
        String M0;
        a3c a3cVar = this.d;
        ArrayList arrayList = a3cVar.d;
        if (((z2c) arrayList.get(i)).a == 2) {
            z0c z0cVar = (z0c) xa9Var.a;
            long j2 = a3cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((z2c) arrayList.get(i)).c;
            df0 df0Var = z0cVar.b;
            boolean z = false;
            up4.q(df0Var, tL_forumTopic, false, false, null);
            if (df0Var != null && df0Var.getImageReceiver() != null && (df0Var.getImageReceiver().t() instanceof tp4)) {
                ((tp4) df0Var.getImageReceiver().t()).a(brb.w0(null, brb.c9, false));
            }
            z0cVar.c.setText(tL_forumTopic.title);
            TextView textView = z0cVar.d;
            ye7 t1 = ye7.t1(aec.t0);
            if (t1.getMessagesController().q2(j2, tL_forumTopic.id, null)) {
                int i2 = t1.X3.getInt("notifyuntil_" + nr7.p(j2, j, false), 0);
                if (i2 >= t1.getConnectionsManager().getCurrentTime()) {
                    M0 = nd6.a0("NotificationsMutedForHint", null, 2131747595, nd6.c0(i2));
                } else {
                    M0 = nd6.M0(2131747596, null);
                }
            } else {
                M0 = nd6.M0(2131747551, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((z2c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            z0cVar.a = z;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        tnb tnbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        tnb tnbVar2 = new tnb(viewGroup.getContext());
                        tnbVar2.k(nd6.M0(2131747610, null), false);
                        tnbVar2.g(-1, brb.p7);
                        asb.h(brb.d6, null, tnbVar2);
                        tnbVar = tnbVar2;
                    }
                    return ow6.h(view, view, -1, -2);
                }
                tnbVar = new kfa(viewGroup.getContext(), (mk9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                df0 df0Var = new df0(context);
                frameLayout.b = df0Var;
                frameLayout.addView(df0Var, dve.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                te4.w(textView, brb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, dve.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                asb.X(textView2, brb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, dve.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                asb.h(brb.d6, null, frameLayout);
                tnbVar = frameLayout;
            }
        } else {
            tnb tnbVar3 = new tnb(viewGroup.getContext());
            tnbVar3.o(2131232105, nd6.M0(2131747618, null), true);
            tnbVar3.g(brb.v6, brb.u6);
            asb.h(brb.d6, null, tnbVar3);
            tnbVar = tnbVar3;
        }
        view = tnbVar;
        return ow6.h(view, view, -1, -2);
    }
}
