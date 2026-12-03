package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wz5 extends kc9 {
    public final Context c;
    public final xz5 d;

    public wz5(xz5 xz5Var, Context context) {
        this.d = xz5Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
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
    public final void t(od9 od9Var, int i) {
        TLObject M0;
        String str;
        xz5 xz5Var = this.d;
        long B1 = s87.B1((TLRPC.Peer) xz5Var.o1.get(i));
        int i2 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i3 = xz5Var.a;
        if (i2 > 0) {
            M0 = yg7.s1(i3).X1(Long.valueOf(B1));
            str = of6.M0(2131742987, null);
        } else {
            M0 = yg7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        int i4 = xz5Var.r1;
        View view = od9Var.a;
        boolean z = false;
        if (i4 == 0) {
            bka bkaVar = (bka) view;
            if (B1 == s87.B1(xz5Var.s1)) {
                z = true;
            }
            bkaVar.c(B1, z, null);
            return;
        }
        ug5 ug5Var = (ug5) view;
        if (i != b() - 1) {
            z = true;
        }
        ug5Var.e(M0, null, str, z);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View ug5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            ug5Var = new bka(2, null, this.c);
            ug5Var.setLayoutParams(new ad9(ol.M(80.0f), ol.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            ug5Var = new ug5(2, 0, null, this.c, false, z);
        }
        return new od9(ug5Var);
    }

    @Override
    public final void y(od9 od9Var) {
        long j;
        od9Var.b();
        long B1 = s87.B1(this.d.s1);
        View view = od9Var.a;
        boolean z = true;
        if (view instanceof ug5) {
            ug5 ug5Var = (ug5) view;
            Object object = ug5Var.getObject();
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
            ug5Var.c(z, false);
            return;
        }
        bka bkaVar = (bka) view;
        if (B1 != bkaVar.getCurrentDialog()) {
            z = false;
        }
        bkaVar.b(z, false);
    }
}
