package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class y1a implements View.OnClickListener {
    public final byte a;
    public final g2a b;

    public y1a(g2a g2aVar, byte b) {
        this.a = b;
        this.b = g2aVar;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        g2a g2aVar = this.b;
        switch (b) {
            case 0:
                mm0 mm0Var = g2aVar.y;
                if (mm0Var != null && mm0Var.e) {
                    boolean z = !mm0Var.f;
                    mm0Var.f = z;
                    ((CheckBoxBase) g2aVar.e.b).f(-1, z, true);
                    d2a d2aVar = g2aVar.H;
                    if (d2aVar != null) {
                        mm0 mm0Var2 = g2aVar.y;
                        boolean z2 = mm0Var2.f;
                        ky9 ky9Var = ((tx9) d2aVar).a;
                        mm0Var2.f = z2;
                        xw9 xw9Var = ky9Var.V3;
                        if (xw9Var != null) {
                            xw9Var.d();
                            ky9Var.V3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                d2a d2aVar2 = g2aVar.H;
                if (d2aVar2 != null) {
                    mm0 mm0Var3 = g2aVar.y;
                    ky9 ky9Var2 = ((tx9) d2aVar2).a;
                    if (mm0Var3 != null && (mm0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = ao2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) mm0Var3.b;
                        y56 Q = ky9Var2.t3.Q(view);
                        Q.Z(j6c.Y(cm.M(3.0f), j6c.u0(j6c.X5, ky9Var2.s3)));
                        Q.r0 = true;
                        Q.p0 = cm.M(350.0f);
                        Q.h(new ex9(ky9Var2, mm0Var3, (byte) 22), on6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            Q.h(null, rg7.b(pageblockpreformatted.language), true);
                        }
                        Q.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            Q.h(new es9(ky9Var2, mm0Var3, str, (byte) 5), rg7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        Q.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
