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
public final class woa implements Runnable {
    public final byte a;
    public final Object b;

    public woa(ocd ocdVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(ocdVar);
        this.b = ocdVar;
    }

    private final void a() {
        ttc ttcVar = (ttc) this.b;
        synchronized (ttcVar.a) {
            if (!ttcVar.b()) {
                return;
            }
            Log.e("WakeLock", String.valueOf(ttcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
            ttcVar.d();
            if (!ttcVar.b()) {
                return;
            }
            ttcVar.c = 1;
            ttcVar.e();
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        b9 b9Var;
        t18 t18Var;
        fh8 fh8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        lcb lcbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                xoa xoaVar = (xoa) this.b;
                RectF rectF = xoaVar.s;
                xoaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                gl.e3(xoaVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                npa npaVar = shutterButton.e;
                if (npaVar != null) {
                    final d62 d62Var = (d62) npaVar;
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
                                ksb.y(null, 2131749301, new p31(chatAttachAlertPhotoLayout.e0, d62Var.c), null);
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
                                chatAttachAlertPhotoLayout.w0.a(opa.b);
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
                a0b a0bVar = (a0b) this.b;
                try {
                    zza zzaVar = a0bVar.a;
                    if (zzaVar != null) {
                        zzaVar.g();
                        a0bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 4:
                ((s6b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                long currentTimeMillis = System.currentTimeMillis();
                w6b w6bVar = (w6b) this.b;
                int[][] iArr = w6bVar.f;
                int[][] iArr2 = w6bVar.e;
                long[][] jArr = w6bVar.d;
                long[][] jArr2 = w6bVar.c;
                RandomAccessFile randomAccessFile = w6bVar.r;
                fr5 fr5Var = w6bVar.s;
                if (Math.abs(currentTimeMillis - w6bVar.b) >= 2000) {
                    w6bVar.b = currentTimeMillis;
                    try {
                        fr5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    fr5Var.write(w6bVar.k(jArr2[i2][i4]), 0, 8);
                                    fr5Var.write(w6bVar.k(jArr[i2][i4]), 0, 8);
                                    fr5Var.write(w6bVar.j(iArr2[i2][i4]), 0, 4);
                                    fr5Var.write(w6bVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                fr5Var.write(w6bVar.j(w6bVar.n[i2]), 0, 4);
                                fr5Var.write(w6bVar.k(w6bVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    fr5Var.write(w6bVar.k(jArr2[i5][7]), 0, 8);
                                    fr5Var.write(w6bVar.k(jArr[i5][7]), 0, 8);
                                    fr5Var.write(w6bVar.j(iArr2[i5][7]), 0, 4);
                                    fr5Var.write(w6bVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(fr5Var.a, 0, fr5Var.b);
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
                w7b w7bVar = (w7b) this.b;
                View view = w7bVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                w7bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 7:
                ((ahb) this.b).M0 = false;
                return;
            case 8:
                wbb wbbVar = (wbb) this.b;
                wbbVar.b = false;
                wbbVar.invalidate();
                return;
            case 9:
                ((ThemeEditorView) this.b).a = false;
                try {
                    zsb.k();
                    zsb.n();
                    zsb.p();
                    zsb.j(false, false);
                    xtb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 10:
                c2c c2cVar = (c2c) this.b;
                c2cVar.G.setVisibility(0);
                c2cVar.G.setAlpha(0.0f);
                c2cVar.G.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (b9Var = actionMenuView.K) != null) {
                    b9Var.l();
                    return;
                }
                return;
            case 12:
                sgc sgcVar = (sgc) this.b;
                String str = sgcVar.e2;
                if (str != null) {
                    if (sgcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(sgcVar.a).cancelRequest(sgcVar.m2, true);
                        sgcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    sgcVar.m2 = ConnectionsManager.getInstance(sgcVar.a).sendRequest(tL_contacts_search, new ou9(sgcVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                mkc mkcVar = (mkc) this.b;
                if (mkcVar.d && (t18Var = mkcVar.f) != null && t18Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = mkcVar.a.a;
                    lkc lkcVar = photoViewer.G2;
                    if (lkcVar != null) {
                        j2 = lkcVar.S();
                    }
                    ocb ocbVar = mkcVar.b;
                    if (ocbVar != null && ocbVar.o && !ocbVar.h && !ocbVar.e(ocb.a(j2))) {
                        ocbVar.f();
                    }
                    if (mkcVar.g != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < mkcVar.g.size()) {
                                lcb lcbVar2 = (lcb) mkcVar.g.get(i6);
                                if (j2 >= lcbVar2.a && j2 < lcbVar2.b) {
                                    lcbVar = lcbVar2;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    z3 = (lcbVar == null || TextUtils.isEmpty(lcbVar.c)) ? false : false;
                    if (z3) {
                        if (lcbVar != mkcVar.h || !TextUtils.equals(lcbVar.c, mkcVar.f.getText())) {
                            mkcVar.h = lcbVar;
                            mkcVar.f.setText(lcbVar.c);
                        }
                        mkcVar.f.setSpokenWords(lcbVar.d);
                        mkcVar.f.A(j2);
                    }
                    if (z3 != mkcVar.i) {
                        mkcVar.i = z3;
                        mkcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = mkcVar.f.animate();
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
                    th8 th8Var = photoViewer.i3;
                    if (th8Var != null && th8Var.getVisibility() == 0) {
                        height = gl.S1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    rg8 rg8Var = photoViewer.U1;
                    if (rg8Var != null && photoViewer.a2 != null && rg8Var.getVisibility() == 0 && (fh8Var = photoViewer.R1) != null && fh8Var.getVisibility() == 0) {
                        height = gl.S1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - gl.M(8.0f)) - mkcVar.f.getHeight();
                    if (mkcVar.f.getTranslationY() != M) {
                        mkcVar.f.setTranslationY(M);
                    }
                    mkcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                enc encVar = (enc) this.b;
                encVar.setScrollState(0);
                encVar.s();
                return;
            case 15:
                tnc tncVar = (tnc) this.b;
                if (tncVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + tncVar.g0;
                    tncVar.g0 = f4;
                    tncVar.setAnimationIdicatorProgress(tncVar.b0.getInterpolation(f4));
                    float f5 = tncVar.g0;
                    if (f5 > 1.0f) {
                        tncVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        gl.d3(tncVar.j0);
                        return;
                    }
                    tncVar.K = false;
                    tncVar.setEnabled(true);
                    snc sncVar = tncVar.E;
                    if (sncVar != null) {
                        sncVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                hqc hqcVar = (hqc) this.b;
                ea1 ea1Var = hqcVar.b;
                if (ea1Var != null) {
                    ea1Var.b();
                }
                long c = y91.c();
                boolean a = ea1.a(VoIPService.getSharedInstance());
                if (c != hqcVar.c || a != hqcVar.d) {
                    hqcVar.c = c;
                    hqcVar.d = a;
                    yi8 yi8Var = hqcVar.a;
                    if (yi8Var != null) {
                        yi8Var.e();
                    }
                }
                gl.e3(this, 500L);
                return;
            case 17:
                zvc zvcVar = (zvc) this.b;
                if (zvcVar.a != null && zvcVar.e != null) {
                    zvcVar.d1();
                    if (zvcVar.s) {
                        zvcVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                fwc fwcVar = (fwc) this.b;
                owc owcVar = fwcVar.H;
                if (fwcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (owcVar.a) {
                        long j3 = owcVar.j;
                        if (j3 == 0) {
                            owcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            owcVar.j = nanoTime;
                            if (owcVar.i - owcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = owcVar.d;
                                owcVar.d = nf4.A(owcVar.b, f6, exp, f6);
                                float f7 = owcVar.e;
                                owcVar.e = nf4.A(owcVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (owcVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, owcVar.b - owcVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    fwcVar.L = f2;
                    if (owcVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, owcVar.c - owcVar.e));
                    }
                    float c2 = fwc.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = fwcVar.M;
                    float A = nf4.A(fwcVar.L, f8, 1.0f, f8);
                    fwcVar.M = A;
                    float f9 = fwcVar.N;
                    float A2 = nf4.A(c2, f9, 1.0f, f9);
                    fwcVar.N = A2;
                    float f10 = fwcVar.f0;
                    fwcVar.b((A * f10) + fwcVar.O + fwcVar.e0, (A2 * f10) + fwcVar.P);
                    fwcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                x4d x4dVar = (x4d) this.b;
                z77 z77Var = x4dVar.n;
                if (z77Var != null && x4dVar.getParentActivity() != null && x4dVar.s != null) {
                    fg7.s1(x4d.Y(x4dVar)).P4(6, 0, z77.B0(z77Var.k), 0L, null);
                    gl.e3(x4dVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (a6d.h.remove(this)) {
                    gl.r(this);
                    ((vm1) this.b).run();
                    return;
                }
                return;
            case 21:
                pbd pbdVar = (pbd) this.b;
                y25 y25Var = pbdVar.d;
                Context context = pbdVar.c;
                y25Var.getClass();
                if (!r35.a.getAndSet(true)) {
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
                ((acd) this.b).a();
                return;
            case 23:
                s25 s25Var = ((acd) ((fc9) this.b).b).b;
                s25Var.d(s25Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((ocd) this.b).k.b(new zt2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                qdd qddVar = (qdd) this.b;
                ReentrantLock reentrantLock = qddVar.o;
                reentrantLock.lock();
                try {
                    qddVar.j();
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
                ckd ckdVar = (ckd) this.b;
                synchronized (ckd.i) {
                    if (ckdVar.d()) {
                        ckdVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public woa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public woa(ldd lddVar, dd ddVar) {
        this.a = (byte) 25;
        this.b = ddVar;
    }
}
