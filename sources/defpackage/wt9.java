package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class wt9 implements View.OnClickListener {
    public final byte a;
    public final fu9 b;

    public wt9(fu9 fu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                vl0 vl0Var = fu9Var.y;
                if (vl0Var != null && vl0Var.e) {
                    boolean z = !vl0Var.f;
                    vl0Var.f = z;
                    ((CheckBoxBase) fu9Var.e.b).f(-1, z, true);
                    cu9 cu9Var = fu9Var.E;
                    if (cu9Var != null) {
                        vl0 vl0Var2 = fu9Var.y;
                        boolean z2 = vl0Var2.f;
                        jq9 jq9Var = ((tp9) cu9Var).a;
                        vl0Var2.f = z2;
                        wo9 wo9Var = jq9Var.S3;
                        if (wo9Var != null) {
                            wo9Var.d();
                            jq9Var.S3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                cu9 cu9Var2 = fu9Var.E;
                if (cu9Var2 != null) {
                    vl0 vl0Var3 = fu9Var.y;
                    jq9 jq9Var2 = ((tp9) cu9Var2).a;
                    if (vl0Var3 != null && (vl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = lm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) vl0Var3.b;
                        wz5 D = jq9Var2.q3.D(view);
                        D.Z(nwb.b0(bm.M(3.0f), nwb.w0(nwb.d6, jq9Var2.p3)));
                        D.r0 = true;
                        D.p0 = bm.M(350.0f);
                        D.h(new dp9(jq9Var2, vl0Var3, (byte) 22), kh6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            D.h(null, ma7.b(pageblockpreformatted.language), true);
                        }
                        D.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            D.h(new wd8(jq9Var2, vl0Var3, str, (byte) 29), ma7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        D.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
