package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class zna extends ScrollSlidingTextTabStrip {
    public final bqa q0;

    public zna(bqa bqaVar, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.q0 = bqaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.g1(i);
    }
}
