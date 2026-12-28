package defpackage;

import android.os.Build;
public final class y9a implements z55, y55 {
    public final z9a a;

    public y9a(z9a z9aVar) {
        this.a = z9aVar;
    }

    @Override
    public final int k() {
        return aje.u0(aje.X5, this.a.K0);
    }

    @Override
    public final void q(int i) {
        z9a z9aVar = this.a;
        iu3 iu3Var = z9aVar.f2;
        if (Build.VERSION.SDK_INT >= 31 && iu3Var != null) {
            if (esg.a(i, 4)) {
                iu3Var.h(z9aVar.Y0.e());
            }
            iu3Var.e(z9aVar.h2, z9aVar.b.getWidth(), z9aVar.b.getHeight());
        }
    }
}
