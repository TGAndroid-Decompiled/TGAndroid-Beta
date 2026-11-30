package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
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
public final class wn6 implements ao6, mx, xt2, t07, ed, od7, a99, zd3, sy2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, xbb {
    public final byte a;
    public final Object b;
    public final Object c;

    public wn6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final void B(py2 py2Var) {
        z28 z28Var = (z28) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = z28Var.Z[intValue];
        String str = py2Var.d;
        if (intValue == 5) {
            z28Var.s = str;
        } else {
            z28Var.w = str;
        }
        editTextBoldCursor.setText(py2Var.a);
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        ip4 ip4Var = (ip4) this.c;
        sn6 sn6Var = (sn6) obj;
        String str = sn6Var.b;
        if ((!str.equals(ip4Var.t) && !str.equals(bo6.c(ip4Var))) || !sn6Var.c(context, ip4Var, false) || !sn6Var.d(ip4Var)) {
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
            case 2:
                w07 w07Var = (w07) obj3;
                t4c t4cVar = (t4c) obj2;
                qi8 qi8Var = (qi8) obj;
                sp5 sp5Var = t4cVar.H;
                if (!sp5Var.isEmpty()) {
                    s4c c = t4cVar.a().c();
                    mcc n = sp5Var.values().n();
                    while (n.hasNext()) {
                        q4c q4cVar = (q4c) n.next();
                        k4c k4cVar = (k4c) w07Var.d.n.get(q4cVar.a.b);
                        if (k4cVar != null && q4cVar.a.a == k4cVar.a) {
                            c.a(new q4c(k4cVar, q4cVar.b));
                        } else {
                            c.a(q4cVar);
                        }
                    }
                    t4cVar = c.b();
                }
                qi8Var.M(t4cVar);
                return;
            case 3:
                w07 w07Var2 = (w07) obj3;
                Surface surface = (Surface) obj2;
                qi8 qi8Var2 = (qi8) obj;
                ((cz6) w07Var2.a.get()).getClass();
                if (surface == null) {
                    qi8Var2.Q(null);
                    w07Var2.n = null;
                    return;
                }
                u07 u07Var = new u07(surface);
                w07Var2.n = u07Var;
                qi8Var2.Q(u07Var);
                return;
            case 4:
            case 5:
            default:
                kp kpVar = (kp) obj3;
                ((d17) obj).j(kpVar.b, (z07) kpVar.c, (nu6) obj2);
                return;
            case 6:
                by6 by6Var = (by6) obj2;
                qi8 qi8Var3 = (qi8) obj;
                cz6 cz6Var = (cz6) ((w07) obj3).a.get();
                if (cz6Var != null && !cz6Var.i()) {
                    cp5 c2 = cqe.c(Boolean.TRUE);
                    yy6 yy6Var = new yy6(cz6Var, by6Var, false);
                    c2.b(new ut4(c2, yy6Var, (byte) 0), new ye2(cz6Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final a96 apply(Object obj) {
        zx6 zx6Var = (zx6) obj;
        ((cz6) this.b).s((by6) this.c, zx6Var);
        return cqe.c(zx6Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        yt2 yt2Var = (yt2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (yt2Var != null) {
            yt2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(mcb mcbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, pbb pbbVar, ibb ibbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                m88 m88Var = (m88) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = ce7.s1(m88Var.m2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = mcbVar.b;
                ConnectionsManager.getInstance(m88Var.m2).sendRequest(tL_stories_editStory, new au0(m88Var, pbbVar, storyItem, mcbVar, (byte) 14));
                return;
            default:
                h88 h88Var = (h88) obj2;
                ocb ocbVar = (ocb) obj;
                m88 m88Var2 = h88Var.x;
                l88 l88Var = m88Var2.y1;
                TL_stories.StoryItem storyItem2 = l88Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    ce7.s1(m88Var2.m2).O1().r0(m88Var2.l1, m88Var2.f1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = l88Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(m88Var2.m2).sendRequest(togglegroupcallsettings, new zm7(h88Var, ocbVar, (byte) 7));
                        return;
                    }
                    return;
                }
                return;
        }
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
            case 18:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 20:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 23:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 25:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
            default:
                return PeerConnectionFactory.h((VideoSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).i0((Context) this.b, view, i, f, f2);
    }

    @Override
    public final void g(bz8 bz8Var) {
        ((zd3) this.b).g(bz8Var);
        ((zd3) this.c).g(bz8Var);
    }

    @Override
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        t07 t07Var = (t07) this.b;
        switch (b) {
            case 4:
                l07 l07Var = (l07) obj;
                if (cz6Var.i()) {
                    return cqe.c(new tca(-100));
                }
                return xec.h0((a96) t07Var.m(cz6Var, by6Var, i), new ou2(cz6Var, by6Var, l07Var, (byte) 16));
            default:
                r07 r07Var = (r07) obj;
                if (cz6Var.i()) {
                    return cqe.c(new tca(-100));
                }
                return xec.h0((a96) t07Var.m(cz6Var, by6Var, i), new ou2(cz6Var, by6Var, r07Var, (byte) 17));
        }
    }

    @Override
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((v27) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                h88 h88Var = (h88) obj2;
                ab6 ab6Var = ((cfb) obj).B0;
                if (ab6Var != null) {
                    if (!ab6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = ab6Var.f;
                        ConnectionsManager.getInstance(ab6Var.e).sendRequest(discardgroupcall, new xa6(ab6Var, (byte) 2));
                        ab6Var.h();
                        return;
                    }
                    return;
                }
                h88Var.x.u0();
                return;
            case 12:
                z28 z28Var = (z28) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!z28Var.w0) {
                    z28Var.t1.clear();
                }
                z28Var.u1.clear();
                h28 h28Var = z28Var.C1;
                h28Var.d.b1(z28Var.F, z28Var.G, z28Var.H, zArr[0], null, null, h28Var.b);
                z28Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((z28) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(sc6.M0(2131747213, null));
                return;
            case 15:
                ((z28) obj2).t1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            case 16:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.O0();
                return;
        }
    }

    public wn6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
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
            case 17:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 18:
            case 20:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 19:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 21:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
