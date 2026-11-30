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
public final class zf1 implements Runnable {
    public final byte a;
    public final Context b;

    public zf1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                n01.u(context, xd6.M0(2131752473, null));
                return;
            case 1:
                xrb.J(context, false);
                return;
            case 2:
                new zf5(context).show();
                return;
            case 3:
                tc5.k(context);
                return;
            case 4:
                n01.u(context, xd6.M0(2131744615, null));
                return;
            case 5:
                Activity X = hl.X(context);
                if (X == null) {
                    X = LaunchActivity.H1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    return;
                }
                return;
            case 6:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = dy8.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new zf1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new zf1(context, (byte) 8));
                return;
            case 8:
                qld.b(context, new ic((byte) 1), qld.a, false);
                return;
            case 9:
                n01.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                n01.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                n01.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                n01.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                n01.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                n01.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new zf5(context).show();
                return;
            case 16:
                n01.u(context, xd6.M0(2131744615, null));
                return;
            case 17:
                n01.u(context, xd6.M0(2131744615, null));
                return;
            case 18:
                n01.u(context, xd6.M0(2131747453, null));
                return;
            case 19:
                n01.u(context, xd6.M0(2131744668, null));
                return;
            case 20:
                n01.u(context, xd6.M0(2131744615, null));
                return;
            case 21:
                n01.u(context, xd6.M0(2131744693, null));
                return;
            case 22:
                Activity X2 = hl.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, s66.m1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = hl.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, s66.m1(9)));
                    return;
                }
                return;
            case 24:
                new zf5(context).show();
                return;
            case 25:
                n01.w(context, xd6.M0(2131743841, null), false);
                return;
            case 26:
                n01.w(context, xd6.M0(2131743841, null), false);
                return;
            case 27:
                new bvc(context.getApplicationContext(), 2131232838, 46, new kc((byte) 10));
                return;
            case 28:
                n01.u(context, xd6.M0(2131742493, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public zf1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
