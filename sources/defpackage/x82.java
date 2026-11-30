package defpackage;

import android.content.Context;
public final class x82 extends x53 {
    public final a92 j2;

    public x82(a92 a92Var, Context context, trb trbVar, int i) {
        super(i, trbVar, context);
        this.j2 = a92Var;
    }

    @Override
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.z0(0, hl.M(30.0f), null);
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
        return this.j2.f0();
    }
}
