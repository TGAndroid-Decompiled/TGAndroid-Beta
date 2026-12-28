package defpackage;

import android.content.SharedPreferences;
import android.view.TextureView;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;
public final class ze5 implements yy0, lm8 {
    public final mg5 a;

    public ze5(mg5 mg5Var) {
        this.a = mg5Var;
    }

    @Override
    public final TextureView M() {
        return null;
    }

    @Override
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        mg5 mg5Var = this.a;
        if (mg5Var.y3 == 6) {
            SharedPreferences g1 = gj7.g1();
            if (!g1.getBoolean("reminderhint", false)) {
                g1.edit().putBoolean("reminderhint", true).commit();
                if (mg5Var.f2 == null) {
                    zm5 zm5Var = new zm5(mg5Var.getContext(), 8);
                    mg5Var.f2 = zm5Var;
                    zm5Var.setAlpha(0.0f);
                    mg5Var.f2.setVisibility(4);
                    mg5Var.f2.setShowingDuration(4000L);
                    mg5Var.b.addView(mg5Var.f2, nqh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                    mg5Var.f2.setText(ki6.M0(2131742883, null));
                    mg5Var.f2.b();
                }
                mg5Var.f2.setExtraTranslationY(-nm.m);
                mg5Var.f2.c(mg5Var.u1);
            }
        }
    }

    @Override
    public final void a0(xa7 xa7Var) {
        this.a.b.invalidate();
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void i(xa7 xa7Var) {
        mg5 mg5Var = this.a;
        mg5Var.I1.P0(true);
        mg5Var.U3.f.p0(nm.M(13.0f), nm.M(13.0f), 0, 0);
        mg5Var.b.invalidate();
    }
}
