package defpackage;

import android.content.Context;
public final class y76 extends up8 {
    public final k86 S;

    public y76(k86 k86Var, Context context, stb stbVar) {
        super(stbVar, context, true);
        this.S = k86Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
