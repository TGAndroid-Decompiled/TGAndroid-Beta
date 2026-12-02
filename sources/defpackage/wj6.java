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
public final class wj6 implements Runnable {
    public final byte a;

    public wj6(os8 os8Var, Long l) {
        this.a = (byte) 15;
    }

    @Override
    public final void run() {
        p31 b0;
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
                nw4.a().b(0);
                return;
            case 3:
                try {
                    npa.n(a.b);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 4:
                etb.E(false);
                return;
            case 5:
                or7.e().k(316, new Object[0]);
                return;
            case 6:
                p31.Y().N(ue6.M0(2131745576, null), ue6.M0(2131751062, null)).j();
                return;
            case 7:
                p31.Y().N(ue6.M0(2131745576, null), ue6.M0(2131751062, null)).j();
                return;
            case 8:
                or7.e().k(258, new Object[0]);
                return;
            case 9:
                h31 t = dx7.h().t(ue6.M0(2131749514, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                e08.c();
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
                p31.Y().N(ue6.M0(2131745576, null), ue6.M0(2131751062, null)).j();
                return;
            case 18:
                pz4.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = p31.b0(S)) != null) {
                    h31 I = b0.I(2131624092, ue6.M0(2131745936, null), ue6.M0(2131745899, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                dw9.m();
                return;
            case 22:
                or7.e().k(175, new Object[0]);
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
                wja.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!r11.b) {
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
                        gl.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        gl.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 27:
                if (!wja.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    wja.e0 = null;
                    wja.x();
                    hq5.z().e(new jc((byte) 10));
                    wja.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = ue6.M0(2131745553, null);
                    alertDialog$Builder.a.T = ue6.M0(2131745552, null);
                    alertDialog$Builder.j(ue6.M0(2131751312, null), new ew9((byte) 27));
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.setCanceledOnTouchOutside(false);
                    hdVar.show();
                    return;
                }
                return;
            case 28:
                return;
            default:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    dwc dwcVar = new dwc();
                    yyc yycVar = dwcVar.o0;
                    if (yycVar != null) {
                        yycVar.b(false);
                    }
                    if (!dwcVar.l0) {
                        dwcVar.N0 = true;
                    } else {
                        dwcVar.N0 = false;
                        dwcVar.k0 = 1;
                        vr1 vr1Var = dwcVar.x0;
                        if (vr1Var != null) {
                            vr1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(dwcVar);
                    return;
                }
                return;
        }
    }

    public wj6(byte b) {
        this.a = b;
    }

    public wj6(Object obj, byte b) {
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
