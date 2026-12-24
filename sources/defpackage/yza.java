package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class yza extends ScrollSlidingTextTabStrip {
    public final a2b u0;

    public yza(a2b a2bVar, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.u0 = a2bVar;
    }

    @Override
    public final int f(int i) {
        return this.u0.i1(i);
    }
}
