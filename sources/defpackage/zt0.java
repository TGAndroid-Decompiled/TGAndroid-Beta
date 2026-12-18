package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class zt0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public zt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ir7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                zw1 zw1Var = (zw1) obj;
                zw1Var.z9 = true;
                zw1Var.x9 = 0;
                zw1Var.vc = 0;
                zw1Var.e5 = 0;
                zw1Var.T7();
                zw1Var.vc(false);
                return;
            case 3:
                ((d42) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((y92) obj).d.D0();
                return;
            case 6:
                ic2 ic2Var = (ic2) obj;
                ic2Var.Q0 = false;
                ic2Var.b = null;
                ic2Var.R0 = false;
                return;
            case 7:
                ((sd2) obj).n = null;
                return;
            case 8:
                vs2 vs2Var = (vs2) obj;
                ConnectionsManager.getInstance(vs2Var.d).cancelRequest(vs2Var.r, true);
                vs2Var.q = null;
                vs2Var.r = 0;
                return;
            case 9:
                ((z73) obj).M = false;
                return;
            case 10:
                ((le5) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((bi6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                return;
            case 14:
                l07 l07Var = (l07) obj;
                l07Var.f = true;
                l07Var.x.set(true);
                return;
            default:
                ((mad) obj).run();
                return;
        }
    }
}
