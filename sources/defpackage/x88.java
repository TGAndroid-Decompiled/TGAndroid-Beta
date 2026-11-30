package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class x88 extends scb {
    public final jgb I;
    public final t98 J;

    public x88(t98 t98Var, Context context, z88 z88Var, j63 j63Var, jgb jgbVar) {
        super(context, z88Var, j63Var);
        this.J = t98Var;
        this.I = jgbVar;
    }

    @Override
    public final void b(boolean z) {
        p98 p98Var = this.J.G1;
        if (p98Var != null) {
            jgb jgbVar = ((agb) p98Var).d;
            jgbVar.i1 = z;
            jgbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
