package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xz5 extends lc9 {
    public final Context c;
    public final yz5 d;

    public xz5(yz5 yz5Var, Context context) {
        this.d = yz5Var;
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
        yz5 yz5Var = this.d;
        long B1 = t87.B1((TLRPC.Peer) yz5Var.o1.get(i));
        int i2 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i3 = yz5Var.a;
        if (i2 > 0) {
            M0 = zg7.s1(i3).X1(Long.valueOf(B1));
            str = pf6.M0(2131742987, null);
        } else {
            M0 = zg7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        int i4 = yz5Var.r1;
        View view = pd9Var.a;
        boolean z = false;
        if (i4 == 0) {
            cka ckaVar = (cka) view;
            if (B1 == t87.B1(yz5Var.s1)) {
                z = true;
            }
            ckaVar.c(B1, z, null);
            return;
        }
        vg5 vg5Var = (vg5) view;
        if (i != b() - 1) {
            z = true;
        }
        vg5Var.e(M0, null, str, z);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View vg5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            vg5Var = new cka(2, null, this.c);
            vg5Var.setLayoutParams(new bd9(ol.M(80.0f), ol.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            vg5Var = new vg5(2, 0, null, this.c, false, z);
        }
        return new pd9(vg5Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        long j;
        pd9Var.b();
        long B1 = t87.B1(this.d.s1);
        View view = pd9Var.a;
        boolean z = true;
        if (view instanceof vg5) {
            vg5 vg5Var = (vg5) view;
            Object object = vg5Var.getObject();
            if (object != null) {
                if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = ((TLRPC.User) object).id;
                }
            } else {
                j = 0;
            }
            if (B1 != j) {
                z = false;
            }
            vg5Var.c(z, false);
            return;
        }
        cka ckaVar = (cka) view;
        if (B1 != ckaVar.getCurrentDialog()) {
            z = false;
        }
        ckaVar.b(z, false);
    }
}
