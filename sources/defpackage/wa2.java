package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class wa2 extends t99 {
    public final xa2 c;

    public wa2(xa2 xa2Var) {
        this.c = xa2Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i <= this.c.i3.O.size()) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        xa2 xa2Var = this.c;
        ya2 ya2Var = xa2Var.i3;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((job) view).setText(nd6.M0(2131743266, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) ya2Var.O.get(i - 1);
            rf1 rf1Var = (rf1) view;
            if (rf1Var.I) {
                ya2Var.P = null;
            }
            if (i >= ya2Var.O.size()) {
                z = false;
            }
            rf1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                ya2Var.P = rf1Var;
                return;
            }
            return;
        }
        fh5 fh5Var = (fh5) view;
        asb.h(brb.d6, xa2Var.o2, fh5Var);
        fh5Var.setText(nd6.M0(2131743267, null));
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        xa2 xa2Var = this.c;
        wqb wqbVar = xa2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new xa9(new job(12, wqbVar, xa2Var.getContext()));
            }
            return new xa9(new nf1(this, xa2Var.getContext(), wqbVar));
        }
        return new xa9(new fh5(xa2Var.getContext(), wqbVar));
    }
}
