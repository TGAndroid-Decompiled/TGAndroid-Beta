package defpackage;

import android.os.Build;
public final class zy extends iad {
    public final gz g;

    public zy(gz gzVar, dz dzVar) {
        super(dzVar);
        this.g = gzVar;
    }

    @Override
    public final void b(vad vadVar) {
        if ((vadVar.a.c() & 8) != 0) {
            gz gzVar = this.g;
            gzVar.U = false;
            gzVar.b.removeCallbacks(gzVar.V);
        }
        super.b(vadVar);
    }

    @Override
    public final void c(vad vadVar) {
        gz gzVar = this.g;
        xy xyVar = gzVar.V;
        dz dzVar = gzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (vadVar.a.c() & 8) != 0) {
            gzVar.U = true;
            dzVar.removeCallbacks(xyVar);
            dzVar.postDelayed(xyVar, 150L);
        }
    }

    @Override
    public final sxa e(vad vadVar, sxa sxaVar) {
        if ((vadVar.a.c() & 8) != 0) {
            gz gzVar = this.g;
            gzVar.U = false;
            gzVar.b.removeCallbacks(gzVar.V);
        }
        super.e(vadVar, sxaVar);
        return sxaVar;
    }
}
