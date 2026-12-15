package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class wd5 implements qy0 {
    public final xf5 a;

    public wd5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        xf5 xf5Var = this.a;
        if (xf5Var.v3 == 6) {
            SharedPreferences e1 = oj7.e1();
            if (!e1.getBoolean("reminderhint", false)) {
                e1.edit().putBoolean("reminderhint", true).commit();
                if (xf5Var.c2 == null) {
                    ym5 ym5Var = new ym5(xf5Var.getContext(), 8);
                    xf5Var.c2 = ym5Var;
                    ym5Var.setAlpha(0.0f);
                    xf5Var.c2.setVisibility(4);
                    xf5Var.c2.setShowingDuration(4000L);
                    xf5Var.b.addView(xf5Var.c2, l3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    xf5Var.c2.setText(ki6.M0(2131742992, null));
                    xf5Var.c2.b();
                }
                xf5Var.c2.setExtraTranslationY(-bm.m);
                xf5Var.c2.c(xf5Var.r1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
