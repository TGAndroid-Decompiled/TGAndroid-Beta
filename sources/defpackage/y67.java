package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class y67 extends j77 {
    public final byte E = 1;
    public final Object F;

    public y67(zv0 zv0Var, zv0 zv0Var2, FrameLayout frameLayout, long j) {
        super(zv0Var2, frameLayout, j, true);
        this.F = zv0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    zv0.a0((zv0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                u02 u02Var = (u02) obj;
                wcb wcbVar = u02Var.M1;
                if (this.e.isEmpty()) {
                    if (wcbVar.getVisibility() != 4) {
                        wcbVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    u02Var.r1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public y67(u02 u02Var, e eVar, my0 my0Var, long j) {
        super(eVar, my0Var, j, false);
        this.F = u02Var;
    }
}
