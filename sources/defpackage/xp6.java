package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class xp6 extends a2b {
    public final eq6 n2;

    public xp6(eq6 eq6Var, Context context, s1b s1bVar, eq6 eq6Var2, wp6 wp6Var, h8c h8cVar) {
        super(context, 0L, s1bVar, 0, null, null, null, 8, 0, eq6Var2, wp6Var, 0, h8cVar, null);
        this.n2 = eq6Var;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final int O0() {
        return 32;
    }

    @Override
    public final int f1() {
        return 3;
    }

    @Override
    public final TL_stories.MediaArea getStoriesArea() {
        return this.n2.W0;
    }
}
