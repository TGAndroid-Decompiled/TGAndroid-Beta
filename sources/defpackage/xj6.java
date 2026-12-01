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
public final class xj6 implements Runnable {
    public final byte a;

    public xj6(ns8 ns8Var, Long l) {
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
                ow4.a().b(0);
                return;
            case 3:
                try {
                    mpa.n(a.b);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 4:
                ctb.E(false);
                return;
            case 5:
                nr7.e().k(316, new Object[0]);
                return;
            case 6:
                p31.Y().N(ve6.M0(2131745581, null), ve6.M0(2131751062, null)).j();
                return;
            case 7:
                p31.Y().N(ve6.M0(2131745581, null), ve6.M0(2131751062, null)).j();
                return;
            case 8:
                nr7.e().k(258, new Object[0]);
                return;
            case 9:
                h31 t = cx7.h().t(ve6.M0(2131749514, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                d08.c();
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
                p31.Y().N(ve6.M0(2131745581, null), ve6.M0(2131751062, null)).j();
                return;
            case 18:
                qz4.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = p31.b0(S)) != null) {
                    h31 I = b0.I(2131624092, ve6.M0(2131745941, null), ve6.M0(2131745904, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                cw9.m();
                return;
            case 22:
                nr7.e().k(175, new Object[0]);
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
                vja.x();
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
                    ae4.g(th, true);
                    return;
                }
            case 27:
                if (!vja.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    vja.e0 = null;
                    vja.x();
                    iq5.z().e(new jc((byte) 10));
                    vja.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = ve6.M0(2131745558, null);
                    alertDialog$Builder.a.T = ve6.M0(2131745557, null);
                    alertDialog$Builder.j(ve6.M0(2131751312, null), new dw9((byte) 27));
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
                    cwc cwcVar = new cwc();
                    wyc wycVar = cwcVar.o0;
                    if (wycVar != null) {
                        wycVar.b(false);
                    }
                    if (!cwcVar.l0) {
                        cwcVar.N0 = true;
                    } else {
                        cwcVar.N0 = false;
                        cwcVar.k0 = 1;
                        vr1 vr1Var = cwcVar.x0;
                        if (vr1Var != null) {
                            vr1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(cwcVar);
                    return;
                }
                return;
        }
    }

    public xj6(byte b) {
        this.a = b;
    }

    public xj6(Object obj, byte b) {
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
