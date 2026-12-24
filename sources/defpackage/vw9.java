package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class vw9 implements View.OnClickListener {
    public final byte a;
    public final dx9 b;

    public vw9(dx9 dx9Var, byte b) {
        this.a = b;
        this.b = dx9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        dx9 dx9Var = this.b;
        switch (b) {
            case 0:
                vl0 vl0Var = dx9Var.y;
                if (vl0Var != null && vl0Var.e) {
                    boolean z = !vl0Var.f;
                    vl0Var.f = z;
                    ((CheckBoxBase) dx9Var.e.b).f(-1, z, true);
                    ax9 ax9Var = dx9Var.E;
                    if (ax9Var != null) {
                        vl0 vl0Var2 = dx9Var.y;
                        boolean z2 = vl0Var2.f;
                        ht9 ht9Var = ((rs9) ax9Var).a;
                        vl0Var2.f = z2;
                        wr9 wr9Var = ht9Var.R3;
                        if (wr9Var != null) {
                            wr9Var.d();
                            ht9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ax9 ax9Var2 = dx9Var.E;
                if (ax9Var2 != null) {
                    vl0 vl0Var3 = dx9Var.y;
                    ht9 ht9Var2 = ((rs9) ax9Var2).a;
                    if (vl0Var3 != null && (vl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = wm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) vl0Var3.b;
                        g16 X = ht9Var2.p3.X(view);
                        X.Z(p0c.Z(bm.M(3.0f), p0c.u0(p0c.X5, ht9Var2.o3)));
                        X.r0 = true;
                        X.p0 = bm.M(350.0f);
                        X.h(new ds9(ht9Var2, vl0Var3, (byte) 22), wi6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            X.h(null, cc7.b(pageblockpreformatted.language), true);
                        }
                        X.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            X.h(new za9(ht9Var2, vl0Var3, str, (byte) 8), cc7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        X.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
