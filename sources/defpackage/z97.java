package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
public final class z97 implements Runnable {
    public final byte a;
    public final Object b;

    public z97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f58 f58Var = (f58) obj;
                f58Var.z0 = true;
                f58Var.s();
                return;
            case 1:
                ((sb7) ((ea7) obj).T).n.f();
                return;
            case 2:
                ((bc7) obj).a();
                return;
            case 3:
                bm.H3(((ld7) obj).l1);
                return;
            case 4:
                ((oo1) obj).run();
                return;
            case 5:
                mfb mfbVar = ((mj7) obj).E;
                if (mfbVar != null) {
                    mfbVar.p(3, true);
                    return;
                }
                return;
            case 6:
                ((ah2) obj).a(null);
                return;
            case 7:
                ((wn7) obj).invalidateSelf();
                return;
            case 8:
                jkb jkbVar = (jkb) obj;
                if (jkbVar.J) {
                    jkbVar.J = false;
                    jkbVar.invalidate();
                    return;
                }
                return;
            case 9:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 10:
                ((dq7) obj).invalidateSelf();
                return;
            case 11:
                tr7 tr7Var = (tr7) obj;
                fd3 fd3Var = (fd3) tr7Var.a.get();
                if (fd3Var != null) {
                    int h = tr7Var.c.h();
                    gd3 gd3Var = fd3Var.a;
                    synchronized (gd3Var) {
                        int i2 = gd3Var.n;
                        if (i2 == 0 || gd3Var.e) {
                            if (i2 != h || gd3Var.o == null) {
                                gd3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (gd3Var.o == null) {
                                        Context context = gd3Var.a;
                                        String str = gmc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = f2e.d(networkCountryIso);
                                                gd3Var.o = d;
                                            }
                                        }
                                        d = f2e.d(Locale.getDefault().getCountry());
                                        gd3Var.o = d;
                                    }
                                    gd3Var.l = gd3Var.c(h);
                                    gd3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (gd3Var.g > 0) {
                                        i = (int) (elapsedRealtime - gd3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    gd3Var.e(gd3Var.i, i, gd3Var.l);
                                    gd3Var.h = elapsedRealtime;
                                    gd3Var.i = 0L;
                                    gd3Var.k = 0L;
                                    gd3Var.j = 0L;
                                    twa twaVar = gd3Var.f;
                                    twaVar.a.clear();
                                    twaVar.c = -1;
                                    twaVar.d = 0;
                                    twaVar.e = 0;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 12:
                bm.H3(((bs7) ((pd3) obj).b).F1);
                return;
            case 13:
                ((ht7) obj).requestLayout();
                return;
            case 14:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 15:
                ((ft7) obj).k.setVisibility(4);
                return;
            case 16:
                ((am3) obj).jumpDrawablesToCurrentState();
                return;
            case 17:
                pt7 pt7Var = (pt7) obj;
                pt7Var.y = null;
                pt7Var.g0(true);
                return;
            case 18:
                ((ut7) obj).a(Boolean.FALSE);
                return;
            case 19:
                ((dd6) obj).setLoading(null);
                return;
            case 20:
                ((pu7) obj).c();
                return;
            case 21:
                ((tv0) obj).a("");
                return;
            case 22:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 23:
                ((NotificationsSettingsActivity) obj).B0();
                return;
            case 24:
                ov7.f(((ay7) obj).a).k(45, new Object[0]);
                return;
            case 25:
                ((ea2) obj).Y();
                return;
            case 26:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 27:
                ((v18) obj).run();
                return;
            case 28:
                EditTextBoldCursor editTextBoldCursor = ((y18) obj).j1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                e28 e28Var = (e28) obj;
                e28Var.a.h3.O(true);
                e28Var.b0(true);
                return;
        }
    }
}
