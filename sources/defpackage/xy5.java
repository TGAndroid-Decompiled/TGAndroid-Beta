package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;
public final class xy5 implements Runnable {
    public final byte a;
    public final Object b;

    public xy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        zy5 zy5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                long currentTimeMillis = System.currentTimeMillis();
                az5 az5Var = (az5) ((yy5) obj).b;
                Intro.setPage(az5Var.L);
                Intro.setDate(((float) (currentTimeMillis - az5Var.N)) / 1000.0f);
                Intro.onDrawFrame(0);
                zy5 zy5Var2 = az5Var.M;
                if (zy5Var2 != null && zy5Var2.isAlive() && (eGLDisplay = (zy5Var = az5Var.M).c) != null && (eGLSurface = zy5Var.f) != null) {
                    try {
                        zy5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 1:
                az5 az5Var2 = (az5) ((fw0) obj).c;
                az5Var2.presentFragment(new po6(), true);
                az5Var2.Q = true;
                return;
            case 2:
                ((zy5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 3:
                jz5 jz5Var = (jz5) obj;
                jz5Var.f.e.smoothScrollTo(0, jz5Var.getHeight());
                return;
            case 4:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 5:
                jo4 jo4Var = (jo4) obj;
                o46 o46Var = (o46) jo4Var.c;
                if (o46Var == o46.b) {
                    jo4Var.a(o46.a, true);
                    return;
                } else if (o46Var == o46.c) {
                    jo4Var.a(o46.d, true);
                    return;
                } else {
                    return;
                }
            case 6:
                i56 i56Var = ((rk8) obj).F1;
                if (i56Var != null) {
                    i56Var.E0();
                    return;
                }
                return;
            case 7:
                ((d21) obj).b();
                return;
            case 8:
                ((LaunchActivity) ((ae3) obj).b).E0.setVisibility(8);
                return;
            case 9:
                y86 y86Var = (y86) obj;
                LaunchActivity launchActivity = y86Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    y86Var.requestLayout();
                    return;
                }
                return;
            case 10:
                gb6 gb6Var = (gb6) ((vc) obj).d;
                gb6Var.q1.presentFragment(z9b.m0(gb6Var.a1(), true));
                return;
            case 11:
                yc6 yc6Var = (yc6) obj;
                w89 w89Var = yc6Var.d;
                if (w89Var != null) {
                    yc6Var.q0(w89Var.getCurrentLink());
                    return;
                }
                return;
            case 12:
                rf6 rf6Var = (rf6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = rf6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    qf6 qf6Var = (qf6) obj2;
                    if (qf6Var.b && uptimeMillis - qf6Var.c > 5000) {
                        arrayList.remove(qf6Var);
                        rf6Var.removeView(qf6Var);
                    }
                }
                xy5 xy5Var = rf6Var.h;
                rf6Var.removeCallbacks(xy5Var);
                if (!arrayList.isEmpty()) {
                    rf6Var.postDelayed(xy5Var, 500L);
                    return;
                }
                return;
            case 13:
                kg6 kg6Var = (kg6) obj;
                ArrayList arrayList3 = kg6Var.s;
                xy5 xy5Var2 = kg6Var.I;
                if (xy5Var2 != null) {
                    nm.r(xy5Var2);
                    kg6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(kg6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    jg6 jg6Var = (jg6) arrayList3.get(size2);
                    ArrayList arrayList4 = jg6Var.f;
                    int size3 = arrayList4.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size3) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ig6 ig6Var = (ig6) obj3;
                            long j = ig6Var.g;
                            if (j <= 0 || currentTime - ig6Var.d > rm5.b(jg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new uf6(kg6Var, (byte) 1));
                kg6Var.n.O(true);
                kg6Var.t(true);
                kg6Var.l();
                return;
            case 14:
                xm8 xm8Var = ((vg6) obj).e.a;
                if (xm8Var != null) {
                    xm8Var.e();
                    return;
                }
                return;
            case 15:
                ((SurfaceTexture) obj).release();
                return;
            case 16:
                if (!((ki6) ((gl) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    ki6.D0().Y0();
                    return;
                }
                return;
            case 17:
                try {
                    kf9 currentListView = ((oj6) obj).c0.U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 18:
                EditTextBoldCursor[] editTextBoldCursorArr = ((gm6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    nm.J3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 19:
                jm6 jm6Var = (jm6) obj;
                sa9 sa9Var = jm6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = jm6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    jm6Var.H.d2(editTextBoldCursor2);
                    sa9Var.getAnimatedDrawable().J(0, false, false);
                    sa9Var.d();
                    return;
                }
                return;
            case 20:
                ((sa9) obj).d();
                return;
            case 21:
                double currentTimeMillis2 = System.currentTimeMillis();
                qm6 qm6Var = (qm6) ((r04) obj).b;
                double d = qm6Var.U;
                sn6 sn6Var = qm6Var.w;
                qm6Var.U = currentTimeMillis2;
                int i3 = (int) (qm6Var.T - (currentTimeMillis2 - d));
                qm6Var.T = i3;
                if (i3 >= 1000) {
                    int i4 = i3 / 1000;
                    int i5 = i4 / 60;
                    int i6 = i4 - (i5 * 60);
                    sn6Var.setTextSize(1, 13.0f);
                    int i7 = qm6Var.I;
                    if (i7 != 4 && i7 != 3 && i7 != 11) {
                        if (i7 == 2) {
                            sn6Var.setText(ki6.a0(null, null, 2131744823, Integer.valueOf(i5), Integer.valueOf(i6)));
                            return;
                        }
                        return;
                    }
                    sn6Var.setText(ki6.a0(null, null, 2131752572, Integer.valueOf(i5), Integer.valueOf(i6)));
                    return;
                }
                qm6Var.r();
                int i8 = qm6Var.I;
                if (i8 == 3 || i8 == 4 || i8 == 2 || i8 == 11) {
                    sn6Var.setTextSize(1, 15.0f);
                    int i9 = qm6Var.I;
                    if (i9 == 4) {
                        sn6Var.setText(ki6.M0(2131745739, null));
                    } else if (i9 == 15) {
                        sn6Var.setText(ki6.M0(2131751370, null));
                    } else if (i9 != 11 && i9 != 3) {
                        sn6Var.setText(nm.J2(ki6.M0(2131745740, null), true, 0.0f, 0.0f));
                    } else {
                        sn6Var.setText(ki6.M0(2131745738, null));
                    }
                    int i10 = aje.J9;
                    cke.X(sn6Var, i10, null);
                    sn6Var.setTag(2131296388, Integer.valueOf(i10));
                    return;
                }
                return;
            case 22:
                double currentTimeMillis3 = System.currentTimeMillis();
                un6 un6Var = ((tn6) obj).b;
                double d2 = currentTimeMillis3 - un6Var.h0;
                un6Var.h0 = currentTimeMillis3;
                int i11 = (int) (un6Var.f0 - d2);
                un6Var.f0 = i11;
                if (i11 <= 1000) {
                    un6.n(un6Var);
                    un6Var.w.setVisibility(8);
                    sn6 sn6Var2 = un6Var.y;
                    if (sn6Var2 != null) {
                        sn6Var2.setVisibility(0);
                    }
                    un6Var.t();
                    return;
                }
                return;
            case 23:
                double currentTimeMillis4 = System.currentTimeMillis();
                un6 un6Var2 = ((tn6) obj).b;
                double d3 = un6Var2.g0;
                sn6 sn6Var3 = un6Var2.w;
                un6Var2.g0 = currentTimeMillis4;
                int i12 = (int) (un6Var2.e0 - (currentTimeMillis4 - d3));
                un6Var2.e0 = i12;
                if (i12 >= 1000) {
                    int i13 = i12 / 1000;
                    int i14 = i13 / 60;
                    int i15 = i13 - (i14 * 60);
                    int i16 = un6Var2.m0;
                    if (i16 != 4 && i16 != 3 && i16 != 11) {
                        if (un6Var2.l0 == 2 && (i16 == 2 || i16 == 17 || i16 == 16)) {
                            sn6Var3.setText(ki6.a0("ResendSmsAvailableIn", null, 2131745680, Integer.valueOf(i14), Integer.valueOf(i15)));
                            return;
                        } else if (i16 == 2 || i16 == 17 || i16 == 16) {
                            sn6Var3.setText(ki6.a0("SmsAvailableIn", null, 2131744824, Integer.valueOf(i14), Integer.valueOf(i15)));
                            return;
                        } else {
                            return;
                        }
                    }
                    sn6Var3.setText(ki6.a0("CallAvailableIn", null, 2131752573, Integer.valueOf(i14), Integer.valueOf(i15)));
                    return;
                }
                un6Var2.u();
                int i17 = un6Var2.m0;
                if (i17 == 3 || i17 == 4 || i17 == 2 || i17 == 17 || i17 == 16 || i17 == 11) {
                    if (i17 == 4) {
                        sn6Var3.setText(ki6.M0(2131745739, "RequestCallButton"));
                    } else if (i17 != 11 && i17 != 3) {
                        sn6Var3.setText(ki6.M0(2131745737, "RequestSmsButton"));
                    } else {
                        sn6Var3.setText(ki6.M0(2131745738, null));
                    }
                    int i18 = aje.J9;
                    cke.X(sn6Var3, i18, null);
                    sn6Var3.setTag(2131296388, Integer.valueOf(i18));
                    return;
                }
                return;
            case 24:
                ((ke5) obj).run();
                return;
            case 25:
                ((fq6) obj).q();
                return;
            case 26:
                er6 er6Var = (er6) obj;
                er6Var.k = false;
                er6Var.e();
                return;
            case 27:
                bs6 bs6Var = (bs6) obj;
                if (bs6Var.d) {
                    bs6Var.e = true;
                    bs6Var.r = false;
                    bs6Var.f = 0.0f;
                    bs6Var.h = SystemClock.uptimeMillis();
                    bs6Var.invalidate();
                    return;
                }
                return;
            case 28:
                ((su6) obj).e();
                return;
            default:
                sm4 sm4Var = (sm4) obj;
                if (!sm4Var.b) {
                    sm4Var.b = true;
                    sm4Var.c = null;
                    sm4Var.e = null;
                    lb5 lb5Var = (lb5) sm4Var.d;
                    sm4Var.d = null;
                    if (lb5Var != null) {
                        lb5Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
