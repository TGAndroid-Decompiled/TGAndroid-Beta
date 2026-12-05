package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class vy8 implements Runnable {
    public final byte a;
    public final e b;

    public vy8(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 1:
                eVar.presentFragment(new eb9());
                return;
            case 2:
                eVar.presentFragment(new pyc());
                return;
            case 3:
                pyc.N0(eVar.getContext(), eVar.getResourceProvider());
                return;
            case 4:
                rj.q0(7, null, eVar);
                return;
            case 5:
                rj.q0(8, null, eVar);
                return;
            case 6:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 7:
                io9.n(1, eVar);
                return;
            case 8:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                return;
            default:
                if (c41.a(eVar)) {
                    c41.b0(eVar).I(2131623990, ag6.M0(2131742742, null), ag6.M0(2131742741, null)).j();
                    return;
                }
                return;
        }
    }
}
