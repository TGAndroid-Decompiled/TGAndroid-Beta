package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class zoa extends ScrollSlidingTextTabStrip {
    public final era r0;

    public zoa(era eraVar, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.r0 = eraVar;
    }

    @Override
    public final int f(int i) {
        return this.r0.g1(i);
    }
}
