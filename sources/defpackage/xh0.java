package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.WallpapersListActivity;
public final class xh0 implements Runnable {
    public final byte a;
    public final e b;

    public xh0(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.closeOpenMenuOverlay(true);
                return;
            case 1:
                float f = ChatActivityEnterView.s9;
                if (eVar != 0) {
                    new lt8(eVar, 11, false).show();
                    return;
                } else if (eVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) eVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 2:
                eVar.presentFragment(new StickersActivity(0, null));
                return;
            case 3:
                eVar.presentFragment(new cof());
                return;
            case 4:
                ?? obj = new Object();
                obj.a = true;
                eVar.showAsSheet(new PremiumPreviewFragment(0, "effect"), obj);
                return;
            case 5:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 6:
                if (eVar instanceof PremiumPreviewFragment) {
                    PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) eVar;
                    premiumPreviewFragment.t0 = true;
                    premiumPreviewFragment.getMediaDataController().V0(false);
                    premiumPreviewFragment.a.E0(0);
                } else {
                    PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, null);
                    premiumPreviewFragment2.t0 = true;
                    if (eVar != 0) {
                        eVar.presentFragment(premiumPreviewFragment2);
                    } else {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.presentFragment(premiumPreviewFragment2);
                        }
                    }
                }
                if (eVar != 0 && (eVar.getParentActivity() instanceof LaunchActivity)) {
                    try {
                        eVar.getFragmentView().performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ((LaunchActivity) eVar.getParentActivity()).z0.c(false);
                    return;
                }
                return;
            case 7:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 8:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 9:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 10:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 11:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(0, new ArrayList(), null, true));
                return;
            case 12:
                eVar.presentFragment(new ProxyListActivity());
                return;
            case 13:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 14:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 15:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 16:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 17:
                eVar.presentFragment(new FiltersSetupActivity());
                return;
            case 18:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 19:
            case 20:
            case 25:
            default:
                emb.t(0, eVar);
                return;
            case 21:
                eVar.presentFragment(new WallpapersListActivity(0));
                return;
            case 22:
                eVar.presentFragment(new WallpapersListActivity(1));
                return;
            case 23:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(2, new ArrayList(), null, true));
                return;
            case 24:
                eVar.presentFragment(new WallpapersListActivity(0));
                return;
            case 26:
            case 27:
                emb.t(3, eVar);
                return;
            case 28:
                eVar.presentFragment(new NotificationsSettingsActivity());
                return;
        }
    }
}
