package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class zg6 extends bqa {
    public final gh6 z2;

    public zg6(gh6 gh6Var, Context context, tpa tpaVar, gh6 gh6Var2, yg6 yg6Var, hvb hvbVar) {
        super(context, 0L, tpaVar, 0, null, null, null, 8, 0, gh6Var2, yg6Var, 0, hvbVar, null);
        this.z2 = gh6Var;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final int M0() {
        return 32;
    }

    @Override
    public final int d1() {
        return 3;
    }

    @Override
    public final TL_stories.MediaArea getStoriesArea() {
        return this.z2.T0;
    }
}
