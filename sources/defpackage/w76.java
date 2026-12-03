package defpackage;

import android.content.Context;
public final class w76 extends tp8 {
    public final i86 S;

    public w76(i86 i86Var, Context context, rtb rtbVar) {
        super(rtbVar, context, true);
        this.S = i86Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
