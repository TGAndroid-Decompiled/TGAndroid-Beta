package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z86 extends tn9 {
    public final Context c;
    public final a96 d;

    public z86(a96 a96Var, Context context) {
        this.d = a96Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.r1.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        TLObject O0;
        String str;
        a96 a96Var = this.d;
        long F1 = qh7.F1((TLRPC.Peer) a96Var.r1.get(i));
        int i2 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        int i3 = a96Var.a;
        if (i2 > 0) {
            O0 = cq7.w1(i3).b2(Long.valueOf(F1));
            str = uo6.M0(2131742794, null);
        } else {
            O0 = cq7.w1(i3).O0(Long.valueOf(-F1));
            str = null;
        }
        int i4 = a96Var.u1;
        View view = vo9Var.a;
        boolean z = false;
        if (i4 == 0) {
            mwa mwaVar = (mwa) view;
            if (F1 == qh7.F1(a96Var.v1)) {
                z = true;
            }
            mwaVar.c(F1, z, null);
            return;
        }
        ip5 ip5Var = (ip5) view;
        if (i != b() - 1) {
            z = true;
        }
        ip5Var.e(O0, null, str, z);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View ip5Var;
        int i2 = this.d.u1;
        if (i2 == 0) {
            ip5Var = new mwa(2, null, this.c);
            ip5Var.setLayoutParams(new ho9(cn.M(80.0f), cn.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            ip5Var = new ip5(2, 0, null, this.c, false, z);
        }
        return new vo9(ip5Var);
    }

    @Override
    public final void y(vo9 vo9Var) {
        long j;
        vo9Var.b();
        long F1 = qh7.F1(this.d.v1);
        View view = vo9Var.a;
        boolean z = true;
        if (view instanceof ip5) {
            ip5 ip5Var = (ip5) view;
            Object object = ip5Var.getObject();
            if (object != null) {
                if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = ((TLRPC.User) object).id;
                }
            } else {
                j = 0;
            }
            if (F1 != j) {
                z = false;
            }
            ip5Var.c(z, false);
            return;
        }
        mwa mwaVar = (mwa) view;
        if (F1 != mwaVar.getCurrentDialog()) {
            z = false;
        }
        mwaVar.b(z, false);
    }
}
