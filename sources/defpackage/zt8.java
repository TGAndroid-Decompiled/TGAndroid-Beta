package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class zt8 implements fd6 {
    public final byte a;
    public final wz0 b;

    public zt8(wz0 wz0Var, byte b) {
        this.a = b;
        this.b = wz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        wz0 wz0Var = this.b;
        switch (b) {
            case 0:
                fu8 fu8Var = (fu8) wz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(fu8Var.t2);
                zv0 zv0Var = new zv0(fu8Var, (byte) 10);
                e eVar = fu8Var.k2;
                if (eVar != null) {
                    zv0Var.setParentFragment(eVar);
                }
                new cu8(fu8Var, zv0Var, fu8Var.getContext(), fu8Var.H0, arrayList).show();
                return;
            default:
                jec jecVar = (jec) wz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(jecVar.b);
                    return;
                }
                return;
        }
    }
}
