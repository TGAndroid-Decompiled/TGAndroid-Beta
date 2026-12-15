package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w9c extends oa {
    public final y9c d;

    public w9c(y9c y9cVar) {
        this.d = y9cVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        return ((x9c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        long j;
        String M0;
        y9c y9cVar = this.d;
        ArrayList arrayList = y9cVar.d;
        if (((x9c) arrayList.get(i)).a == 2) {
            z7c z7cVar = (z7c) bh9Var.a;
            long j2 = y9cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((x9c) arrayList.get(i)).c;
            mf0 mf0Var = z7cVar.b;
            boolean z = false;
            ms4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof ls4)) {
                ((ls4) mf0Var.getImageReceiver().t()).a(vxb.v0(null, vxb.W8, false));
            }
            z7cVar.c.setText(tL_forumTopic.title);
            TextView textView = z7cVar.d;
            ij7 s1 = ij7.s1(wkc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + mx7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = fi6.a0("NotificationsMutedForHint", null, 2131747542, fi6.c0(i2));
                } else {
                    M0 = fi6.M0(2131747543, null);
                }
            } else {
                M0 = fi6.M0(2131747498, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((x9c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            z7cVar.a = z;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        pub pubVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        pub pubVar2 = new pub(viewGroup.getContext());
                        pubVar2.k(fi6.M0(2131747557, null), false);
                        pubVar2.g(-1, vxb.j7);
                        xyb.h(vxb.X5, null, pubVar2);
                        pubVar = pubVar2;
                    }
                    return a37.h(view, view, -1, -2);
                }
                pubVar = new wla(viewGroup.getContext(), (ms9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                mf0 mf0Var = new mf0(context);
                frameLayout.b = mf0Var;
                frameLayout.addView(mf0Var, x2f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                zu2.s(textView, vxb.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, x2f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                xyb.X(textView2, vxb.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, x2f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                xyb.h(vxb.X5, null, frameLayout);
                pubVar = frameLayout;
            }
        } else {
            pub pubVar3 = new pub(viewGroup.getContext());
            pubVar3.o(2131232109, fi6.M0(2131747565, null), true);
            pubVar3.g(vxb.p6, vxb.o6);
            xyb.h(vxb.X5, null, pubVar3);
            pubVar = pubVar3;
        }
        view = pubVar;
        return a37.h(view, view, -1, -2);
    }
}
