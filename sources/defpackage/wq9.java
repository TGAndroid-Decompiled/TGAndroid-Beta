package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class wq9 implements View.OnClickListener {
    public final byte a;
    public final er9 b;

    public wq9(er9 er9Var, byte b) {
        this.a = b;
        this.b = er9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        er9 er9Var = this.b;
        switch (b) {
            case 0:
                xk0 xk0Var = er9Var.y;
                if (xk0Var != null && xk0Var.e) {
                    boolean z = !xk0Var.f;
                    xk0Var.f = z;
                    ((CheckBoxBase) er9Var.e.b).f(-1, z, true);
                    br9 br9Var = er9Var.E;
                    if (br9Var != null) {
                        xk0 xk0Var2 = er9Var.y;
                        boolean z2 = xk0Var2.f;
                        in9 in9Var = ((sm9) br9Var).a;
                        xk0Var2.f = z2;
                        vl9 vl9Var = in9Var.R3;
                        if (vl9Var != null) {
                            vl9Var.d();
                            in9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                br9 br9Var2 = er9Var.E;
                if (br9Var2 != null) {
                    xk0 xk0Var3 = er9Var.y;
                    in9 in9Var2 = ((sm9) br9Var2).a;
                    if (xk0Var3 != null && (xk0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = pl2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) xk0Var3.b;
                        hx5 A = in9Var2.p3.A(view);
                        A.Z(etb.b0(gl.M(3.0f), etb.v0(etb.d6, in9Var2.o3)));
                        A.k0 = true;
                        A.i0 = gl.M(350.0f);
                        A.h(new cm9(in9Var2, xk0Var3, (byte) 22), ue6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            A.h(null, w77.b(pageblockpreformatted.language), true);
                        }
                        A.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            A.h(new la8(in9Var2, xk0Var3, str, (byte) 28), w77.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        A.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
