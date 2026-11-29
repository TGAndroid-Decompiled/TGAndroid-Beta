package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wx5 extends t99 {
    public final Context c;
    public final xx5 d;

    public wx5(xx5 xx5Var, Context context) {
        this.d = xx5Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.s1.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        TLObject N0;
        String str;
        xx5 xx5Var = this.d;
        long B1 = s67.B1((TLRPC.Peer) xx5Var.s1.get(i));
        int i2 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i3 = xx5Var.a;
        if (i2 > 0) {
            N0 = ye7.t1(i3).Y1(Long.valueOf(B1));
            str = nd6.M0(2131742969, null);
        } else {
            N0 = ye7.t1(i3).N0(Long.valueOf(-B1));
            str = null;
        }
        int i4 = xx5Var.v1;
        View view = xa9Var.a;
        boolean z = false;
        if (i4 == 0) {
            hha hhaVar = (hha) view;
            if (B1 == s67.B1(xx5Var.w1)) {
                z = true;
            }
            hhaVar.c(B1, z, null);
            return;
        }
        ue5 ue5Var = (ue5) view;
        if (i != b() - 1) {
            z = true;
        }
        ue5Var.e(N0, null, str, z);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View ue5Var;
        int i2 = this.d.v1;
        if (i2 == 0) {
            ue5Var = new hha(2, null, this.c);
            ue5Var.setLayoutParams(new ja9(hm.L(80.0f), hm.L(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            ue5Var = new ue5(2, 0, null, this.c, false, z);
        }
        return new xa9(ue5Var);
    }

    @Override
    public final void y(xa9 xa9Var) {
        long j;
        xa9Var.b();
        long B1 = s67.B1(this.d.w1);
        View view = xa9Var.a;
        boolean z = true;
        if (view instanceof ue5) {
            ue5 ue5Var = (ue5) view;
            Object object = ue5Var.getObject();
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
            ue5Var.c(z, false);
            return;
        }
        hha hhaVar = (hha) view;
        if (B1 != hhaVar.getCurrentDialog()) {
            z = false;
        }
        hhaVar.b(z, false);
    }
}
