package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class yf8 extends yib {
    public final lmb L;
    public final tg8 M;

    public yf8(tg8 tg8Var, Context context, ag8 ag8Var, y73 y73Var, lmb lmbVar) {
        super(context, ag8Var, y73Var);
        this.M = tg8Var;
        this.L = lmbVar;
    }

    @Override
    public final void b(boolean z) {
        pg8 pg8Var = this.M.u1;
        if (pg8Var != null) {
            lmb lmbVar = ((cmb) pg8Var).d;
            lmbVar.l1 = z;
            lmbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
