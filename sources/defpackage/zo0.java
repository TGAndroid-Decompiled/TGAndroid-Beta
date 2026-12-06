package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zo0 implements mkc {
    public final dp0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public zo0(dp0 dp0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = dp0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        dp0 dp0Var = this.a;
        dp0Var.dismiss();
        if (this.b != null) {
            e S = LaunchActivity.S();
            if (S != null) {
                gw1 ga = gw1.ga(this.c);
                ga.whenFullyVisible(new ap0(ga, this.d, (byte) 0));
                S.presentFragment(ga);
                return;
            }
            return;
        }
        ul.f3(new c40(dp0Var, this.e, (byte) 13), 220L);
    }
}
