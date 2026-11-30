package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.CallReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class zi6 implements Runnable {
    public final byte a;

    public zi6(jr8 jr8Var, Long l) {
        this.a = (byte) 15;
    }

    @Override
    public final void run() {
        e31 b0;
        e Q;
        switch (this.a) {
            case 0:
                CallReceiver.a();
                return;
            case 1:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                rv4.a().b(0);
                return;
            case 3:
                try {
                    foa.n(a.b);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 4:
                xrb.E(false);
                return;
            case 5:
                lq7.e().k(316, new Object[0]);
                return;
            case 6:
                e31.Y().N(xd6.M0(2131745581, null), xd6.M0(2131751062, null)).j();
                return;
            case 7:
                e31.Y().N(xd6.M0(2131745581, null), xd6.M0(2131751062, null)).j();
                return;
            case 8:
                lq7.e().k(258, new Object[0]);
                return;
            case 9:
                w21 t = yv7.h().t(xd6.M0(2131749514, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                zy7.c();
                return;
            case 12:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
            case 13:
                return;
            case 14:
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 15:
                throw null;
            case 16:
                throw null;
            case 17:
                e31.Y().N(xd6.M0(2131745581, null), xd6.M0(2131751062, null)).j();
                return;
            case 18:
                ty4.g1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = e31.b0(S)) != null) {
                    w21 I = b0.I(2131624092, xd6.M0(2131745941, null), xd6.M0(2131745904, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                av9.m();
                return;
            case 22:
                lq7.e().k(175, new Object[0]);
                return;
            case 23:
                return;
            case 24:
                e Q2 = LaunchActivity.Q();
                if (Q2 != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 25:
                qia.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!g11.b) {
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
                        hl.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        hl.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ed4.g(th, true);
                    return;
                }
            case 27:
                if (!qia.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    qia.e0 = null;
                    qia.x();
                    lp5.z().e(new kc((byte) 10));
                    qia.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = xd6.M0(2131745558, null);
                    alertDialog$Builder.a.T = xd6.M0(2131745557, null);
                    alertDialog$Builder.j(xd6.M0(2131751312, null), new bv9((byte) 27));
                    id idVar = alertDialog$Builder.a;
                    idVar.setCanceledOnTouchOutside(false);
                    idVar.show();
                    return;
                }
                return;
            case 28:
                return;
            default:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    zuc zucVar = new zuc();
                    sxc sxcVar = zucVar.o0;
                    if (sxcVar != null) {
                        sxcVar.b(false);
                    }
                    if (!zucVar.l0) {
                        zucVar.N0 = true;
                    } else {
                        zucVar.N0 = false;
                        zucVar.k0 = 1;
                        kr1 kr1Var = zucVar.x0;
                        if (kr1Var != null) {
                            kr1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(zucVar);
                    return;
                }
                return;
        }
    }

    public zi6(byte b) {
        this.a = b;
    }

    public zi6(Object obj, byte b) {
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
