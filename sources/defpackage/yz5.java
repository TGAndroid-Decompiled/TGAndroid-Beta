package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yz5 extends lc9 {
    public final Context c;
    public final zz5 d;

    public yz5(zz5 zz5Var, Context context) {
        this.d = zz5Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.o1.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        TLObject M0;
        String str;
        zz5 zz5Var = this.d;
        long C1 = u87.C1((TLRPC.Peer) zz5Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = zz5Var.a;
        if (i2 > 0) {
            M0 = ah7.s1(i3).X1(Long.valueOf(C1));
            str = qf6.M0(2131742985, null);
        } else {
            M0 = ah7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = zz5Var.r1;
        View view = pd9Var.a;
        boolean z = false;
        if (i4 == 0) {
            cka ckaVar = (cka) view;
            if (C1 == u87.C1(zz5Var.s1)) {
                z = true;
            }
            ckaVar.c(C1, z, null);
            return;
        }
        wg5 wg5Var = (wg5) view;
        if (i != b() - 1) {
            z = true;
        }
        wg5Var.e(M0, null, str, z);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View wg5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            wg5Var = new cka(2, null, this.c);
            wg5Var.setLayoutParams(new bd9(pl.M(80.0f), pl.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            wg5Var = new wg5(2, 0, null, this.c, false, z);
        }
        return new pd9(wg5Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        long j;
        pd9Var.b();
        long C1 = u87.C1(this.d.s1);
        View view = pd9Var.a;
        boolean z = true;
        if (view instanceof wg5) {
            wg5 wg5Var = (wg5) view;
            Object object = wg5Var.getObject();
            if (object != null) {
                if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = ((TLRPC.User) object).id;
                }
            } else {
                j = 0;
            }
            if (C1 != j) {
                z = false;
            }
            wg5Var.c(z, false);
            return;
        }
        cka ckaVar = (cka) view;
        if (C1 != ckaVar.getCurrentDialog()) {
            z = false;
        }
        ckaVar.b(z, false);
    }
}
