package defpackage;

import android.os.Build;
public final class vy extends x9d {
    public final cz g;

    public vy(cz czVar, zy zyVar) {
        super(zyVar);
        this.g = czVar;
    }

    @Override
    public final void b(kad kadVar) {
        if ((kadVar.a.c() & 8) != 0) {
            cz czVar = this.g;
            czVar.U = false;
            czVar.b.removeCallbacks(czVar.V);
        }
        super.b(kadVar);
    }

    @Override
    public final void c(kad kadVar) {
        cz czVar = this.g;
        ty tyVar = czVar.V;
        zy zyVar = czVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (kadVar.a.c() & 8) != 0) {
            czVar.U = true;
            zyVar.removeCallbacks(tyVar);
            zyVar.postDelayed(tyVar, 150L);
        }
    }

    @Override
    public final cxa e(kad kadVar, cxa cxaVar) {
        if ((kadVar.a.c() & 8) != 0) {
            cz czVar = this.g;
            czVar.U = false;
            czVar.b.removeCallbacks(czVar.V);
        }
        super.e(kadVar, cxaVar);
        return cxaVar;
    }
}
