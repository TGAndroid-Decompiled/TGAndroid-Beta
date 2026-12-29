package defpackage;

import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.TimeZone;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.webrtc.VideoFrame;
public final class yy5 implements Runnable {
    public final byte a;
    public final Object b;

    public yy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        az5 az5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        switch (this.a) {
            case 0:
                long currentTimeMillis = System.currentTimeMillis();
                bz5 bz5Var = (bz5) ((zy5) this.b).b;
                Intro.setPage(bz5Var.L);
                Intro.setDate(((float) (currentTimeMillis - bz5Var.N)) / 1000.0f);
                Intro.onDrawFrame(0);
                az5 az5Var2 = bz5Var.M;
                if (az5Var2 != null && az5Var2.isAlive() && (eGLDisplay = (az5Var = bz5Var.M).c) != null && (eGLSurface = az5Var.f) != null) {
                    try {
                        az5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 1:
                bz5 bz5Var2 = (bz5) ((fw0) this.b).c;
                bz5Var2.presentFragment(new kp6(), true);
                bz5Var2.Q = true;
                return;
            case 2:
                ((az5) this.b).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 3:
                lz5 lz5Var = (lz5) this.b;
                lz5Var.f.e.smoothScrollTo(0, lz5Var.getHeight());
                return;
            case 4:
                ((VideoFrame.I420Buffer) this.b).release();
                return;
            case 5:
                ko4 ko4Var = (ko4) this.b;
                p46 p46Var = (p46) ko4Var.c;
                if (p46Var == p46.b) {
                    ko4Var.a(p46.a, true);
                    return;
                } else if (p46Var == p46.c) {
                    ko4Var.a(p46.d, true);
                    return;
                } else {
                    return;
                }
            case 6:
                j56 j56Var = ((jm8) this.b).F1;
                if (j56Var != null) {
                    j56Var.E0();
                    return;
                }
                return;
            case 7:
                ((e21) this.b).b();
                return;
            case 8:
                ((LaunchActivity) ((be3) this.b).b).E0.setVisibility(8);
                return;
            case 9:
                c96 c96Var = (c96) this.b;
                LaunchActivity launchActivity = c96Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    c96Var.requestLayout();
                    return;
                }
                return;
            case 10:
                kb6 kb6Var = (kb6) ((vc) this.b).d;
                kb6Var.q1.presentFragment(sbb.m0(kb6Var.a1(), true));
                return;
            case 11:
                cd6 cd6Var = (cd6) this.b;
                pa9 pa9Var = cd6Var.d;
                if (pa9Var != null) {
                    cd6Var.q0(pa9Var.getCurrentLink());
                    return;
                }
                return;
            case 12:
                vf6 vf6Var = (vf6) this.b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = vf6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    uf6 uf6Var = (uf6) obj;
                    if (uf6Var.b && uptimeMillis - uf6Var.c > 5000) {
                        arrayList.remove(uf6Var);
                        vf6Var.removeView(uf6Var);
                    }
                }
                yy5 yy5Var = vf6Var.h;
                vf6Var.removeCallbacks(yy5Var);
                if (!arrayList.isEmpty()) {
                    vf6Var.postDelayed(yy5Var, 500L);
                    return;
                }
                return;
            case 13:
                og6 og6Var = (og6) this.b;
                ArrayList arrayList3 = og6Var.s;
                yy5 yy5Var2 = og6Var.I;
                if (yy5Var2 != null) {
                    nm.r(yy5Var2);
                    og6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(og6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    ng6 ng6Var = (ng6) arrayList3.get(size2);
                    ArrayList arrayList4 = ng6Var.f;
                    int size3 = arrayList4.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size3) {
                            Object obj2 = arrayList4.get(i2);
                            i2++;
                            mg6 mg6Var = (mg6) obj2;
                            long j = mg6Var.g;
                            if (j <= 0 || currentTime - mg6Var.d > tm5.b(ng6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new wf6(og6Var, (byte) 2));
                og6Var.n.O(true);
                og6Var.t(true);
                og6Var.l();
                return;
            case 14:
                po8 po8Var = ((zg6) this.b).e.a;
                if (po8Var != null) {
                    po8Var.e();
                    return;
                }
                return;
            case 15:
                ((SurfaceTexture) this.b).release();
                return;
            case 16:
                fi6 fi6Var = (fi6) this.b;
                int i3 = LocalTranslate.a;
                fi6Var.f = true;
                LinkedList linkedList = LocalTranslate.b;
                synchronized (linkedList) {
                    linkedList.remove(fi6Var);
                }
                return;
            case 17:
                HashMap hashMap = (HashMap) this.b;
                try {
                    ArrayList arrayList5 = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String str = (String) entry.getKey();
                        if (qi6.i(str) && !qi6.j.containsKey(str)) {
                            if (!((String) entry.getValue()).equals(mk7.g1().getString("ltr_stamp_" + str, null))) {
                                arrayList5.add(str);
                            }
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        ug4.b("LocalTranslate: new packs on the server, dropping " + arrayList5);
                        LocalTranslate.j();
                        SharedPreferences.Editor edit = mk7.g1().edit();
                        int size4 = arrayList5.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj3 = arrayList5.get(i4);
                            i4++;
                            String str2 = (String) obj3;
                            qi6.h(str2).delete();
                            edit.remove("ltr_stamp_" + str2);
                        }
                        edit.apply();
                        qi6.n();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 18:
                if (!((fj6) ((gl) this.b).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    fj6.D0().Y0();
                    return;
                }
                return;
            case 19:
                try {
                    ch9 currentListView = ((jk6) this.b).c0.U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 20:
                EditTextBoldCursor[] editTextBoldCursorArr = ((an6) this.b).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    nm.J3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 21:
                en6 en6Var = (en6) this.b;
                lc9 lc9Var = en6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = en6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    en6Var.H.d2(editTextBoldCursor2);
                    lc9Var.getAnimatedDrawable().J(0, false, false);
                    lc9Var.d();
                    return;
                }
                return;
            case 22:
                ((lc9) this.b).d();
                return;
            case 23:
                double currentTimeMillis2 = System.currentTimeMillis();
                mn6 mn6Var = (mn6) ((s04) this.b).b;
                double d = mn6Var.U;
                no6 no6Var = mn6Var.w;
                mn6Var.U = currentTimeMillis2;
                int i5 = (int) (mn6Var.T - (currentTimeMillis2 - d));
                mn6Var.T = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    no6Var.setTextSize(1, 13.0f);
                    int i9 = mn6Var.I;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            no6Var.setText(fj6.a0(null, null, 2131744790, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    no6Var.setText(fj6.a0(null, null, 2131752572, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                mn6Var.r();
                int i10 = mn6Var.I;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    no6Var.setTextSize(1, 15.0f);
                    int i11 = mn6Var.I;
                    if (i11 == 4) {
                        no6Var.setText(fj6.M0(2131745706, null));
                    } else if (i11 == 15) {
                        no6Var.setText(fj6.M0(2131751370, null));
                    } else if (i11 != 11 && i11 != 3) {
                        no6Var.setText(nm.J2(fj6.M0(2131745707, null), true, 0.0f, 0.0f));
                    } else {
                        no6Var.setText(fj6.M0(2131745705, null));
                    }
                    int i12 = yle.J9;
                    ane.X(no6Var, i12, null);
                    no6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 24:
                double currentTimeMillis3 = System.currentTimeMillis();
                po6 po6Var = ((oo6) this.b).b;
                double d2 = currentTimeMillis3 - po6Var.h0;
                po6Var.h0 = currentTimeMillis3;
                int i13 = (int) (po6Var.f0 - d2);
                po6Var.f0 = i13;
                if (i13 <= 1000) {
                    po6.n(po6Var);
                    po6Var.w.setVisibility(8);
                    no6 no6Var2 = po6Var.y;
                    if (no6Var2 != null) {
                        no6Var2.setVisibility(0);
                    }
                    po6Var.t();
                    return;
                }
                return;
            case 25:
                double currentTimeMillis4 = System.currentTimeMillis();
                po6 po6Var2 = ((oo6) this.b).b;
                double d3 = po6Var2.g0;
                no6 no6Var3 = po6Var2.w;
                po6Var2.g0 = currentTimeMillis4;
                int i14 = (int) (po6Var2.e0 - (currentTimeMillis4 - d3));
                po6Var2.e0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = po6Var2.m0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (po6Var2.l0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            no6Var3.setText(fj6.a0("ResendSmsAvailableIn", null, 2131745647, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            no6Var3.setText(fj6.a0("SmsAvailableIn", null, 2131744791, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    no6Var3.setText(fj6.a0("CallAvailableIn", null, 2131752573, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                po6Var2.u();
                int i19 = po6Var2.m0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        no6Var3.setText(fj6.M0(2131745706, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        no6Var3.setText(fj6.M0(2131745704, "RequestSmsButton"));
                    } else {
                        no6Var3.setText(fj6.M0(2131745705, null));
                    }
                    int i20 = yle.J9;
                    ane.X(no6Var3, i20, null);
                    no6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 26:
                ((me5) this.b).run();
                return;
            case 27:
                ((ar6) this.b).q();
                return;
            case 28:
                es6 es6Var = (es6) this.b;
                es6Var.k = false;
                es6Var.e();
                return;
            default:
                it6 it6Var = (it6) this.b;
                if (it6Var.d) {
                    it6Var.e = true;
                    it6Var.r = false;
                    it6Var.f = 0.0f;
                    it6Var.h = SystemClock.uptimeMillis();
                    it6Var.invalidate();
                    return;
                }
                return;
        }
    }
}
