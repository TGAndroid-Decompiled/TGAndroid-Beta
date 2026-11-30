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
public final class yo6 implements cp6, mx, xt2, u17, fd, qe7, ga9, ce3, uy2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, ddb {
    public final byte a;
    public final Object b;
    public final Object c;

    public yo6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        np4 np4Var = (np4) this.c;
        uo6 uo6Var = (uo6) obj;
        String str = uo6Var.b;
        if ((!str.equals(np4Var.t) && !str.equals(dp6.c(np4Var))) || !uo6Var.c(context, np4Var, false) || !uo6Var.d(np4Var)) {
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
                x17 x17Var = (x17) obj3;
                a6c a6cVar = (a6c) obj2;
                yj8 yj8Var = (yj8) obj;
                wq5 wq5Var = a6cVar.H;
                if (!wq5Var.isEmpty()) {
                    z5c c = a6cVar.a().c();
                    tdc n = wq5Var.values().n();
                    while (n.hasNext()) {
                        x5c x5cVar = (x5c) n.next();
                        r5c r5cVar = (r5c) x17Var.d.n.get(x5cVar.a.b);
                        if (r5cVar != null && x5cVar.a.a == r5cVar.a) {
                            c.a(new x5c(r5cVar, x5cVar.b));
                        } else {
                            c.a(x5cVar);
                        }
                    }
                    a6cVar = c.b();
                }
                yj8Var.M(a6cVar);
                return;
            case 3:
                x17 x17Var2 = (x17) obj3;
                Surface surface = (Surface) obj2;
                yj8 yj8Var2 = (yj8) obj;
                ((d07) x17Var2.a.get()).getClass();
                if (surface == null) {
                    yj8Var2.Q(null);
                    x17Var2.n = null;
                    return;
                }
                v17 v17Var = new v17(surface);
                x17Var2.n = v17Var;
                yj8Var2.Q(v17Var);
                return;
            case 4:
            case 5:
            default:
                kp kpVar = (kp) obj3;
                ((e27) obj).j(kpVar.b, (a27) kpVar.c, (pv6) obj2);
                return;
            case 6:
                cz6 cz6Var = (cz6) obj2;
                yj8 yj8Var3 = (yj8) obj;
                d07 d07Var = (d07) ((x17) obj3).a.get();
                if (d07Var != null && !d07Var.i()) {
                    gq5 c2 = zre.c(Boolean.TRUE);
                    zz6 zz6Var = new zz6(d07Var, cz6Var, false);
                    c2.b(new zt4(c2, zz6Var, (byte) 0), new ze2(d07Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final da6 apply(Object obj) {
        az6 az6Var = (az6) obj;
        ((d07) this.b).s((cz6) this.c, az6Var);
        return zre.c(az6Var);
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
    public final void c(sdb sdbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, pcb pcbVar, qbb qbbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                t98 t98Var = (t98) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = ef7.s1(t98Var.s2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = sdbVar.b;
                ConnectionsManager.getInstance(t98Var.s2).sendRequest(tL_stories_editStory, new au0(t98Var, pcbVar, storyItem, sdbVar, (byte) 14));
                return;
            default:
                o98 o98Var = (o98) obj2;
                udb udbVar = (udb) obj;
                t98 t98Var2 = o98Var.x;
                s98 s98Var = t98Var2.E1;
                TL_stories.StoryItem storyItem2 = s98Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    ef7.s1(t98Var2.s2).O1().r0(t98Var2.r1, t98Var2.l1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = s98Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(t98Var2.s2).sendRequest(togglegroupcallsettings, new bo7(o98Var, udbVar, (byte) 7));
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
    public final void h(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).j0((Context) this.b, view, i, f, f2);
    }

    @Override
    public final void i(k09 k09Var) {
        ((ce3) this.b).i(k09Var);
        ((ce3) this.c).i(k09Var);
    }

    @Override
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        u17 u17Var = (u17) this.b;
        switch (b) {
            case 4:
                j17 j17Var = (j17) obj;
                if (d07Var.i()) {
                    return zre.c(new zda(-100));
                }
                return egc.h0((da6) u17Var.l(d07Var, cz6Var, i), new pu2(d07Var, cz6Var, j17Var, (byte) 16));
            default:
                s17 s17Var = (s17) obj;
                if (d07Var.i()) {
                    return zre.c(new zda(-100));
                }
                return egc.h0((da6) u17Var.l(d07Var, cz6Var, i), new pu2(d07Var, cz6Var, s17Var, (byte) 17));
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((x37) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                o98 o98Var = (o98) obj2;
                fc6 fc6Var = ((jgb) obj).B0;
                if (fc6Var != null) {
                    if (!fc6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = fc6Var.f;
                        ConnectionsManager.getInstance(fc6Var.e).sendRequest(discardgroupcall, new cc6(fc6Var, (byte) 2));
                        fc6Var.h();
                        return;
                    }
                    return;
                }
                o98Var.x.u0();
                return;
            case 12:
                g48 g48Var = (g48) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!g48Var.w0) {
                    g48Var.t1.clear();
                }
                g48Var.u1.clear();
                o38 o38Var = g48Var.C1;
                o38Var.d.b1(g48Var.F, g48Var.G, g48Var.H, zArr[0], null, null, o38Var.b);
                g48Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((g48) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(xd6.M0(2131747213, null));
                return;
            case 15:
                ((g48) obj2).t1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            case 16:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.O0();
                return;
        }
    }

    @Override
    public final void v(ry2 ry2Var) {
        g48 g48Var = (g48) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = g48Var.Z[intValue];
        String str = ry2Var.d;
        if (intValue == 5) {
            g48Var.s = str;
        } else {
            g48Var.w = str;
        }
        editTextBoldCursor.setText(ry2Var.a);
    }

    public yo6(Object obj, Object obj2, byte b) {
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
    public final void m(View view, float f, float f2) {
    }
}
