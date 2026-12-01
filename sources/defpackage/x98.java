package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class x98 extends sdb {
    public final khb I;
    public final ua8 J;

    public x98(ua8 ua8Var, Context context, z98 z98Var, d73 d73Var, khb khbVar) {
        super(context, z98Var, d73Var);
        this.J = ua8Var;
        this.I = khbVar;
    }

    @Override
    public final void b(boolean z) {
        pa8 pa8Var = this.J.G1;
        if (pa8Var != null) {
            khb khbVar = ((bhb) pa8Var).d;
            khbVar.i1 = z;
            khbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
