package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class x37 extends i47 {
    public final byte E = 1;
    public final Object F;

    public x37(cv0 cv0Var, cv0 cv0Var2, FrameLayout frameLayout, long j) {
        super(cv0Var2, frameLayout, j, true);
        this.F = cv0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    cv0.Y((cv0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                b02 b02Var = (b02) obj;
                w7b w7bVar = b02Var.M1;
                if (this.e.isEmpty()) {
                    if (w7bVar.getVisibility() != 4) {
                        w7bVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    b02Var.r1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public x37(b02 b02Var, e eVar, px0 px0Var, long j) {
        super(eVar, px0Var, j, false);
        this.F = b02Var;
    }
}
