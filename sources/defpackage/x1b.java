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
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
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
public final class x1b implements Runnable {
    public final byte a;
    public final Object b;

    public x1b(psd psdVar) {
        this.a = (byte) 23;
        Objects.requireNonNull(psdVar);
        this.b = psdVar;
    }

    private final void a() {
        a0e a0eVar = (a0e) this.b;
        synchronized (a0e.i) {
            if (!a0eVar.d()) {
                return;
            }
            a0eVar.f(15);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        lpb lpbVar;
        ro1 ro1Var;
        e9 e9Var;
        tc8 tc8Var;
        hs8 hs8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        mpb mpbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                y1b y1bVar = shutterButton.e;
                if (y1bVar != null) {
                    final y72 y72Var = (y72) y1bVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y72Var.e;
                    d42 d42Var = chatAttachAlertPhotoLayout.d;
                    j82 j82Var = chatAttachAlertPhotoLayout.j0;
                    byte b = d42Var.c2;
                    e eVar = d42Var.n1;
                    if ((b == 2 || (eVar instanceof zw1)) && !chatAttachAlertPhotoLayout.H0 && !d42Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !d42Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                cyb.v(null, 2131749240, new d51(chatAttachAlertPhotoLayout.h0, y72Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.k0[i].animate().alpha(0.0f).translationX(cm.M(30.0f)).setDuration(150L).setInterpolator(i83.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-cm.M(30.0f)).setDuration(150L);
                                i83 i83Var = i83.f;
                                duration.setInterpolator(i83Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                                e eVar2 = d42Var.n1;
                                if ((eVar2 instanceof zw1) && ((zw1) eVar2).B()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                y72Var.a = cm.t0(z);
                                cm.U3(j82Var, true);
                                j82Var.setText(cm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        y72 y72Var2 = y72Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y72Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i2;
                                                    chatAttachAlertPhotoLayout2.j0.setText(cm.h0(i2, true, false));
                                                    cm.g3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                cm.g3(y72Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                cm.g2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = y72Var.a;
                                if (d42Var.c2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new wf1(y72Var, (byte) 16), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        y72 y72Var2 = y72Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y72Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i2;
                                                    chatAttachAlertPhotoLayout2.j0.setText(cm.h0(i2, true, false));
                                                    cm.g3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                cm.g3(y72Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(z1b.b);
                                chatAttachAlertPhotoLayout.h0.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 1:
                wcb wcbVar = (wcb) this.b;
                try {
                    vcb vcbVar = wcbVar.a;
                    if (vcbVar != null) {
                        vcbVar.g();
                        wcbVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 2:
                ((njb) this.b).e0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                rjb rjbVar = (rjb) this.b;
                int[][] iArr = rjbVar.f;
                int[][] iArr2 = rjbVar.e;
                long[][] jArr = rjbVar.d;
                long[][] jArr2 = rjbVar.c;
                RandomAccessFile randomAccessFile = rjbVar.r;
                mz5 mz5Var = rjbVar.s;
                if (Math.abs(currentTimeMillis - rjbVar.b) >= 2000) {
                    rjbVar.b = currentTimeMillis;
                    try {
                        mz5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    mz5Var.write(rjbVar.k(jArr2[i2][i4]), 0, 8);
                                    mz5Var.write(rjbVar.k(jArr[i2][i4]), 0, 8);
                                    mz5Var.write(rjbVar.j(iArr2[i2][i4]), 0, 4);
                                    mz5Var.write(rjbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                mz5Var.write(rjbVar.j(rjbVar.n[i2]), 0, 4);
                                mz5Var.write(rjbVar.k(rjbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    mz5Var.write(rjbVar.k(jArr2[i5][7]), 0, 8);
                                    mz5Var.write(rjbVar.k(jArr[i5][7]), 0, 8);
                                    mz5Var.write(rjbVar.j(iArr2[i5][7]), 0, 4);
                                    mz5Var.write(rjbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(mz5Var.a, 0, mz5Var.b);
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
                rkb rkbVar = (rkb) this.b;
                View view = rkbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                rkbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((aub) this.b).P0 = false;
                return;
            case 6:
                rob robVar = (rob) this.b;
                robVar.b = false;
                robVar.invalidate();
                return;
            case 7:
                ppb ppbVar = (ppb) this.b;
                TreeMap treeMap = ppbVar.s;
                if (!ppbVar.h && (lpbVar = ppbVar.x) != null && ppbVar.l >= 0) {
                    int b2 = ppb.b(lpbVar.get());
                    boolean z4 = ppbVar.m;
                    int i6 = ppbVar.l;
                    if (!z4 ? !(i6 < b2 || i6 > Math.max(0, ppbVar.d) + b2) : i6 == b2) {
                        cm.g3(this, 100L);
                        return;
                    }
                    pj4.b("Dictation: captions: chunk " + ppbVar.l + " dropped, the video is in " + b2);
                    AtomicBoolean atomicBoolean = ppbVar.n;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        ppbVar.n = null;
                        return;
                    } else if (!ppbVar.m && (ro1Var = ppbVar.H) != null) {
                        ro1Var.run();
                        ppbVar.H = null;
                        gpb gpbVar = (gpb) treeMap.get(Integer.valueOf(ppbVar.l));
                        if (gpbVar != null && !gpbVar.c) {
                            treeMap.remove(Integer.valueOf(ppbVar.l));
                        }
                        ppbVar.l = -1;
                        ppbVar.z = false;
                        ppbVar.o();
                        ppbVar.m();
                        return;
                    } else {
                        cm.g3(this, 100L);
                        return;
                    }
                }
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    j6c.k();
                    j6c.n();
                    j6c.p();
                    j6c.j(false, false);
                    m7c.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 9:
                ufc ufcVar = (ufc) this.b;
                ufcVar.J.setVisibility(0);
                ufcVar.J.setAlpha(0.0f);
                ufcVar.J.animate().alpha(1.0f).start();
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 11:
                tuc tucVar = (tuc) this.b;
                String str = tucVar.h2;
                if (str != null) {
                    if (tucVar.p2 >= 0) {
                        ConnectionsManager.getInstance(tucVar.a).cancelRequest(tucVar.p2, true);
                        tucVar.p2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tucVar.p2 = ConnectionsManager.getInstance(tucVar.a).sendRequest(tL_contacts_search, new u2a(tucVar, (byte) 24));
                    return;
                }
                return;
            case 12:
                d0d d0dVar = (d0d) this.b;
                if (d0dVar.d && (tc8Var = d0dVar.f) != null && tc8Var.isAttachedToWindow()) {
                    d0dVar.f();
                    PhotoViewer photoViewer = d0dVar.a.a;
                    b0d b0dVar = photoViewer.J2;
                    if (b0dVar != null) {
                        j2 = b0dVar.S();
                    }
                    ppb ppbVar2 = d0dVar.b;
                    if (ppbVar2 != null && ppbVar2.y && !ppbVar2.h && !ppbVar2.k(ppb.b(j2))) {
                        ppbVar2.m();
                    }
                    if (d0dVar.g != null) {
                        int i7 = 0;
                        while (true) {
                            if (i7 < d0dVar.g.size()) {
                                mpb mpbVar2 = (mpb) d0dVar.g.get(i7);
                                if (j2 >= mpbVar2.a && j2 < mpbVar2.b) {
                                    mpbVar = mpbVar2;
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                    z3 = (mpbVar == null || TextUtils.isEmpty(mpbVar.c)) ? false : false;
                    if (z3) {
                        if (mpbVar != d0dVar.h || !TextUtils.equals(mpbVar.c, d0dVar.f.getText())) {
                            d0dVar.h = mpbVar;
                            d0dVar.f.setText(mpbVar.c);
                        }
                        d0dVar.f.setSpokenWords(mpbVar.d);
                        d0dVar.f.B(j2);
                    }
                    if (z3 != d0dVar.i) {
                        d0dVar.i = z3;
                        d0dVar.f.animate().cancel();
                        ViewPropertyAnimator animate = d0dVar.f.animate();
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
                    float height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - cm.M(8.0f);
                    vs8 vs8Var = photoViewer.l3;
                    if (vs8Var != null && vs8Var.getVisibility() == 0) {
                        height = cm.U1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    tr8 tr8Var = photoViewer.X1;
                    if (tr8Var != null && photoViewer.d2 != null && tr8Var.getVisibility() == 0 && (hs8Var = photoViewer.U1) != null && hs8Var.getVisibility() == 0) {
                        height = cm.U1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - cm.M(8.0f)) - photoViewer.i0.getHeight();
                    if (d0dVar.f.getTranslationY() != M) {
                        d0dVar.f.setTranslationY(M);
                    }
                    d0dVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                z2d z2dVar = (z2d) this.b;
                z2dVar.setScrollState(0);
                z2dVar.s();
                return;
            case 14:
                o3d o3dVar = (o3d) this.b;
                if (o3dVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + o3dVar.j0;
                    o3dVar.j0 = f4;
                    o3dVar.setAnimationIdicatorProgress(o3dVar.e0.getInterpolation(f4));
                    float f5 = o3dVar.j0;
                    if (f5 > 1.0f) {
                        o3dVar.j0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        cm.f3(o3dVar.m0);
                        return;
                    }
                    o3dVar.N = false;
                    o3dVar.setEnabled(true);
                    n3d n3dVar = o3dVar.H;
                    if (n3dVar != null) {
                        n3dVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                b6d b6dVar = (b6d) this.b;
                vb1 vb1Var = b6dVar.b;
                if (vb1Var != null) {
                    vb1Var.b();
                }
                long c = pb1.c();
                boolean a = vb1.a(VoIPService.getSharedInstance());
                if (c != b6dVar.c || a != b6dVar.d) {
                    b6dVar.c = c;
                    b6dVar.d = a;
                    zt8 zt8Var = b6dVar.a;
                    if (zt8Var != null) {
                        zt8Var.e();
                    }
                }
                cm.g3(this, 500L);
                return;
            case 16:
                vbd vbdVar = (vbd) this.b;
                if (vbdVar.a != null && vbdVar.e != null) {
                    vbdVar.m1();
                    if (vbdVar.s) {
                        vbdVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                bcd bcdVar = (bcd) this.b;
                kcd kcdVar = bcdVar.K;
                if (bcdVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (kcdVar.a) {
                        long j3 = kcdVar.j;
                        if (j3 == 0) {
                            kcdVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            kcdVar.j = nanoTime;
                            if (kcdVar.i - kcdVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = kcdVar.d;
                                kcdVar.d = nk4.z(kcdVar.b, f6, exp, f6);
                                float f7 = kcdVar.e;
                                kcdVar.e = nk4.z(kcdVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (kcdVar.a) {
                        f2 = cyb.z(kcdVar.b, kcdVar.d, 15.0f, -15.0f);
                    } else {
                        f2 = 0.0f;
                    }
                    bcdVar.O = f2;
                    if (kcdVar.a) {
                        f3 = cyb.z(kcdVar.c, kcdVar.e, 15.0f, -15.0f);
                    }
                    float c2 = bcd.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = bcdVar.P;
                    float z5 = nk4.z(bcdVar.O, f8, 1.0f, f8);
                    bcdVar.P = z5;
                    float f9 = bcdVar.Q;
                    float z6 = nk4.z(c2, f9, 1.0f, f9);
                    bcdVar.Q = z6;
                    float f10 = bcdVar.i0;
                    bcdVar.b((z5 * f10) + bcdVar.R + bcdVar.h0, (z6 * f10) + bcdVar.S);
                    bcdVar.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                wkd wkdVar = (wkd) this.b;
                ug7 ug7Var = wkdVar.n;
                if (ug7Var != null && wkdVar.getParentActivity() != null && wkdVar.s != null) {
                    ep7.s1(wkd.g0(wkdVar)).Q4(6, 0, ug7.B0(ug7Var.k), 0L, null);
                    cm.g3(wkdVar.s, 25000L);
                    return;
                }
                return;
            case 19:
                if (amd.h.remove(this)) {
                    cm.r(this);
                    ((ko1) this.b).run();
                    return;
                }
                return;
            case 20:
                qrd qrdVar = (qrd) this.b;
                va5 va5Var = qrdVar.d;
                Context context = qrdVar.c;
                va5Var.getClass();
                if (!ob5.a.getAndSet(true)) {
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
            case 21:
                ((bsd) this.b).a();
                return;
            case 22:
                oa5 oa5Var = ((bsd) ((pf9) this.b).b).b;
                oa5Var.d(oa5Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 23:
                ((psd) this.b).k.b(new sw2(4, null, null));
                return;
            case 24:
                return;
            case 25:
                ttd ttdVar = (ttd) this.b;
                ReentrantLock reentrantLock = ttdVar.o;
                reentrantLock.lock();
                try {
                    ttdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 26:
                p9d p9dVar = (p9d) this.b;
                synchronized (p9dVar.a) {
                    if (p9dVar.b()) {
                        Log.e("WakeLock", String.valueOf(p9dVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        p9dVar.d();
                        if (p9dVar.b()) {
                            p9dVar.c = 1;
                            p9dVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 27:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 28:
                a();
                return;
            default:
                y2e y2eVar = (y2e) this.b;
                qj0 qj0Var = y2eVar.d;
                qj0Var.k(0);
                bk0 bk0Var = s9e.i;
                qj0Var.j(24, bk0Var);
                y2eVar.c(bk0Var);
                return;
        }
    }

    public x1b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public x1b(mtd mtdVar, rd rdVar) {
        this.a = (byte) 24;
        this.b = rdVar;
    }
}
