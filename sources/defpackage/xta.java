package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class xta implements Runnable {
    public final byte a;
    public Object b;

    public xta(phd phdVar) {
        this.a = (byte) 22;
        Objects.requireNonNull(phdVar);
        this.b = phdVar;
    }

    private final void a() {
        epd epdVar = (epd) this.b;
        synchronized (epd.i) {
            if (!epdVar.d()) {
                return;
            }
            epdVar.f(15);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        e9 e9Var;
        z58 z58Var;
        ml8 ml8Var;
        float f;
        long j;
        float f2;
        g2e g2eVar;
        tyd tydVar;
        long j2 = 0;
        float f3 = 0.0f;
        ihb ihbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                yta ytaVar = shutterButton.e;
                if (ytaVar != null) {
                    final w62 w62Var = (w62) ytaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w62Var.e;
                    b32 b32Var = chatAttachAlertPhotoLayout.d;
                    g72 g72Var = chatAttachAlertPhotoLayout.g0;
                    byte b = b32Var.Z1;
                    e eVar = b32Var.k1;
                    if ((b == 2 || (eVar instanceof gw1)) && !chatAttachAlertPhotoLayout.E0 && !b32Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !b32Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                c4c.x(null, 2131749276, new m41(chatAttachAlertPhotoLayout.e0, w62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.o1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(bm.M(30.0f)).setDuration(150L).setInterpolator(f73.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-bm.M(30.0f)).setDuration(150L);
                                f73 f73Var = f73.f;
                                duration.setInterpolator(f73Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                                e eVar2 = b32Var.k1;
                                if ((eVar2 instanceof gw1) && ((gw1) eVar2).z()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                w62Var.a = bm.t0(z);
                                bm.U3(g72Var, true);
                                g72Var.setText(bm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.s0 = 0;
                                chatAttachAlertPhotoLayout.t0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        w62 w62Var2 = w62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i2, true, false));
                                                    bm.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                bm.g3(w62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                bm.g2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = w62Var.a;
                                if (b32Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new ff1(w62Var, (byte) 16), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        w62 w62Var2 = w62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i2, true, false));
                                                    bm.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                bm.g3(w62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.e0);
                                chatAttachAlertPhotoLayout.w0.a(zta.b);
                                chatAttachAlertPhotoLayout.e0.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 1:
                w4b w4bVar = (w4b) this.b;
                try {
                    v4b v4bVar = w4bVar.a;
                    if (v4bVar != null) {
                        v4bVar.g();
                        w4bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 2:
                ((pbb) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                tbb tbbVar = (tbb) this.b;
                int[][] iArr = tbbVar.f;
                int[][] iArr2 = tbbVar.e;
                long[][] jArr = tbbVar.d;
                long[][] jArr2 = tbbVar.c;
                RandomAccessFile randomAccessFile = tbbVar.r;
                nu5 nu5Var = tbbVar.s;
                if (Math.abs(currentTimeMillis - tbbVar.b) >= 2000) {
                    tbbVar.b = currentTimeMillis;
                    try {
                        nu5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    nu5Var.write(tbbVar.k(jArr2[i2][i4]), 0, 8);
                                    nu5Var.write(tbbVar.k(jArr[i2][i4]), 0, 8);
                                    nu5Var.write(tbbVar.j(iArr2[i2][i4]), 0, 4);
                                    nu5Var.write(tbbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                nu5Var.write(tbbVar.j(tbbVar.n[i2]), 0, 4);
                                nu5Var.write(tbbVar.k(tbbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    nu5Var.write(tbbVar.k(jArr2[i5][7]), 0, 8);
                                    nu5Var.write(tbbVar.k(jArr[i5][7]), 0, 8);
                                    nu5Var.write(tbbVar.j(iArr2[i5][7]), 0, 4);
                                    nu5Var.write(tbbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(nu5Var.a, 0, nu5Var.b);
                                randomAccessFile.getFD().sync();
                                return;
                            }
                        }
                    } catch (Exception unused) {
                        return;
                    }
                } else {
                    return;
                }
            case 4:
                tcb tcbVar = (tcb) this.b;
                View view = tcbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                tcbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((wlb) this.b).M0 = false;
                return;
            case 6:
                tgb tgbVar = (tgb) this.b;
                tgbVar.b = false;
                tgbVar.invalidate();
                return;
            case 7:
                ((ThemeEditorView) this.b).a = false;
                try {
                    vxb.k();
                    vxb.n();
                    vxb.p();
                    vxb.j(false, false);
                    xyb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 8:
                c7c c7cVar = (c7c) this.b;
                c7cVar.G.setVisibility(0);
                c7cVar.G.setAlpha(0.0f);
                c7cVar.G.animate().alpha(1.0f).start();
                return;
            case 9:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.K) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 10:
                rlc rlcVar = (rlc) this.b;
                String str = rlcVar.e2;
                if (str != null) {
                    if (rlcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(rlcVar.a).cancelRequest(rlcVar.m2, true);
                        rlcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    rlcVar.m2 = ConnectionsManager.getInstance(rlcVar.a).sendRequest(tL_contacts_search, new rv9(rlcVar, (byte) 23));
                    return;
                }
                return;
            case 11:
                npc npcVar = (npc) this.b;
                if (npcVar.d && (z58Var = npcVar.f) != null && z58Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = npcVar.a.a;
                    mpc mpcVar = photoViewer.G2;
                    if (mpcVar != null) {
                        j2 = mpcVar.S();
                    }
                    lhb lhbVar = npcVar.b;
                    if (lhbVar != null && lhbVar.o && !lhbVar.h && !lhbVar.e(lhb.a(j2))) {
                        lhbVar.f();
                    }
                    if (npcVar.g != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < npcVar.g.size()) {
                                ihb ihbVar2 = (ihb) npcVar.g.get(i6);
                                if (j2 >= ihbVar2.a && j2 < ihbVar2.b) {
                                    ihbVar = ihbVar2;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    z3 = (ihbVar == null || TextUtils.isEmpty(ihbVar.c)) ? false : false;
                    if (z3) {
                        if (ihbVar != npcVar.h || !TextUtils.equals(ihbVar.c, npcVar.f.getText())) {
                            npcVar.h = ihbVar;
                            npcVar.f.setText(ihbVar.c);
                        }
                        npcVar.f.setSpokenWords(ihbVar.d);
                        npcVar.f.B(j2);
                    }
                    if (z3 != npcVar.i) {
                        npcVar.i = z3;
                        npcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = npcVar.f.animate();
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ViewPropertyAnimator alpha = animate.alpha(f);
                        if (z3) {
                            j = 120;
                        } else {
                            j = 180;
                        }
                        alpha.setDuration(j).start();
                    }
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - bm.M(8.0f);
                    am8 am8Var = photoViewer.i3;
                    if (am8Var != null && am8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    wk8 wk8Var = photoViewer.U1;
                    if (wk8Var != null && photoViewer.a2 != null && wk8Var.getVisibility() == 0 && (ml8Var = photoViewer.R1) != null && ml8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - bm.M(8.0f)) - npcVar.f.getHeight();
                    if (npcVar.f.getTranslationY() != M) {
                        npcVar.f.setTranslationY(M);
                    }
                    npcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 12:
                fsc fscVar = (fsc) this.b;
                fscVar.setScrollState(0);
                fscVar.s();
                return;
            case 13:
                usc uscVar = (usc) this.b;
                if (uscVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + uscVar.g0;
                    uscVar.g0 = f4;
                    uscVar.setAnimationIdicatorProgress(uscVar.b0.getInterpolation(f4));
                    float f5 = uscVar.g0;
                    if (f5 > 1.0f) {
                        uscVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        bm.f3(uscVar.j0);
                        return;
                    }
                    uscVar.K = false;
                    uscVar.setEnabled(true);
                    tsc tscVar = uscVar.E;
                    if (tscVar != null) {
                        tscVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                gvc gvcVar = (gvc) this.b;
                eb1 eb1Var = gvcVar.b;
                if (eb1Var != null) {
                    eb1Var.b();
                }
                long c = ya1.c();
                boolean a = eb1.a(VoIPService.getSharedInstance());
                if (c != gvcVar.c || a != gvcVar.d) {
                    gvcVar.c = c;
                    gvcVar.d = a;
                    dn8 dn8Var = gvcVar.a;
                    if (dn8Var != null) {
                        dn8Var.e();
                    }
                }
                bm.g3(this, 500L);
                return;
            case 15:
                z0d z0dVar = (z0d) this.b;
                if (z0dVar.a != null && z0dVar.e != null) {
                    z0dVar.f1();
                    if (z0dVar.s) {
                        z0dVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                f1d f1dVar = (f1d) this.b;
                o1d o1dVar = f1dVar.H;
                if (f1dVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (o1dVar.a) {
                        long j3 = o1dVar.j;
                        if (j3 == 0) {
                            o1dVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            o1dVar.j = nanoTime;
                            if (o1dVar.i - o1dVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = o1dVar.d;
                                o1dVar.d = go4.z(o1dVar.b, f6, exp, f6);
                                float f7 = o1dVar.e;
                                o1dVar.e = go4.z(o1dVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (o1dVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, o1dVar.b - o1dVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    f1dVar.L = f2;
                    if (o1dVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, o1dVar.c - o1dVar.e));
                    }
                    float c2 = f1d.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = f1dVar.M;
                    float z4 = go4.z(f1dVar.L, f8, 1.0f, f8);
                    f1dVar.M = z4;
                    float f9 = f1dVar.N;
                    float z5 = go4.z(c2, f9, 1.0f, f9);
                    f1dVar.N = z5;
                    float f10 = f1dVar.f0;
                    f1dVar.b((z4 * f10) + f1dVar.O + f1dVar.e0, (z5 * f10) + f1dVar.P);
                    f1dVar.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                cad cadVar = (cad) this.b;
                xa7 xa7Var = cadVar.n;
                if (xa7Var != null && cadVar.getParentActivity() != null && cadVar.s != null) {
                    ij7.s1(cad.a0(cadVar)).Q4(6, 0, xa7.B0(xa7Var.k), 0L, null);
                    bm.g3(cadVar.s, 25000L);
                    return;
                }
                return;
            case 18:
                if (ebd.h.remove(this)) {
                    bm.r(this);
                    ((on1) this.b).run();
                    return;
                }
                return;
            case 19:
                qgd qgdVar = (qgd) this.b;
                c65 c65Var = qgdVar.d;
                Context context = qgdVar.c;
                c65Var.getClass();
                if (!v65.a.getAndSet(true)) {
                    try {
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager != null) {
                            notificationManager.cancel(10436);
                            return;
                        }
                        return;
                    } catch (SecurityException e3) {
                        Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e3);
                        return;
                    }
                }
                return;
            case 20:
                ((bhd) this.b).a();
                return;
            case 21:
                w55 w55Var = ((bhd) ((uz8) this.b).b).b;
                w55Var.d(w55Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 22:
                ((phd) this.b).k.b(new mv2(4, null, null));
                return;
            case 23:
                return;
            case 24:
                tid tidVar = (tid) this.b;
                ReentrantLock reentrantLock = tidVar.o;
                reentrantLock.lock();
                try {
                    tidVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 25:
                tyc tycVar = (tyc) this.b;
                synchronized (tycVar.a) {
                    if (tycVar.b()) {
                        Log.e("WakeLock", String.valueOf(tycVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        tycVar.d();
                        if (tycVar.b()) {
                            tycVar.c = 1;
                            tycVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 26:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                esd esdVar = (esd) this.b;
                ej0 ej0Var = esdVar.e;
                ej0Var.k(0);
                qj0 qj0Var = yyd.i;
                ej0Var.j(24, esdVar.d, qj0Var);
                esdVar.c(qj0Var);
                return;
            default:
                a4e a4eVar = (a4e) this.b;
                if (a4eVar != null && (g2eVar = a4eVar.n) != null) {
                    this.b = null;
                    if (g2eVar.isDone()) {
                        Object obj = a4eVar.a;
                        if (obj == null) {
                            if (g2eVar.isDone()) {
                                if (izd.h.f(a4eVar, null, a4e.h(g2eVar))) {
                                    a4e.j(a4eVar);
                                    return;
                                }
                                return;
                            }
                            ryd rydVar = new ryd(a4eVar, g2eVar);
                            if (izd.h.f(a4eVar, null, rydVar)) {
                                try {
                                    g2eVar.c(rydVar, i0e.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        tydVar = new tyd(th);
                                    } catch (Error | Exception unused2) {
                                        tydVar = tyd.b;
                                    }
                                    izd.h.f(a4eVar, rydVar, tydVar);
                                    return;
                                }
                            }
                            obj = a4eVar.a;
                        }
                        if (obj instanceof qyd) {
                            g2eVar.cancel(((qyd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = a4eVar.r;
                        a4eVar.r = null;
                        String str2 = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str2 = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (izd.h.f(a4eVar, null, new tyd(new TimeoutException(str2 + ": " + g2eVar.toString())))) {
                            a4e.j(a4eVar);
                        }
                        return;
                    } finally {
                        g2eVar.cancel(true);
                    }
                }
                return;
        }
    }

    public xta(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xta() {
        this.a = (byte) 29;
    }

    public xta(nid nidVar, qd qdVar) {
        this.a = (byte) 23;
        this.b = qdVar;
    }
}
