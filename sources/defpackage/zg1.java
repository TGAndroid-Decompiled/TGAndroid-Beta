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
public final class zg1 implements Runnable {
    public final byte a;
    public final Context b;

    public zg1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                l11.u(context, qf6.M0(2131752473, null));
                return;
            case 1:
                wtb.J(context, false);
                return;
            case 2:
                new sh5(context).show();
                return;
            case 3:
                ne5.k(context);
                return;
            case 4:
                l11.u(context, qf6.M0(2131744606, null));
                return;
            case 5:
                Activity X = pl.X(context);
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
                    handler = zz8.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new zg1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new zg1(context, (byte) 8));
                return;
            case 8:
                tnd.b(context, new qc((byte) 1), tnd.a, false);
                return;
            case 9:
                l11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                l11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                l11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                l11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                l11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                l11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new sh5(context).show();
                return;
            case 16:
                l11.u(context, qf6.M0(2131744606, null));
                return;
            case 17:
                l11.u(context, qf6.M0(2131744606, null));
                return;
            case 18:
                l11.u(context, qf6.M0(2131747448, null));
                return;
            case 19:
                l11.u(context, qf6.M0(2131744659, null));
                return;
            case 20:
                l11.u(context, qf6.M0(2131744606, null));
                return;
            case 21:
                l11.u(context, qf6.M0(2131744684, null));
                return;
            case 22:
                Activity X2 = pl.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, k86.g1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = pl.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, k86.g1(9)));
                    return;
                }
                return;
            case 24:
                new sh5(context).show();
                return;
            case 25:
                l11.w(context, qf6.M0(2131743832, null), false);
                return;
            case 26:
                l11.w(context, qf6.M0(2131743832, null), false);
                return;
            case 27:
                new bxc(context.getApplicationContext(), 2131232839, 46, new sc((byte) 10));
                return;
            case 28:
                l11.u(context, qf6.M0(2131742484, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public zg1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
