package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yue extends ma {
    public final ave d;

    public yue(ave aveVar) {
        this.d = aveVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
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
        return ((zue) this.d.d.get(i)).a;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        long j;
        String M0;
        ave aveVar = this.d;
        ArrayList arrayList = aveVar.d;
        if (((zue) arrayList.get(i)).a == 2) {
            ate ateVar = (ate) kg9Var.a;
            long j2 = aveVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((zue) arrayList.get(i)).c;
            cg0 cg0Var = ateVar.b;
            boolean z = false;
            kt4.p(cg0Var, tL_forumTopic, false, false, null);
            if (cg0Var != null && cg0Var.getImageReceiver() != null && (cg0Var.getImageReceiver().s() instanceof jt4)) {
                ((jt4) cg0Var.getImageReceiver().s()).a(aje.v0(null, aje.W8, false));
            }
            ateVar.c.setText(tL_forumTopic.title);
            TextView textView = ateVar.d;
            gj7 w1 = gj7.w1(b6f.w0);
            if (w1.getMessagesController().t2(j2, tL_forumTopic.id, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + xx7.p(j2, j, false), 0);
                if (i2 >= w1.getConnectionsManager().getCurrentTime()) {
                    M0 = ki6.a0("NotificationsMutedForHint", null, 2131747465, ki6.c0(i2));
                } else {
                    M0 = ki6.M0(2131747466, null);
                }
            } else {
                M0 = ki6.M0(2131747421, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((zue) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            ateVar.a = z;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        tfe tfeVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        tfe tfeVar2 = new tfe(viewGroup.getContext());
                        tfeVar2.k(ki6.M0(2131747480, null), false);
                        tfeVar2.g(-1, aje.j7);
                        cke.h(aje.X5, null, tfeVar2);
                        tfeVar = tfeVar2;
                    }
                    return ss6.i(view, view, -1, -2);
                }
                tfeVar = new yka(viewGroup.getContext(), (g59) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                cg0 cg0Var = new cg0(context);
                frameLayout.b = cg0Var;
                frameLayout.addView(cg0Var, nqh.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                rh4.w(textView, aje.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, nqh.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                cke.X(textView2, aje.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, nqh.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                cke.h(aje.X5, null, frameLayout);
                tfeVar = frameLayout;
            }
        } else {
            tfe tfeVar3 = new tfe(viewGroup.getContext());
            tfeVar3.o(2131232114, ki6.M0(2131747488, null), true);
            tfeVar3.g(aje.p6, aje.o6);
            cke.h(aje.X5, null, tfeVar3);
            tfeVar = tfeVar3;
        }
        view = tfeVar;
        return ss6.i(view, view, -1, -2);
    }
}
