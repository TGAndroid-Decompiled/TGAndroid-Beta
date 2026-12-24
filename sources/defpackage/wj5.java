package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class wj5 implements d01 {
    public final yl5 a;

    public wj5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        yl5 yl5Var = this.a;
        if (yl5Var.y3 == 6) {
            SharedPreferences f1 = pq7.f1();
            if (!f1.getBoolean("reminderhint", false)) {
                f1.edit().putBoolean("reminderhint", true).commit();
                if (yl5Var.f2 == null) {
                    xs5 xs5Var = new xs5(yl5Var.getContext(), 8);
                    yl5Var.f2 = xs5Var;
                    xs5Var.setAlpha(0.0f);
                    yl5Var.f2.setVisibility(4);
                    yl5Var.f2.setShowingDuration(4000L);
                    yl5Var.b.addView(yl5Var.f2, mgf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    yl5Var.f2.setText(xo6.M0(2131742880, null));
                    yl5Var.f2.b();
                }
                yl5Var.f2.setExtraTranslationY(-cn.m);
                yl5Var.f2.c(yl5Var.u1);
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }
}
