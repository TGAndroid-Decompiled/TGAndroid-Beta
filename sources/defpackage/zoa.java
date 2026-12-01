package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.RectF;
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
public final class zoa implements Runnable {
    public final byte a;
    public final Object b;

    public zoa(rcd rcdVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(rcdVar);
        this.b = rcdVar;
    }

    private final void a() {
        wtc wtcVar = (wtc) this.b;
        synchronized (wtcVar.a) {
            if (!wtcVar.b()) {
                return;
            }
            Log.e("WakeLock", String.valueOf(wtcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
            wtcVar.d();
            if (!wtcVar.b()) {
                return;
            }
            wtcVar.c = 1;
            wtcVar.e();
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        b9 b9Var;
        w18 w18Var;
        ih8 ih8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        ocb ocbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                apa apaVar = (apa) this.b;
                RectF rectF = apaVar.s;
                apaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                gl.e3(apaVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                qpa qpaVar = shutterButton.e;
                if (qpaVar != null) {
                    final d62 d62Var = (d62) qpaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d62Var.e;
                    j22 j22Var = chatAttachAlertPhotoLayout.d;
                    n62 n62Var = chatAttachAlertPhotoLayout.g0;
                    byte b = j22Var.Z1;
                    e eVar = j22Var.k1;
                    if ((b == 2 || (eVar instanceof ov1)) && !chatAttachAlertPhotoLayout.E0 && !j22Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !j22Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                nsb.y(null, 2131749301, new p31(chatAttachAlertPhotoLayout.e0, d62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(gl.M(30.0f)).setDuration(150L).setInterpolator(q53.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-gl.M(30.0f)).setDuration(150L);
                                q53 q53Var = q53.f;
                                duration.setInterpolator(q53Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                                e eVar2 = j22Var.k1;
                                if ((eVar2 instanceof ov1) && ((ov1) eVar2).y()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                d62Var.a = gl.t0(z);
                                gl.S3(n62Var, true);
                                n62Var.setText(gl.h0(0, true, false));
                                chatAttachAlertPhotoLayout.s0 = 0;
                                chatAttachAlertPhotoLayout.t0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        d62 d62Var2 = d62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(gl.h0(i2, true, false));
                                                    gl.e3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                gl.e3(d62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                gl.e2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = d62Var.a;
                                if (j22Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new fe1(d62Var, (byte) 17), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        d62 d62Var2 = d62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(gl.h0(i2, true, false));
                                                    gl.e3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                gl.e3(d62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.e0);
                                chatAttachAlertPhotoLayout.w0.a(rpa.b);
                                chatAttachAlertPhotoLayout.e0.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 2:
                System.currentTimeMillis();
                throw null;
            case 3:
                d0b d0bVar = (d0b) this.b;
                try {
                    c0b c0bVar = d0bVar.a;
                    if (c0bVar != null) {
                        c0bVar.g();
                        d0bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 4:
                ((v6b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                long currentTimeMillis = System.currentTimeMillis();
                z6b z6bVar = (z6b) this.b;
                int[][] iArr = z6bVar.f;
                int[][] iArr2 = z6bVar.e;
                long[][] jArr = z6bVar.d;
                long[][] jArr2 = z6bVar.c;
                RandomAccessFile randomAccessFile = z6bVar.r;
                gr5 gr5Var = z6bVar.s;
                if (Math.abs(currentTimeMillis - z6bVar.b) >= 2000) {
                    z6bVar.b = currentTimeMillis;
                    try {
                        gr5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    gr5Var.write(z6bVar.k(jArr2[i2][i4]), 0, 8);
                                    gr5Var.write(z6bVar.k(jArr[i2][i4]), 0, 8);
                                    gr5Var.write(z6bVar.j(iArr2[i2][i4]), 0, 4);
                                    gr5Var.write(z6bVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                gr5Var.write(z6bVar.j(z6bVar.n[i2]), 0, 4);
                                gr5Var.write(z6bVar.k(z6bVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    gr5Var.write(z6bVar.k(jArr2[i5][7]), 0, 8);
                                    gr5Var.write(z6bVar.k(jArr[i5][7]), 0, 8);
                                    gr5Var.write(z6bVar.j(iArr2[i5][7]), 0, 4);
                                    gr5Var.write(z6bVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(gr5Var.a, 0, gr5Var.b);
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
            case 6:
                z7b z7bVar = (z7b) this.b;
                View view = z7bVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                z7bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 7:
                ((dhb) this.b).M0 = false;
                return;
            case 8:
                zbb zbbVar = (zbb) this.b;
                zbbVar.b = false;
                zbbVar.invalidate();
                return;
            case 9:
                ((ThemeEditorView) this.b).a = false;
                try {
                    ctb.k();
                    ctb.n();
                    ctb.p();
                    ctb.j(false, false);
                    aub.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 10:
                f2c f2cVar = (f2c) this.b;
                f2cVar.G.setVisibility(0);
                f2cVar.G.setAlpha(0.0f);
                f2cVar.G.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (b9Var = actionMenuView.K) != null) {
                    b9Var.l();
                    return;
                }
                return;
            case 12:
                vgc vgcVar = (vgc) this.b;
                String str = vgcVar.e2;
                if (str != null) {
                    if (vgcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(vgcVar.a).cancelRequest(vgcVar.m2, true);
                        vgcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    vgcVar.m2 = ConnectionsManager.getInstance(vgcVar.a).sendRequest(tL_contacts_search, new ru9(vgcVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                pkc pkcVar = (pkc) this.b;
                if (pkcVar.d && (w18Var = pkcVar.f) != null && w18Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = pkcVar.a.a;
                    okc okcVar = photoViewer.G2;
                    if (okcVar != null) {
                        j2 = okcVar.S();
                    }
                    rcb rcbVar = pkcVar.b;
                    if (rcbVar != null && rcbVar.o && !rcbVar.h && !rcbVar.e(rcb.a(j2))) {
                        rcbVar.f();
                    }
                    if (pkcVar.g != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < pkcVar.g.size()) {
                                ocb ocbVar2 = (ocb) pkcVar.g.get(i6);
                                if (j2 >= ocbVar2.a && j2 < ocbVar2.b) {
                                    ocbVar = ocbVar2;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    z3 = (ocbVar == null || TextUtils.isEmpty(ocbVar.c)) ? false : false;
                    if (z3) {
                        if (ocbVar != pkcVar.h || !TextUtils.equals(ocbVar.c, pkcVar.f.getText())) {
                            pkcVar.h = ocbVar;
                            pkcVar.f.setText(ocbVar.c);
                        }
                        pkcVar.f.setSpokenWords(ocbVar.d);
                        pkcVar.f.A(j2);
                    }
                    if (z3 != pkcVar.i) {
                        pkcVar.i = z3;
                        pkcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = pkcVar.f.animate();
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
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - gl.M(8.0f);
                    wh8 wh8Var = photoViewer.i3;
                    if (wh8Var != null && wh8Var.getVisibility() == 0) {
                        height = gl.S1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    ug8 ug8Var = photoViewer.U1;
                    if (ug8Var != null && photoViewer.a2 != null && ug8Var.getVisibility() == 0 && (ih8Var = photoViewer.R1) != null && ih8Var.getVisibility() == 0) {
                        height = gl.S1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - gl.M(8.0f)) - pkcVar.f.getHeight();
                    if (pkcVar.f.getTranslationY() != M) {
                        pkcVar.f.setTranslationY(M);
                    }
                    pkcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                hnc hncVar = (hnc) this.b;
                hncVar.setScrollState(0);
                hncVar.s();
                return;
            case 15:
                wnc wncVar = (wnc) this.b;
                if (wncVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + wncVar.g0;
                    wncVar.g0 = f4;
                    wncVar.setAnimationIdicatorProgress(wncVar.b0.getInterpolation(f4));
                    float f5 = wncVar.g0;
                    if (f5 > 1.0f) {
                        wncVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        gl.d3(wncVar.j0);
                        return;
                    }
                    wncVar.K = false;
                    wncVar.setEnabled(true);
                    vnc vncVar = wncVar.E;
                    if (vncVar != null) {
                        vncVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                kqc kqcVar = (kqc) this.b;
                ea1 ea1Var = kqcVar.b;
                if (ea1Var != null) {
                    ea1Var.b();
                }
                long c = y91.c();
                boolean a = ea1.a(VoIPService.getSharedInstance());
                if (c != kqcVar.c || a != kqcVar.d) {
                    kqcVar.c = c;
                    kqcVar.d = a;
                    aj8 aj8Var = kqcVar.a;
                    if (aj8Var != null) {
                        aj8Var.e();
                    }
                }
                gl.e3(this, 500L);
                return;
            case 17:
                cwc cwcVar = (cwc) this.b;
                if (cwcVar.a != null && cwcVar.e != null) {
                    cwcVar.d1();
                    if (cwcVar.s) {
                        cwcVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                iwc iwcVar = (iwc) this.b;
                rwc rwcVar = iwcVar.H;
                if (iwcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (rwcVar.a) {
                        long j3 = rwcVar.j;
                        if (j3 == 0) {
                            rwcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            rwcVar.j = nanoTime;
                            if (rwcVar.i - rwcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = rwcVar.d;
                                rwcVar.d = of4.A(rwcVar.b, f6, exp, f6);
                                float f7 = rwcVar.e;
                                rwcVar.e = of4.A(rwcVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (rwcVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, rwcVar.b - rwcVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    iwcVar.L = f2;
                    if (rwcVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, rwcVar.c - rwcVar.e));
                    }
                    float c2 = iwc.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = iwcVar.M;
                    float A = of4.A(iwcVar.L, f8, 1.0f, f8);
                    iwcVar.M = A;
                    float f9 = iwcVar.N;
                    float A2 = of4.A(c2, f9, 1.0f, f9);
                    iwcVar.N = A2;
                    float f10 = iwcVar.f0;
                    iwcVar.b((A * f10) + iwcVar.O + iwcVar.e0, (A2 * f10) + iwcVar.P);
                    iwcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                a5d a5dVar = (a5d) this.b;
                a87 a87Var = a5dVar.n;
                if (a87Var != null && a5dVar.getParentActivity() != null && a5dVar.s != null) {
                    fg7.s1(a5d.Y(a5dVar)).P4(6, 0, a87.B0(a87Var.k), 0L, null);
                    gl.e3(a5dVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (d6d.h.remove(this)) {
                    gl.r(this);
                    ((vm1) this.b).run();
                    return;
                }
                return;
            case 21:
                sbd sbdVar = (sbd) this.b;
                z25 z25Var = sbdVar.d;
                Context context = sbdVar.c;
                z25Var.getClass();
                if (!s35.a.getAndSet(true)) {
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
            case 22:
                ((dcd) this.b).a();
                return;
            case 23:
                t25 t25Var = ((dcd) ((ic9) this.b).b).b;
                t25Var.d(t25Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((rcd) this.b).k.b(new zt2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                tdd tddVar = (tdd) this.b;
                ReentrantLock reentrantLock = tddVar.o;
                reentrantLock.lock();
                try {
                    tddVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 27:
                a();
                return;
            case 28:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            default:
                fkd fkdVar = (fkd) this.b;
                synchronized (fkd.i) {
                    if (fkdVar.d()) {
                        fkdVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public zoa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zoa(odd oddVar, dd ddVar) {
        this.a = (byte) 25;
        this.b = ddVar;
    }
}
