package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class wg6 extends mh0 {
    public final Context x;
    public final rtb y;

    public wg6(rtb rtbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = rtbVar;
        new kn4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final TLRPC.TL_messageMediaVenue H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty() && i - 1 >= 0 && i2 < arrayList.size()) {
            return (TLRPC.TL_messageMediaVenue) arrayList.get(i2);
        }
        return null;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            if (this.w) {
                return 3;
            }
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0 && !this.f.isEmpty()) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3 = od9Var.f;
        View view = od9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            yg6 yg6Var = (yg6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            yg6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((g95) view).setText(of6.M0(2131748495, null));
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View g95Var;
        rtb rtbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            g95Var = new yg6(context, rtbVar);
        } else {
            g95Var = new g95(context, rtbVar);
        }
        return new od9(g95Var);
    }
}
