package defpackage;

import android.content.Context;
import android.view.View;
public final class yia extends b29 {
    public final zia Q;

    public yia(zia ziaVar, Context context) {
        super(2, null, context);
        this.Q = ziaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        zia ziaVar = this.Q;
        if (ziaVar.getParent() instanceof View) {
            ((View) ziaVar.getParent()).invalidate();
        }
    }
}
