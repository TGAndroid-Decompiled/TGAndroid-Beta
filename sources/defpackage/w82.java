package defpackage;

import android.content.Context;
public final class w82 extends v53 {
    public final z82 j2;

    public w82(z82 z82Var, Context context, kqb kqbVar, int i) {
        super(i, kqbVar, context);
        this.j2 = z82Var;
    }

    @Override
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.z0(0, gl.M(30.0f), null);
        }
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        if (i != 2131296496 && i != 16908320) {
            if (i != 16908322 && i != 16908321) {
                return super.onTextContextMenuItem(i);
            }
            return false;
        }
        return this.j2.e0();
    }
}
