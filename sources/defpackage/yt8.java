package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yt8 implements ed6 {
    public final byte a;
    public final wz0 b;

    public yt8(wz0 wz0Var, byte b) {
        this.a = b;
        this.b = wz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        wz0 wz0Var = this.b;
        switch (b) {
            case 0:
                eu8 eu8Var = (eu8) wz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(eu8Var.t2);
                zv0 zv0Var = new zv0(eu8Var, (byte) 10);
                e eVar = eu8Var.k2;
                if (eVar != null) {
                    zv0Var.setParentFragment(eVar);
                }
                new bu8(eu8Var, zv0Var, eu8Var.getContext(), eu8Var.H0, arrayList).show();
                return;
            default:
                hec hecVar = (hec) wz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(hecVar.b);
                    return;
                }
                return;
        }
    }
}
