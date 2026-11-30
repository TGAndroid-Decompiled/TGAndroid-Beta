package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class we6 extends yma {
    public final df6 x2;

    public we6(df6 df6Var, Context context, qma qmaVar, df6 df6Var2, ve6 ve6Var, trb trbVar) {
        super(context, 0L, qmaVar, 0, null, null, null, 8, 0, df6Var2, ve6Var, 0, trbVar, null);
        this.x2 = df6Var;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final int I0() {
        return 32;
    }

    @Override
    public final int Z0() {
        return 3;
    }

    @Override
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
