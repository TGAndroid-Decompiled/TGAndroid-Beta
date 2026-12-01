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
public final class xp6 implements bq6, lx, ru2, t27, ed, rf7, ib9, xe3, nz2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, geb {
    public final byte a;
    public final Object b;
    public final Object c;

    public xp6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        kq4 kq4Var = (kq4) this.c;
        tp6 tp6Var = (tp6) obj;
        String str = tp6Var.b;
        if ((!str.equals(kq4Var.t) && !str.equals(cq6.c(kq4Var))) || !tp6Var.c(context, kq4Var, false) || !tp6Var.d(kq4Var)) {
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
                w27 w27Var = (w27) obj3;
                f7c f7cVar = (f7c) obj2;
                cl8 cl8Var = (cl8) obj;
                tr5 tr5Var = f7cVar.H;
                if (!tr5Var.isEmpty()) {
                    e7c c = f7cVar.a().c();
                    yec n = tr5Var.values().n();
                    while (n.hasNext()) {
                        c7c c7cVar = (c7c) n.next();
                        w6c w6cVar = (w6c) w27Var.d.n.get(c7cVar.a.b);
                        if (w6cVar != null && c7cVar.a.a == w6cVar.a) {
                            c.a(new c7c(w6cVar, c7cVar.b));
                        } else {
                            c.a(c7cVar);
                        }
                    }
                    f7cVar = c.b();
                }
                cl8Var.M(f7cVar);
                return;
            case 3:
                w27 w27Var2 = (w27) obj3;
                Surface surface = (Surface) obj2;
                cl8 cl8Var2 = (cl8) obj;
                ((c17) w27Var2.a.get()).getClass();
                if (surface == null) {
                    cl8Var2.Q(null);
                    w27Var2.n = null;
                    return;
                }
                u27 u27Var = new u27(surface);
                w27Var2.n = u27Var;
                cl8Var2.Q(u27Var);
                return;
            case 4:
            case 5:
            default:
                jp jpVar = (jp) obj3;
                ((d37) obj).j(jpVar.b, (z27) jpVar.c, (nw6) obj2);
                return;
            case 6:
                b07 b07Var = (b07) obj2;
                cl8 cl8Var3 = (cl8) obj;
                c17 c17Var = (c17) ((w27) obj3).a.get();
                if (c17Var != null && !c17Var.i()) {
                    dr5 c2 = ete.c(Boolean.TRUE);
                    y07 y07Var = new y07(c17Var, b07Var, false);
                    c2.b(new wu4(c2, y07Var, (byte) 0), new sf2(c17Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final bb6 apply(Object obj) {
        zz6 zz6Var = (zz6) obj;
        ((c17) this.b).s((b07) this.c, zz6Var);
        return ete.c(zz6Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        su2 su2Var = (su2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (su2Var != null) {
            su2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(web webVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, sdb sdbVar, ubb ubbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                xa8 xa8Var = (xa8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = fg7.s1(xa8Var.s2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = webVar.b;
                ConnectionsManager.getInstance(xa8Var.s2).sendRequest(tL_stories_editStory, new mu0(xa8Var, sdbVar, storyItem, webVar, (byte) 14));
                return;
            default:
                ra8 ra8Var = (ra8) obj2;
                yeb yebVar = (yeb) obj;
                xa8 xa8Var2 = ra8Var.x;
                wa8 wa8Var = xa8Var2.E1;
                TL_stories.StoryItem storyItem2 = wa8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    fg7.s1(xa8Var2.s2).O1().r0(xa8Var2.r1, xa8Var2.l1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = wa8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(xa8Var2.s2).sendRequest(togglegroupcallsettings, new bp7(ra8Var, yebVar, (byte) 7));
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
    public final void f(n19 n19Var) {
        ((xe3) this.b).f(n19Var);
        ((xe3) this.c).f(n19Var);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).j0((Context) this.b, view, i, f, f2);
    }

    @Override
    public final void l(kz2 kz2Var) {
        j58 j58Var = (j58) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = j58Var.Z[intValue];
        String str = kz2Var.d;
        if (intValue == 5) {
            j58Var.s = str;
        } else {
            j58Var.w = str;
        }
        editTextBoldCursor.setText(kz2Var.a);
    }

    @Override
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        t27 t27Var = (t27) this.b;
        switch (b) {
            case 4:
                i27 i27Var = (i27) obj;
                if (c17Var.i()) {
                    return ete.c(new dfa(-100));
                }
                return jhc.h0((bb6) t27Var.n(c17Var, b07Var, i), new iv2(c17Var, b07Var, i27Var, (byte) 16));
            default:
                r27 r27Var = (r27) obj;
                if (c17Var.i()) {
                    return ete.c(new dfa(-100));
                }
                return jhc.h0((bb6) t27Var.n(c17Var, b07Var, i), new iv2(c17Var, b07Var, r27Var, (byte) 17));
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((w47) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                ra8 ra8Var = (ra8) obj2;
                dd6 dd6Var = ((nhb) obj).B0;
                if (dd6Var != null) {
                    if (!dd6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = dd6Var.f;
                        ConnectionsManager.getInstance(dd6Var.e).sendRequest(discardgroupcall, new ad6(dd6Var, (byte) 2));
                        dd6Var.h();
                        return;
                    }
                    return;
                }
                ra8Var.x.u0();
                return;
            case 12:
                j58 j58Var = (j58) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!j58Var.w0) {
                    j58Var.t1.clear();
                }
                j58Var.u1.clear();
                r48 r48Var = j58Var.C1;
                r48Var.d.b1(j58Var.F, j58Var.G, j58Var.H, zArr[0], null, null, r48Var.b);
                j58Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((j58) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(ve6.M0(2131747213, null));
                return;
            case 15:
                ((j58) obj2).t1((TLRPC.TL_auth_passwordRecovery) obj);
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
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    public xp6(Object obj, Object obj2, byte b) {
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
    public final void H(View view, float f, float f2) {
    }
}
