package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class zp6 extends hj0 {
    public final Context x;
    public final krd y;

    public zp6(krd krdVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = krdVar;
        new it4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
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
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            bq6 bq6Var = (bq6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            bq6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((mh5) view).setText(qo6.M0(2131748391, null));
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View mh5Var;
        krd krdVar = this.y;
        Context context = this.x;
        if (i == 0) {
            mh5Var = new bq6(context, krdVar);
        } else {
            mh5Var = new mh5(context, krdVar);
        }
        return new pp9(mh5Var);
    }
}
