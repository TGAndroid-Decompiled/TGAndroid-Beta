package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class wk9 extends to9 {
    public final int c;
    public final Context d;
    public final krd e;
    public final boolean f;
    public final dl9 h;

    public wk9(dl9 dl9Var, int i, Context context, krd krdVar, boolean z) {
        this.h = dl9Var;
        this.c = i;
        this.d = context;
        this.e = krdVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        dl9 dl9Var = this.h;
        int size = dl9Var.n.size();
        if (!dl9Var.L.isEmpty() && !kq7.w1(this.c).T3()) {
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
    public final void t(pp9 pp9Var, int i) {
        if (pp9Var.f == 0) {
            ((tk9) pp9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout tk9Var;
        if (i != 0) {
            dl9 dl9Var = this.h;
            rg7 rg7Var = dl9Var.N;
            if (rg7Var != null) {
                if (rg7Var.getParent() != null) {
                    ((ViewGroup) dl9Var.N.getParent()).removeView(dl9Var.N);
                }
            } else {
                dl9Var.e();
            }
            Context context = this.d;
            tk9Var = new FrameLayout(context);
            View view = new View(context);
            qsd.i(view, qsd.K(0.06f, ord.y8), this.e);
            tk9Var.addView(view, tzg.c(8.0f, -1));
            tk9Var.addView(dl9Var.N, tzg.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            tk9Var = new tk9(0, this.c, this.e, this.d, true, this.f);
        }
        return new pp9(tk9Var);
    }
}
