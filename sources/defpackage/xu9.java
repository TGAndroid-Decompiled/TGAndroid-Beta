package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class xu9 implements View.OnClickListener {
    public final byte a;
    public final fv9 b;

    public xu9(fv9 fv9Var, byte b) {
        this.a = b;
        this.b = fv9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        fv9 fv9Var = this.b;
        switch (b) {
            case 0:
                wl0 wl0Var = fv9Var.y;
                if (wl0Var != null && wl0Var.e) {
                    boolean z = !wl0Var.f;
                    wl0Var.f = z;
                    ((CheckBoxBase) fv9Var.e.b).f(-1, z, true);
                    cv9 cv9Var = fv9Var.E;
                    if (cv9Var != null) {
                        wl0 wl0Var2 = fv9Var.y;
                        boolean z2 = wl0Var2.f;
                        jr9 jr9Var = ((tq9) cv9Var).a;
                        wl0Var2.f = z2;
                        xp9 xp9Var = jr9Var.S3;
                        if (xp9Var != null) {
                            xp9Var.d();
                            jr9Var.S3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                cv9 cv9Var2 = fv9Var.E;
                if (cv9Var2 != null) {
                    wl0 wl0Var3 = fv9Var.y;
                    jr9 jr9Var2 = ((tq9) cv9Var2).a;
                    if (wl0Var3 != null && (wl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = xm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) wl0Var3.b;
                        s06 G = jr9Var2.q3.G(view);
                        G.Z(cyb.Y(bm.M(3.0f), cyb.u0(cyb.X5, jr9Var2.p3)));
                        G.r0 = true;
                        G.p0 = bm.M(350.0f);
                        G.h(new fq9(jr9Var2, wl0Var3, (byte) 22), hi6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            G.h(null, xa7.b(pageblockpreformatted.language), true);
                        }
                        G.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            G.h(new eq9(jr9Var2, wl0Var3, str, (byte) 2), xa7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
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
