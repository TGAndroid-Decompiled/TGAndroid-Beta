package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class zoa extends ScrollSlidingTextTabStrip {
    public final uqa u0;

    public zoa(uqa uqaVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.u0 = uqaVar;
    }

    @Override
    public final int f(int i) {
        return this.u0.j1(i);
    }
}
