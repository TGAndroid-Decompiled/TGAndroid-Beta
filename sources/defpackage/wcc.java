package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wcc extends oa {
    public final ycc d;

    public wcc(ycc yccVar) {
        this.d = yccVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        return ((xcc) this.d.d.get(i)).a;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        long j;
        String M0;
        ycc yccVar = this.d;
        ArrayList arrayList = yccVar.d;
        if (((xcc) arrayList.get(i)).a == 2) {
            zac zacVar = (zac) cj9Var.a;
            long j2 = yccVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((xcc) arrayList.get(i)).c;
            mf0 mf0Var = zacVar.b;
            boolean z = false;
            ps4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().s() instanceof os4)) {
                ((os4) mf0Var.getImageReceiver().s()).a(p0c.v0(null, p0c.W8, false));
            }
            zacVar.c.setText(tL_forumTopic.title);
            TextView textView = zacVar.d;
            pk7 u1 = pk7.u1(znc.t0);
            if (u1.getMessagesController().r2(j2, tL_forumTopic.id, null)) {
                int i2 = u1.Z3.getInt("notifyuntil_" + vy7.p(j2, j, false), 0);
                if (i2 >= u1.getConnectionsManager().getCurrentTime()) {
                    M0 = wi6.a0("NotificationsMutedForHint", null, 2131747493, wi6.c0(i2));
                } else {
                    M0 = wi6.M0(2131747494, null);
                }
            } else {
                M0 = wi6.M0(2131747449, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((xcc) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            zacVar.a = z;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        gxb gxbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        gxb gxbVar2 = new gxb(viewGroup.getContext());
                        gxbVar2.k(wi6.M0(2131747508, null), false);
                        gxbVar2.g(-1, p0c.j7);
                        r1c.h(p0c.X5, null, gxbVar2);
                        gxbVar = gxbVar2;
                    }
                    return j47.h(view, view, -1, -2);
                }
                gxbVar = new aoa(viewGroup.getContext(), (nu9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                mf0 mf0Var = new mf0(context);
                frameLayout.b = mf0Var;
                frameLayout.addView(mf0Var, o6f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                xu2.s(textView, p0c.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, o6f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                r1c.X(textView2, p0c.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, o6f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                r1c.h(p0c.X5, null, frameLayout);
                gxbVar = frameLayout;
            }
        } else {
            gxb gxbVar3 = new gxb(viewGroup.getContext());
            gxbVar3.o(2131232113, wi6.M0(2131747516, null), true);
            gxbVar3.g(p0c.p6, p0c.o6);
            r1c.h(p0c.X5, null, gxbVar3);
            gxbVar = gxbVar3;
        }
        view = gxbVar;
        return j47.h(view, view, -1, -2);
    }
}
