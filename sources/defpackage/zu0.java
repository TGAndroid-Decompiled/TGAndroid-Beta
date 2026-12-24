package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class zu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public zu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((us7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                yx1 yx1Var = (yx1) obj;
                yx1Var.B9 = true;
                yx1Var.z9 = 0;
                yx1Var.zc = 0;
                yx1Var.f5 = 0;
                yx1Var.V7();
                yx1Var.Ac(false);
                return;
            case 3:
                ((a52) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((va2) obj).d.D0();
                return;
            case 6:
                jd2 jd2Var = (jd2) obj;
                jd2Var.R0 = false;
                jd2Var.b = null;
                jd2Var.S0 = false;
                return;
            case 7:
                ((te2) obj).n = null;
                return;
            case 8:
                yt2 yt2Var = (yt2) obj;
                ConnectionsManager.getInstance(yt2Var.d).cancelRequest(yt2Var.r, true);
                yt2Var.q = null;
                yt2Var.r = 0;
                return;
            case 9:
                ((d93) obj).M = false;
                return;
            case 10:
                ((uf5) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((kj6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                return;
            case 14:
                w17 w17Var = (w17) obj;
                w17Var.f = true;
                w17Var.x.set(true);
                return;
            default:
                ((a9d) obj).run();
                return;
        }
    }
}
