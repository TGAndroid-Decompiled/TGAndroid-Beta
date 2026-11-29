package defpackage;

import android.content.Context;
public final class y56 extends an8 {
    public final j66 S;

    public y56(j66 j66Var, Context context, wqb wqbVar) {
        super(wqbVar, context, true);
        this.S = j66Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.a2) {
            return;
        }
        super.invalidate();
    }
}
