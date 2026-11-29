package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class wja extends ScrollSlidingTextTabStrip {
    public final zla q0;

    public wja(zla zlaVar, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.q0 = zlaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
