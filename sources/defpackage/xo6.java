package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class xo6 extends ki0 {
    public final Context x;
    public final f6c y;

    public xo6(f6c f6cVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = f6cVar;
        new js4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(co9 co9Var) {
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
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3 = co9Var.f;
        View view = co9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            zo6 zo6Var = (zo6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            zo6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((og5) view).setText(on6.M0(2131748434, null));
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View og5Var;
        f6c f6cVar = this.y;
        Context context = this.x;
        if (i == 0) {
            og5Var = new zo6(context, f6cVar);
        } else {
            og5Var = new og5(context, f6cVar);
        }
        return new co9(og5Var);
    }
}
