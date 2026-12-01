package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class yla extends ScrollSlidingTextTabStrip {
    public final coa q0;

    public yla(coa coaVar, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.q0 = coaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
