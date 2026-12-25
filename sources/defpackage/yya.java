package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class yya extends ScrollSlidingTextTabStrip {
    public final a1b u0;

    public yya(a1b a1bVar, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.u0 = a1bVar;
    }

    @Override
    public final int f(int i) {
        return this.u0.i1(i);
    }
}
