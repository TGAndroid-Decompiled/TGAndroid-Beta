package defpackage;

import android.os.Build;
public final class yya implements y55, z55 {
    public final gza a;

    @Override
    public final int k() {
        return this.a.U0();
    }

    @Override
    public final void q(int i) {
        gza gzaVar = this.a;
        iu3 iu3Var = gzaVar.l2;
        if (Build.VERSION.SDK_INT >= 31 && iu3Var != null) {
            if (esg.a(i, 4)) {
                iu3Var.h(gzaVar.Y0.e());
            }
            iu3Var.e(gzaVar.q2, gzaVar.b.getWidth(), gzaVar.b.getHeight());
        }
    }
}
