package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class y79 extends bc9 {
    public final int c;
    public final Context d;
    public final ysb e;
    public final boolean f;
    public final f89 h;

    public y79(f89 f89Var, int i, Context context, ysb ysbVar, boolean z) {
        this.h = f89Var;
        this.c = i;
        this.d = context;
        this.e = ysbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        f89 f89Var = this.h;
        int size = f89Var.n.size();
        if (!f89Var.I.isEmpty() && !fg7.s1(this.c).M3()) {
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
    public final void t(yc9 yc9Var, int i) {
        if (yc9Var.f == 0) {
            ((u79) yc9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout u79Var;
        if (i != 0) {
            f89 f89Var = this.h;
            v67 v67Var = f89Var.K;
            if (v67Var != null) {
                if (v67Var.getParent() != null) {
                    ((ViewGroup) f89Var.K.getParent()).removeView(f89Var.K);
                }
            } else {
                f89Var.e();
            }
            Context context = this.d;
            u79Var = new FrameLayout(context);
            View view = new View(context);
            aub.i(view, aub.K(0.06f, ctb.E8), this.e);
            u79Var.addView(view, uxe.c(8.0f, -1));
            u79Var.addView(f89Var.K, uxe.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            u79Var = new u79(0, this.c, this.e, this.d, true, this.f);
        }
        return new yc9(u79Var);
    }
}
