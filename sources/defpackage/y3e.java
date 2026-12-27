package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y3e extends oa {
    public final a4e d;

    public y3e(a4e a4eVar) {
        this.d = a4eVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        return ((z3e) this.d.d.get(i)).a;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        long j;
        String M0;
        a4e a4eVar = this.d;
        ArrayList arrayList = a4eVar.d;
        if (((z3e) arrayList.get(i)).a == 2) {
            b2e b2eVar = (b2e) pp9Var.a;
            long j2 = a4eVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((z3e) arrayList.get(i)).c;
            vg0 vg0Var = b2eVar.b;
            boolean z = false;
            jx4.p(vg0Var, tL_forumTopic, false, false, null);
            if (vg0Var != null && vg0Var.getImageReceiver() != null && (vg0Var.getImageReceiver().s() instanceof ix4)) {
                ((ix4) vg0Var.getImageReceiver().s()).a(ord.v0(null, ord.W8, false));
            }
            b2eVar.c.setText(tL_forumTopic.title);
            TextView textView = b2eVar.d;
            kq7 w1 = kq7.w1(mfe.w0);
            if (w1.getMessagesController().t2(j2, tL_forumTopic.id, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + c58.p(j2, j, false), 0);
                if (i2 >= w1.getConnectionsManager().getCurrentTime()) {
                    M0 = qo6.a0("NotificationsMutedForHint", null, 2131747465, qo6.c0(i2));
                } else {
                    M0 = qo6.M0(2131747466, null);
                }
            } else {
                M0 = qo6.M0(2131747421, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((z3e) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            b2eVar.a = z;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        hod hodVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        hod hodVar2 = new hod(viewGroup.getContext());
                        hodVar2.k(qo6.M0(2131747480, null), false);
                        hodVar2.g(-1, ord.j7);
                        qsd.h(ord.X5, null, hodVar2);
                        hodVar = hodVar2;
                    }
                    return qz6.h(view, view, -1, -2);
                }
                hodVar = new iva(viewGroup.getContext(), (de9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                vg0 vg0Var = new vg0(context);
                frameLayout.b = vg0Var;
                frameLayout.addView(vg0Var, tzg.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                kl4.w(textView, ord.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, tzg.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                qsd.X(textView2, ord.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, tzg.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                qsd.h(ord.X5, null, frameLayout);
                hodVar = frameLayout;
            }
        } else {
            hod hodVar3 = new hod(viewGroup.getContext());
            hodVar3.o(2131232114, qo6.M0(2131747488, null), true);
            hodVar3.g(ord.p6, ord.o6);
            qsd.h(ord.X5, null, hodVar3);
            hodVar = hodVar3;
        }
        view = hodVar;
        return qz6.h(view, view, -1, -2);
    }
}
