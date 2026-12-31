package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.ui.Components.CheckBoxBase;
public final class yp9 implements View.OnClickListener {
    public final byte a;
    public final cq9 b;

    public yp9(cq9 cq9Var, byte b) {
        this.a = b;
        this.b = cq9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                hm0 hm0Var = cq9Var.y;
                if (hm0Var != null && hm0Var.e) {
                    boolean z = !hm0Var.f;
                    hm0Var.f = z;
                    ((CheckBoxBase) cq9Var.e.b).f(-1, z, true);
                    yl9 yl9Var = cq9Var.H;
                    if (yl9Var != null) {
                        hm0 hm0Var2 = cq9Var.y;
                        boolean z2 = hm0Var2.f;
                        om9 om9Var = yl9Var.a;
                        hm0Var2.f = z2;
                        dl9 dl9Var = om9Var.U3;
                        if (dl9Var != null) {
                            dl9Var.d();
                            om9Var.U3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                yl9 yl9Var2 = cq9Var.H;
                if (yl9Var2 != null) {
                    hm0 hm0Var3 = cq9Var.y;
                    om9 om9Var2 = yl9Var2.a;
                    if (hm0Var3 != null && (hm0Var3.b instanceof llc) && (set = tk2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        llc llcVar = (llc) hm0Var3.b;
                        wx5 Z = om9Var2.s3.Z(view);
                        Z.Z(ave.Z(pm.M(3.0f), ave.u0(ave.X5, om9Var2.r3)));
                        Z.r0 = true;
                        Z.p0 = pm.M(350.0f);
                        Z.h(new kl9(om9Var2, hm0Var3, (byte) 22), rf6.M0(2131753952, null), TextUtils.isEmpty(llcVar.language));
                        if (!TextUtils.isEmpty(llcVar.language)) {
                            Z.h(null, w77.b(llcVar.language), true);
                        }
                        Z.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            Z.h(new yy8(om9Var2, hm0Var3, str, (byte) 11), w77.b(str), TextUtils.equals(str, llcVar.language));
                        }
                        Z.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
