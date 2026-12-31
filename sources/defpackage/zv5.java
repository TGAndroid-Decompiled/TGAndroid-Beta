package defpackage;

import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.TimeZone;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.webrtc.VideoFrame;
public final class zv5 implements Runnable {
    public final byte a;
    public final Object b;

    public zv5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                aw5 aw5Var = (aw5) this.b;
                aw5Var.f.e.smoothScrollTo(0, aw5Var.getHeight());
                return;
            case 1:
                ((VideoFrame.I420Buffer) this.b).release();
                return;
            case 2:
                xl4 xl4Var = (xl4) this.b;
                e16 e16Var = (e16) xl4Var.c;
                if (e16Var == e16.b) {
                    xl4Var.a(e16.a, true);
                    return;
                } else if (e16Var == e16.c) {
                    xl4Var.a(e16.d, true);
                    return;
                } else {
                    return;
                }
            case 3:
                y16 y16Var = ((oh8) this.b).F1;
                if (y16Var != null) {
                    y16Var.D0();
                    return;
                }
                return;
            case 4:
                ((t11) this.b).b();
                return;
            case 5:
                ((LaunchActivity) ((lh3) this.b).b).E0.setVisibility(8);
                return;
            case 6:
                r56 r56Var = (r56) this.b;
                LaunchActivity launchActivity = r56Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    r56Var.requestLayout();
                    return;
                }
                return;
            case 7:
                z76 z76Var = (z76) ((xc) this.b).d;
                z76Var.q1.presentFragment(t4b.l0(true, z76Var.a1()));
                return;
            case 8:
                o96 o96Var = (o96) this.b;
                h59 h59Var = o96Var.d;
                if (h59Var != null) {
                    o96Var.p0(h59Var.getCurrentLink());
                    return;
                }
                return;
            case 9:
                hc6 hc6Var = (hc6) this.b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = hc6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    gc6 gc6Var = (gc6) obj;
                    if (gc6Var.b && uptimeMillis - gc6Var.c > 5000) {
                        arrayList.remove(gc6Var);
                        hc6Var.removeView(gc6Var);
                    }
                }
                zv5 zv5Var = hc6Var.h;
                hc6Var.removeCallbacks(zv5Var);
                if (!arrayList.isEmpty()) {
                    hc6Var.postDelayed(zv5Var, 500L);
                    return;
                }
                return;
            case 10:
                ad6 ad6Var = (ad6) this.b;
                ArrayList arrayList3 = ad6Var.s;
                zv5 zv5Var2 = ad6Var.I;
                if (zv5Var2 != null) {
                    pm.r(zv5Var2);
                    ad6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(ad6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    zc6 zc6Var = (zc6) arrayList3.get(size2);
                    ArrayList arrayList4 = zc6Var.f;
                    int size3 = arrayList4.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size3) {
                            Object obj2 = arrayList4.get(i2);
                            i2++;
                            yc6 yc6Var = (yc6) obj2;
                            long j = yc6Var.g;
                            if (j <= 0 || currentTime - yc6Var.d > pj5.b(zc6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new ic6(ad6Var, (byte) 2));
                ad6Var.n.O(true);
                ad6Var.t(true);
                ad6Var.l();
                return;
            case 11:
                vj8 vj8Var = ((ld6) this.b).e.a;
                if (vj8Var != null) {
                    vj8Var.e();
                    return;
                }
                return;
            case 12:
                ((SurfaceTexture) this.b).release();
                return;
            case 13:
                re6 re6Var = (re6) this.b;
                int i3 = LocalTranslate.a;
                re6Var.f = true;
                LinkedList linkedList = LocalTranslate.b;
                synchronized (linkedList) {
                    linkedList.remove(re6Var);
                }
                return;
            case 14:
                HashMap hashMap = (HashMap) this.b;
                try {
                    ArrayList arrayList5 = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String str = (String) entry.getKey();
                        if (cf6.i(str) && !cf6.j.containsKey(str)) {
                            if (!((String) entry.getValue()).equals(gg7.g1().getString("ltr_stamp_" + str, null))) {
                                arrayList5.add(str);
                            }
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        qe4.b("LocalTranslate: new packs on the server, dropping " + arrayList5);
                        LocalTranslate.j();
                        SharedPreferences.Editor edit = gg7.g1().edit();
                        int size4 = arrayList5.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj3 = arrayList5.get(i4);
                            i4++;
                            String str2 = (String) obj3;
                            cf6.h(str2).delete();
                            edit.remove("ltr_stamp_" + str2);
                        }
                        edit.apply();
                        cf6.n();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 15:
                if (!((rf6) ((il) this.b).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    rf6.D0().Y0();
                    return;
                }
                return;
            case 16:
                try {
                    rb9 currentListView = ((tg6) this.b).c0.U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 17:
                EditTextBoldCursor[] editTextBoldCursorArr = ((jj6) this.b).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pm.J3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 18:
                nj6 nj6Var = (nj6) this.b;
                d79 d79Var = nj6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = nj6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    nj6Var.H.d2(editTextBoldCursor2);
                    d79Var.getAnimatedDrawable().J(0, false, false);
                    d79Var.d();
                    return;
                }
                return;
            case 19:
                ((d79) this.b).d();
                return;
            case 20:
                double currentTimeMillis = System.currentTimeMillis();
                vj6 vj6Var = (vj6) ((bz3) this.b).b;
                double d = vj6Var.U;
                wk6 wk6Var = vj6Var.w;
                vj6Var.U = currentTimeMillis;
                int i5 = (int) (vj6Var.T - (currentTimeMillis - d));
                vj6Var.T = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    wk6Var.setTextSize(1, 13.0f);
                    int i9 = vj6Var.I;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            wk6Var.setText(rf6.a0(null, null, 2131744788, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    wk6Var.setText(rf6.a0(null, null, 2131752572, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                vj6Var.q();
                int i10 = vj6Var.I;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    wk6Var.setTextSize(1, 15.0f);
                    int i11 = vj6Var.I;
                    if (i11 == 4) {
                        wk6Var.setText(rf6.M0(2131745706, null));
                    } else if (i11 == 15) {
                        wk6Var.setText(rf6.M0(2131751370, null));
                    } else if (i11 != 11 && i11 != 3) {
                        wk6Var.setText(pm.J2(rf6.M0(2131745707, null), true, 0.0f, 0.0f));
                    } else {
                        wk6Var.setText(rf6.M0(2131745705, null));
                    }
                    int i12 = ave.J9;
                    bwe.X(wk6Var, i12, null);
                    wk6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 21:
                double currentTimeMillis2 = System.currentTimeMillis();
                yk6 yk6Var = ((xk6) this.b).b;
                double d2 = currentTimeMillis2 - yk6Var.h0;
                yk6Var.h0 = currentTimeMillis2;
                int i13 = (int) (yk6Var.f0 - d2);
                yk6Var.f0 = i13;
                if (i13 <= 1000) {
                    yk6.n(yk6Var);
                    yk6Var.w.setVisibility(8);
                    wk6 wk6Var2 = yk6Var.y;
                    if (wk6Var2 != null) {
                        wk6Var2.setVisibility(0);
                    }
                    yk6Var.s();
                    return;
                }
                return;
            case 22:
                double currentTimeMillis3 = System.currentTimeMillis();
                yk6 yk6Var2 = ((xk6) this.b).b;
                double d3 = yk6Var2.g0;
                wk6 wk6Var3 = yk6Var2.w;
                yk6Var2.g0 = currentTimeMillis3;
                int i14 = (int) (yk6Var2.e0 - (currentTimeMillis3 - d3));
                yk6Var2.e0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = yk6Var2.m0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (yk6Var2.l0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            wk6Var3.setText(rf6.a0("ResendSmsAvailableIn", null, 2131745647, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            wk6Var3.setText(rf6.a0("SmsAvailableIn", null, 2131744789, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    wk6Var3.setText(rf6.a0("CallAvailableIn", null, 2131752573, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                yk6Var2.t();
                int i19 = yk6Var2.m0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        wk6Var3.setText(rf6.M0(2131745706, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        wk6Var3.setText(rf6.M0(2131745704, "RequestSmsButton"));
                    } else {
                        wk6Var3.setText(rf6.M0(2131745705, null));
                    }
                    int i20 = ave.J9;
                    bwe.X(wk6Var3, i20, null);
                    wk6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 23:
                ((tb5) this.b).run();
                return;
            case 24:
                ((jn6) this.b).q();
                return;
            case 25:
                lo6 lo6Var = (lo6) this.b;
                lo6Var.k = false;
                lo6Var.e();
                return;
            case 26:
                np6 np6Var = (np6) this.b;
                if (np6Var.d) {
                    np6Var.e = true;
                    np6Var.r = false;
                    np6Var.f = 0.0f;
                    np6Var.h = SystemClock.uptimeMillis();
                    np6Var.invalidate();
                    return;
                }
                return;
            case 27:
                ((bs6) this.b).e();
                return;
            case 28:
                gk4 gk4Var = (gk4) this.b;
                if (!gk4Var.b) {
                    gk4Var.b = true;
                    gk4Var.c = null;
                    gk4Var.e = null;
                    t85 t85Var = (t85) gk4Var.d;
                    gk4Var.d = null;
                    if (t85Var != null) {
                        t85Var.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                is6 is6Var = (is6) this.b;
                try {
                    js6 js6Var = new js6();
                    js6Var.b = is6Var;
                    Thread thread = new Thread(js6Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
