package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.utils.twidget.z;
public final class xg1 implements Runnable {
    public final byte a;
    public final Context b;

    public xg1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.a = (byte) 6;
        this.b = context;
    }

    @Override
    public final void run() {
        Handler handler;
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                m11.u(context, nd6.M0(2131752449, null));
                return;
            case 1:
                brb.J(context, false);
                return;
            case 2:
                new qf5(context).show();
                return;
            case 3:
                mc5.k(context);
                return;
            case 4:
                m11.u(context, nd6.M0(2131744591, null));
                return;
            case 5:
                Activity W = hm.W(context);
                if (W == null) {
                    W = LaunchActivity.H1;
                }
                if (W != null && !W.isFinishing()) {
                    W.moveTaskToBack(true);
                    return;
                }
                return;
            case 6:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = ex8.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new xg1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new xg1(context, (byte) 8));
                return;
            case 8:
                dkd.b(context, new lc((byte) 1), dkd.a, false);
                return;
            case 9:
                m11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                m11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                m11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                m11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                m11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                m11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new qf5(context).show();
                return;
            case 16:
                m11.u(context, nd6.M0(2131744591, null));
                return;
            case 17:
                m11.u(context, nd6.M0(2131744591, null));
                return;
            case 18:
                m11.u(context, nd6.M0(2131747429, null));
                return;
            case 19:
                m11.u(context, nd6.M0(2131744644, null));
                return;
            case 20:
                m11.u(context, nd6.M0(2131744591, null));
                return;
            case 21:
                m11.u(context, nd6.M0(2131744669, null));
                return;
            case 22:
                Activity W2 = hm.W(context);
                if (W2 instanceof LaunchActivity) {
                    ((LaunchActivity) W2).t0(new PremiumPreviewFragment(0, j66.m1(10)));
                    return;
                }
                return;
            case 23:
                Activity W3 = hm.W(context);
                if (W3 instanceof LaunchActivity) {
                    ((LaunchActivity) W3).t0(new PremiumPreviewFragment(0, j66.m1(9)));
                    return;
                }
                return;
            case 24:
                new qf5(context).show();
                return;
            case 25:
                m11.w(context, nd6.M0(2131743817, null), false);
                return;
            case 26:
                m11.w(context, nd6.M0(2131743817, null), false);
                return;
            case 27:
                new auc(context.getApplicationContext(), 2131232836, 46, new kd((byte) 10));
                return;
            case 28:
                m11.u(context, nd6.M0(2131742542, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public xg1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
