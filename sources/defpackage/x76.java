package defpackage;

import android.content.Context;
public final class x76 extends up8 {
    public final j86 S;

    public x76(j86 j86Var, Context context, stb stbVar) {
        super(stbVar, context, true);
        this.S = j86Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
