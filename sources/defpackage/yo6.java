package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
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
import org.webrtc.VideoSource;
public final class yo6 implements vd, e4c, ru6, ky, cw2, z67, bk7, qh9, jg3, x03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        is4 is4Var = (is4) this.c;
        ku6 ku6Var = (ku6) obj;
        String str = ku6Var.b;
        if ((!str.equals(is4Var.t) && !str.equals(su6.c(is4Var))) || !ku6Var.c(context, is4Var, false) || !ku6Var.d(is4Var)) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                c77 c77Var = (c77) obj3;
                bfc bfcVar = (bfc) obj2;
                br8 br8Var = (br8) obj;
                pv5 pv5Var = bfcVar.H;
                if (!pv5Var.isEmpty()) {
                    afc c = bfcVar.a().c();
                    xmc n = pv5Var.values().n();
                    while (n.hasNext()) {
                        yec yecVar = (yec) n.next();
                        sec secVar = (sec) c77Var.d.n.get(yecVar.a.b);
                        if (secVar != null && yecVar.a.a == secVar.a) {
                            c.a(new yec(secVar, yecVar.b));
                        } else {
                            c.a(yecVar);
                        }
                    }
                    bfcVar = c.b();
                }
                br8Var.M(bfcVar);
                return;
            case 5:
                c77 c77Var2 = (c77) obj3;
                Surface surface = (Surface) obj2;
                br8 br8Var2 = (br8) obj;
                ((i57) c77Var2.a.get()).getClass();
                if (surface == null) {
                    br8Var2.Q(null);
                    c77Var2.n = null;
                    return;
                }
                a77 a77Var = new a77(surface);
                c77Var2.n = a77Var;
                br8Var2.Q(a77Var);
                return;
            case 6:
            case 7:
            default:
                kq kqVar = (kq) obj3;
                ((j77) obj).j(kqVar.b, (f77) kqVar.c, (t07) obj2);
                return;
            case 8:
                g47 g47Var = (g47) obj2;
                br8 br8Var3 = (br8) obj;
                i57 i57Var = (i57) ((c77) obj3).a.get();
                if (i57Var != null && !i57Var.i()) {
                    zu5 c2 = v1f.c(Boolean.TRUE);
                    e57 e57Var = new e57(i57Var, g47Var, false);
                    c2.b(new dx4(c2, e57Var, (byte) 0), new wg2(i57Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final cf6 apply(Object obj) {
        e47 e47Var = (e47) obj;
        ((i57) this.b).s((g47) this.c, e47Var);
        return v1f.c(e47Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        dw2 dw2Var = (dw2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (dw2Var != null) {
            dw2Var.accept(user);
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
            case 21:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 23:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 26:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 28:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
            default:
                return PeerConnectionFactory.h((VideoSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).k0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final void g(x79 x79Var) {
        ((jg3) this.b).g(x79Var);
        ((jg3) this.c).g(x79Var);
    }

    @Override
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        z67 z67Var = (z67) this.b;
        switch (b) {
            case 6:
                o67 o67Var = (o67) obj;
                if (i57Var.i()) {
                    return v1f.c(new mla(-100));
                }
                return spc.h0((cf6) z67Var.m(i57Var, g47Var, i), new tw2(i57Var, g47Var, o67Var, (byte) 16));
            default:
                x67 x67Var = (x67) obj;
                if (i57Var.i()) {
                    return v1f.c(new mla(-100));
                }
                return spc.h0((cf6) z67Var.m(i57Var, g47Var, i), new tw2(i57Var, g47Var, x67Var, (byte) 17));
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                nu6 nu6Var = (nu6) obj2;
                nu6Var.T.set(nu6Var.A((fn4) obj, nu6Var.N, 0));
                return;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                return;
        }
    }

    @Override
    public final void t(u03 u03Var) {
        jb8 jb8Var = (jb8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = jb8Var.Z[intValue];
        String str = u03Var.d;
        if (intValue == 5) {
            jb8Var.s = str;
        } else {
            jb8Var.w = str;
        }
        editTextBoldCursor.setText(u03Var.a);
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj;
                ((bp6) obj2).V = activity.shouldShowRequestPermissionRationale(xwa.c());
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", xwa.c())).toArray(new String[0]), 241);
                return;
            case 10:
                ((boolean[]) obj)[0] = true;
                ((b97) obj2).Q();
                return;
            case 13:
                ((d38) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 15:
                jb8 jb8Var = (jb8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!jb8Var.w0) {
                    jb8Var.t1.clear();
                }
                jb8Var.u1.clear();
                qa8 qa8Var = jb8Var.C1;
                qa8Var.d.d1(jb8Var.F, jb8Var.G, jb8Var.H, zArr[0], null, null, qa8Var.b);
                jb8Var.finishFragment();
                return;
            case 16:
                int[] iArr = ((jb8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(wi6.M0(2131747087, null));
                return;
            case 18:
                ((jb8) obj2).v1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            default:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.Q0();
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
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
            case 20:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 21:
            case 23:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 22:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 24:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
