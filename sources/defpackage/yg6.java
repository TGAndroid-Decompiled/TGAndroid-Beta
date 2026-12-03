package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class yg6 extends nh0 {
    public final Context x;
    public final stb y;

    public yg6(stb stbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = stbVar;
        new mn4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(pd9 pd9Var) {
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
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ah6 ah6Var = (ah6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            ah6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((i95) view).setText(qf6.M0(2131748495, null));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View i95Var;
        stb stbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            i95Var = new ah6(context, stbVar);
        } else {
            i95Var = new i95(context, stbVar);
        }
        return new pd9(i95Var);
    }
}
