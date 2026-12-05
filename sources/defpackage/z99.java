package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class z99 extends yd9 {
    public final int c;
    public final Context d;
    public final hvb e;
    public final boolean f;
    public final ga9 h;

    public z99(ga9 ga9Var, int i, Context context, hvb hvbVar, boolean z) {
        this.h = ga9Var;
        this.c = i;
        this.d = context;
        this.e = hvbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        ga9 ga9Var = this.h;
        int size = ga9Var.n.size();
        if (!ga9Var.I.isEmpty() && !kh7.s1(this.c).N3()) {
            i = 1;
        } else {
            i = 0;
        }
        return size + i;
    }

    @Override
    public final int d(int i) {
        if (i < this.h.n.size()) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        if (ue9Var.f == 0) {
            ((w99) ue9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout w99Var;
        if (i != 0) {
            ga9 ga9Var = this.h;
            z77 z77Var = ga9Var.K;
            if (z77Var != null) {
                if (z77Var.getParent() != null) {
                    ((ViewGroup) ga9Var.K.getParent()).removeView(ga9Var.K);
                }
            } else {
                ga9Var.e();
            }
            Context context = this.d;
            w99Var = new FrameLayout(context);
            View view = new View(context);
            jwb.i(view, jwb.K(0.06f, lvb.E8), this.e);
            w99Var.addView(view, j0f.c(8.0f, -1));
            w99Var.addView(ga9Var.K, j0f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            w99Var = new w99(0, this.c, this.e, this.d, true, this.f);
        }
        return new ue9(w99Var);
    }
}
