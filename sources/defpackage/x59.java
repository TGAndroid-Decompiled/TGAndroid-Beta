package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class x59 extends aa9 {
    public final int c;
    public final Context d;
    public final wqb e;
    public final boolean f;
    public final e69 h;

    public x59(e69 e69Var, int i, Context context, wqb wqbVar, boolean z) {
        this.h = e69Var;
        this.c = i;
        this.d = context;
        this.e = wqbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        e69 e69Var = this.h;
        int size = e69Var.n.size();
        if (!e69Var.I.isEmpty() && !ye7.t1(this.c).N3()) {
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
    public final void t(xa9 xa9Var, int i) {
        if (xa9Var.f == 0) {
            ((t59) xa9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout t59Var;
        if (i != 0) {
            e69 e69Var = this.h;
            o57 o57Var = e69Var.K;
            if (o57Var != null) {
                if (o57Var.getParent() != null) {
                    ((ViewGroup) e69Var.K.getParent()).removeView(e69Var.K);
                }
            } else {
                e69Var.e();
            }
            Context context = this.d;
            t59Var = new FrameLayout(context);
            View view = new View(context);
            asb.i(view, asb.K(0.06f, brb.E8), this.e);
            t59Var.addView(view, dve.c(8.0f, -1));
            t59Var.addView(e69Var.K, dve.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            t59Var = new t59(0, this.c, this.e, this.d, true, this.f);
        }
        return new xa9(t59Var);
    }
}
