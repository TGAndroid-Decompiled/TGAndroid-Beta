package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class w07 implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        x51 b0;
        e R;
        x51 Y;
        e k0;
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                s35.a().b(0);
                return;
            case 1:
                try {
                    y2b.o(a.b);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 2:
                ord.B(false);
                return;
            case 3:
                e38.e().k(322, new Object[0]);
                return;
            case 4:
                x51.Y().N(qo6.M0(2131745423, null), qo6.M0(2131751028, null)).j();
                return;
            case 5:
                x51.Y().N(qo6.M0(2131745423, null), qo6.M0(2131751028, null)).j();
                return;
            case 6:
                e38.e().k(264, new Object[0]);
                return;
            case 7:
                q51 t = b98.h().t(qo6.M0(2131749422, null), null);
                t.u = true;
                t.j();
                return;
            case 8:
                OpusDred.downloadEnded();
                return;
            case 9:
                jc8.c();
                return;
            case 10:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 11:
                return;
            case 12:
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 13:
                throw null;
            case 14:
                throw null;
            case 15:
                x51.Y().N(qo6.M0(2131745423, null), qo6.M0(2131751028, null)).j();
                return;
            case 16:
                b85.c1(false, null);
                return;
            case 17:
                e T = LaunchActivity.T();
                if (T != null && (b0 = x51.b0(T)) != null) {
                    q51 I = b0.I(2131624110, qo6.M0(2131745784, null), qo6.M0(2131745747, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 18:
                return;
            case 19:
                c9a.l();
                return;
            case 20:
                e38.e().k(177, new Object[0]);
                return;
            case 21:
                return;
            case 22:
                e R2 = LaunchActivity.R();
                if (R2 != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 23:
                pxa.z();
                return;
            case 24:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!a41.b) {
                        if (file2.isDirectory()) {
                            new File(file2, ".nomedia").delete();
                        }
                        if (file3.isDirectory()) {
                            new File(file3, ".nomedia").delete();
                            return;
                        }
                        return;
                    }
                    if (file2.isDirectory()) {
                        an.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        an.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    mk4.g(th, true);
                    return;
                }
            case 25:
                if (!pxa.a && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    pxa.c0 = null;
                    pxa.z();
                    nz5.z().e(new wd((byte) 10));
                    pxa.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(R.getParentActivity());
                    alertDialog$Builder.a.V = qo6.M0(2131745400, null);
                    alertDialog$Builder.a.W = qo6.M0(2131745399, null);
                    alertDialog$Builder.j(qo6.M0(2131751278, null), new oga((byte) 8));
                    df dfVar = alertDialog$Builder.a;
                    dfVar.setCanceledOnTouchOutside(false);
                    dfVar.show();
                    return;
                }
                return;
            case 26:
                c4b.t();
                return;
            case 27:
                for (int i = 0; i < 4; i++) {
                    c4b c4bVar = c4b.a0[i];
                    if (c4bVar != null && c4bVar.getUserConfig().o()) {
                        c4bVar.v("sim event: " + f4b.e(a.b));
                        if (c4bVar.R.f()) {
                            if (c4bVar.W != null) {
                                Utilities.d.a(c4bVar.W);
                            }
                            c4bVar.W = new y3b(c4bVar, (byte) 6);
                            Utilities.d.c(c4bVar.W, 5000L);
                        }
                        if (c4bVar.r()) {
                            c4bVar.E(5000L, "subscription_changed", false);
                        } else if (!c4bVar.s()) {
                            Utilities.d.c(new y3b(c4bVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 28:
                return;
            default:
                e T2 = LaunchActivity.T();
                if ((T2 instanceof soe) && (k0 = ((soe) T2).k0()) != null) {
                    T2 = k0;
                }
                if (T2 != null) {
                    Y = x51.b0(T2);
                } else {
                    Y = x51.Y();
                }
                q51 Q = Y.Q(2131624068, 36, qo6.M0(2131750094, null));
                Q.u = true;
                Q.j();
                return;
        }
    }

    public w07(byte b) {
        this.a = b;
    }

    public w07(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
