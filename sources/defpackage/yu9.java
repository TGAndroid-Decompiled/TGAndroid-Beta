package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class yu9 implements View.OnClickListener {
    public final byte a;
    public final gv9 b;

    public yu9(gv9 gv9Var, byte b) {
        this.a = b;
        this.b = gv9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        gv9 gv9Var = this.b;
        switch (b) {
            case 0:
                wl0 wl0Var = gv9Var.y;
                if (wl0Var != null && wl0Var.e) {
                    boolean z = !wl0Var.f;
                    wl0Var.f = z;
                    ((CheckBoxBase) gv9Var.e.b).f(-1, z, true);
                    dv9 dv9Var = gv9Var.E;
                    if (dv9Var != null) {
                        wl0 wl0Var2 = gv9Var.y;
                        boolean z2 = wl0Var2.f;
                        kr9 kr9Var = ((uq9) dv9Var).a;
                        wl0Var2.f = z2;
                        yp9 yp9Var = kr9Var.S3;
                        if (yp9Var != null) {
                            yp9Var.d();
                            kr9Var.S3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                dv9 dv9Var2 = gv9Var.E;
                if (dv9Var2 != null) {
                    wl0 wl0Var3 = gv9Var.y;
                    kr9 kr9Var2 = ((uq9) dv9Var2).a;
                    if (wl0Var3 != null && (wl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = xm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) wl0Var3.b;
                        t06 G = kr9Var2.q3.G(view);
                        G.Z(eyb.Y(bm.M(3.0f), eyb.u0(eyb.X5, kr9Var2.p3)));
                        G.r0 = true;
                        G.p0 = bm.M(350.0f);
                        G.h(new gq9(kr9Var2, wl0Var3, (byte) 22), ii6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            G.h(null, ya7.b(pageblockpreformatted.language), true);
                        }
                        G.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            G.h(new fq9(kr9Var2, wl0Var3, str, (byte) 2), ya7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        G.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
