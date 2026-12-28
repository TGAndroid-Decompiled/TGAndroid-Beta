package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class zt9 implements View.OnClickListener {
    public final byte a;
    public final hu9 b;

    public zt9(hu9 hu9Var, byte b) {
        this.a = b;
        this.b = hu9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        hu9 hu9Var = this.b;
        switch (b) {
            case 0:
                nm0 nm0Var = hu9Var.y;
                if (nm0Var != null && nm0Var.e) {
                    boolean z = !nm0Var.f;
                    nm0Var.f = z;
                    ((CheckBoxBase) hu9Var.e.b).f(-1, z, true);
                    eu9 eu9Var = hu9Var.H;
                    if (eu9Var != null) {
                        nm0 nm0Var2 = hu9Var.y;
                        boolean z2 = nm0Var2.f;
                        mq9 mq9Var = ((wp9) eu9Var).a;
                        nm0Var2.f = z2;
                        bp9 bp9Var = mq9Var.U3;
                        if (bp9Var != null) {
                            bp9Var.d();
                            mq9Var.U3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                eu9 eu9Var2 = hu9Var.H;
                if (eu9Var2 != null) {
                    nm0 nm0Var3 = hu9Var.y;
                    mq9 mq9Var2 = ((wp9) eu9Var2).a;
                    if (nm0Var3 != null && (nm0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = fm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) nm0Var3.b;
                        g16 b0 = mq9Var2.s3.b0(view);
                        b0.Z(aje.Z(nm.M(3.0f), aje.u0(aje.X5, mq9Var2.r3)));
                        b0.r0 = true;
                        b0.p0 = nm.M(350.0f);
                        b0.h(new ip9(mq9Var2, nm0Var3, (byte) 22), ki6.M0(2131753952, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            b0.h(null, ta7.b(pageblockpreformatted.language), true);
                        }
                        b0.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            b0.h(new d89(mq9Var2, nm0Var3, str, (byte) 9), ta7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        b0.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
