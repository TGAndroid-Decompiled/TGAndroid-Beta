package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_auth_initFirebasePnvLogin;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AudioSource;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
public final class wu6 implements we, OnCompleteListener, bcc, pz, ny2, zc7, bq7, jo9, fk3, h33, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public wu6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                cd7 cd7Var = (cd7) obj3;
                anc ancVar = (anc) obj2;
                px8 px8Var = (px8) obj;
                f16 f16Var = ancVar.H;
                if (!f16Var.isEmpty()) {
                    zmc c = ancVar.a().c();
                    fvc n = f16Var.values().n();
                    while (n.hasNext()) {
                        xmc xmcVar = (xmc) n.next();
                        rmc rmcVar = (rmc) cd7Var.d.n.get(xmcVar.a.b);
                        if (rmcVar != null && xmcVar.a.a == rmcVar.a) {
                            c.a(new xmc(rmcVar, xmcVar.b));
                        } else {
                            c.a(xmcVar);
                        }
                    }
                    ancVar = c.b();
                }
                px8Var.M(ancVar);
                return;
            case 6:
                cd7 cd7Var2 = (cd7) obj3;
                Surface surface = (Surface) obj2;
                px8 px8Var2 = (px8) obj;
                ((ib7) cd7Var2.a.get()).getClass();
                if (surface == null) {
                    px8Var2.Q(null);
                    cd7Var2.n = null;
                    return;
                }
                ad7 ad7Var = new ad7(surface);
                cd7Var2.n = ad7Var;
                px8Var2.Q(ad7Var);
                return;
            case 7:
            case 8:
            default:
                lr lrVar = (lr) obj3;
                ((jd7) obj).i(lrVar.b, (fd7) lrVar.c, (w67) obj2);
                return;
            case 9:
                ha7 ha7Var = (ha7) obj2;
                px8 px8Var3 = (px8) obj;
                ib7 ib7Var = (ib7) ((cd7) obj3).a.get();
                if (ib7Var != null && !ib7Var.i()) {
                    q06 c2 = ybf.c(Boolean.TRUE);
                    eb7 eb7Var = new eb7(ib7Var, ha7Var, false);
                    c2.b(new f25(c2, eb7Var, (byte) 0), new dj2(ib7Var, (byte) 2));
                    return;
                }
                return;
        }
    }

    @Override
    public final dl6 apply(Object obj) {
        fa7 fa7Var = (fa7) obj;
        ((ib7) this.b).s((ha7) this.c, fa7Var);
        return ybf.c(fa7Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        oy2 oy2Var = (oy2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (oy2Var != null) {
            oy2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 24:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 27:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            default:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).r0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final void k(ne9 ne9Var) {
        ((fk3) this.b).k(ne9Var);
        ((fk3) this.c).k(ne9Var);
    }

    @Override
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        zc7 zc7Var = (zc7) this.b;
        switch (b) {
            case 7:
                oc7 oc7Var = (oc7) obj;
                if (ib7Var.i()) {
                    return ybf.c(new cta(-100));
                }
                return ayc.m0((dl6) zc7Var.n(ib7Var, ha7Var, i), new ez2(ib7Var, ha7Var, oc7Var, (byte) 16));
            default:
                xc7 xc7Var = (xc7) obj;
                if (ib7Var.i()) {
                    return ybf.c(new cta(-100));
                }
                return ayc.m0((dl6) zc7Var.n(ib7Var, ha7Var, i), new ez2(ib7Var, ha7Var, xc7Var, (byte) 17));
        }
    }

    @Override
    public final void n0(e33 e33Var) {
        wh8 wh8Var = (wh8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = wh8Var.c0[intValue];
        String str = e33Var.d;
        if (intValue == 5) {
            wh8Var.s = str;
        } else {
            wh8Var.w = str;
        }
        editTextBoldCursor.setText(e33Var.a);
    }

    @Override
    public final void onComplete(Task task) {
        dv6 dv6Var = (dv6) this.b;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
        ef efVar = dv6Var.h0;
        if (efVar != null) {
            efVar.dismiss();
            dv6Var.h0 = null;
        }
        if (dv6Var.g0 == cancellationTokenSource) {
            dv6Var.g0 = null;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                r07 r07Var = (r07) obj2;
                r07Var.W.set(r07Var.A((aj4) obj, r07Var.Q, 0));
                return;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dv6 dv6Var = (dv6) obj2;
                ((boolean[]) obj)[0] = true;
                if (dv6Var.o()) {
                    oc ocVar = new oc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    dv6Var.g0 = cancellationTokenSource;
                    Context context = dv6Var.getContext();
                    int A1 = ev6.A1(dv6Var.m0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    kt6 kt6Var = new kt6(dv6Var, cancellationTokenSource, (byte) 8);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    j73 j73Var = new j73(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ay3(runnableArr, (byte) 24));
                    TLMethod_auth_initFirebasePnvLogin tLMethod_auth_initFirebasePnvLogin = new TLMethod_auth_initFirebasePnvLogin();
                    tLMethod_auth_initFirebasePnvLogin.api_id = g41.d;
                    tLMethod_auth_initFirebasePnvLogin.api_hash = g41.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i2 = 0; i2 < 4; i2++) {
                        hwc h = hwc.h(i2);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    tLMethod_auth_initFirebasePnvLogin.except_ids = arrayList;
                    runnableArr[0] = new yx2(A1, ConnectionsManager.getInstance(A1).sendRequestTyped(tLMethod_auth_initFirebasePnvLogin, new oc((byte) 0), new zr4(token, taskCompletionSource, runnableArr, j73Var, context, kt6Var, A1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(ocVar, new wu6(dv6Var, cancellationTokenSource, (byte) 1)).addOnSuccessListener(ocVar, new zu6(dv6Var)).addOnFailureListener(ocVar, new zu6(dv6Var));
                    return;
                }
                return;
            case 2:
                Activity activity = (Activity) obj;
                ((dv6) obj2).b0 = activity.shouldShowRequestPermissionRationale(p4b.c());
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", p4b.c())).toArray(new String[0]), 241);
                return;
            case 11:
                ((boolean[]) obj)[0] = true;
                ((cf7) obj2).Q();
                return;
            case 14:
                ((q98) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 16:
                wh8 wh8Var = (wh8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!wh8Var.z0) {
                    wh8Var.w1.clear();
                }
                wh8Var.x1.clear();
                dh8 dh8Var = wh8Var.F1;
                dh8Var.d.k1(wh8Var.I, wh8Var.J, wh8Var.K, zArr[0], null, null, dh8Var.b);
                wh8Var.finishFragment();
                return;
            case 17:
                int[] iArr = ((wh8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(xo6.M0(2131747056, null));
                return;
            case 19:
                ((wh8) obj2).C1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            default:
                p pVar = (p) obj2;
                pVar.f0 = true;
                pVar.e0.email_unconfirmed_pattern = (String) obj;
                pVar.X0();
                return;
        }
    }

    @Override
    public final Object call() {
        Boolean lambda$removeTrack$27;
        Boolean lambda$setConfiguration$12;
        Boolean lambda$removeIceCandidates$15;
        Boolean lambda$addIceCandidate$13;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 21:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 22:
            case 24:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 23:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 25:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
