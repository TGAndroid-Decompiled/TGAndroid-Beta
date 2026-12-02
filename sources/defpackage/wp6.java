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
public final class wp6 implements aq6, lx, ru2, s27, ed, rf7, jb9, xe3, nz2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, heb {
    public final byte a;
    public final Object b;
    public final Object c;

    public wp6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        jq4 jq4Var = (jq4) this.c;
        sp6 sp6Var = (sp6) obj;
        String str = sp6Var.b;
        if ((!str.equals(jq4Var.t) && !str.equals(bq6.c(jq4Var))) || !sp6Var.c(context, jq4Var, false) || !sp6Var.d(jq4Var)) {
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
                v27 v27Var = (v27) obj3;
                h7c h7cVar = (h7c) obj2;
                el8 el8Var = (el8) obj;
                sr5 sr5Var = h7cVar.H;
                if (!sr5Var.isEmpty()) {
                    g7c c = h7cVar.a().c();
                    afc n = sr5Var.values().n();
                    while (n.hasNext()) {
                        e7c e7cVar = (e7c) n.next();
                        y6c y6cVar = (y6c) v27Var.d.n.get(e7cVar.a.b);
                        if (y6cVar != null && e7cVar.a.a == y6cVar.a) {
                            c.a(new e7c(y6cVar, e7cVar.b));
                        } else {
                            c.a(e7cVar);
                        }
                    }
                    h7cVar = c.b();
                }
                el8Var.M(h7cVar);
                return;
            case 3:
                v27 v27Var2 = (v27) obj3;
                Surface surface = (Surface) obj2;
                el8 el8Var2 = (el8) obj;
                ((b17) v27Var2.a.get()).getClass();
                if (surface == null) {
                    el8Var2.Q(null);
                    v27Var2.n = null;
                    return;
                }
                t27 t27Var = new t27(surface);
                v27Var2.n = t27Var;
                el8Var2.Q(t27Var);
                return;
            case 4:
            case 5:
            default:
                jp jpVar = (jp) obj3;
                ((c37) obj).j(jpVar.b, (y27) jpVar.c, (mw6) obj2);
                return;
            case 6:
                a07 a07Var = (a07) obj2;
                el8 el8Var3 = (el8) obj;
                b17 b17Var = (b17) ((v27) obj3).a.get();
                if (b17Var != null && !b17Var.i()) {
                    cr5 c2 = fte.c(Boolean.TRUE);
                    x07 x07Var = new x07(b17Var, a07Var, false);
                    c2.b(new vu4(c2, x07Var, (byte) 0), new sf2(b17Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final bb6 apply(Object obj) {
        yz6 yz6Var = (yz6) obj;
        ((b17) this.b).s((a07) this.c, yz6Var);
        return fte.c(yz6Var);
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
    public final void c(xeb xebVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, pdb pdbVar, pbb pbbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                ya8 ya8Var = (ya8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = fg7.s1(ya8Var.s2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = xebVar.b;
                ConnectionsManager.getInstance(ya8Var.s2).sendRequest(tL_stories_editStory, new mu0(ya8Var, pdbVar, storyItem, xebVar, (byte) 14));
                return;
            default:
                sa8 sa8Var = (sa8) obj2;
                zeb zebVar = (zeb) obj;
                ya8 ya8Var2 = sa8Var.x;
                xa8 xa8Var = ya8Var2.E1;
                TL_stories.StoryItem storyItem2 = xa8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    fg7.s1(ya8Var2.s2).O1().r0(ya8Var2.r1, ya8Var2.l1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = xa8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(ya8Var2.s2).sendRequest(togglegroupcallsettings, new bp7(sa8Var, zebVar, (byte) 7));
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
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).k0((Context) this.b, view, i, f, f2);
    }

    @Override
    public final void i(o19 o19Var) {
        ((xe3) this.b).i(o19Var);
        ((xe3) this.c).i(o19Var);
    }

    @Override
    public final void l(kz2 kz2Var) {
        l58 l58Var = (l58) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = l58Var.Z[intValue];
        String str = kz2Var.d;
        if (intValue == 5) {
            l58Var.s = str;
        } else {
            l58Var.w = str;
        }
        editTextBoldCursor.setText(kz2Var.a);
    }

    @Override
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        s27 s27Var = (s27) this.b;
        switch (b) {
            case 4:
                h27 h27Var = (h27) obj;
                if (b17Var.i()) {
                    return fte.c(new efa(-100));
                }
                return mhc.h0((bb6) s27Var.m(b17Var, a07Var, i), new iv2(b17Var, a07Var, h27Var, (byte) 16));
            default:
                q27 q27Var = (q27) obj;
                if (b17Var.i()) {
                    return fte.c(new efa(-100));
                }
                return mhc.h0((bb6) s27Var.m(b17Var, a07Var, i), new iv2(b17Var, a07Var, q27Var, (byte) 17));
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
                ((v47) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                sa8 sa8Var = (sa8) obj2;
                cd6 cd6Var = ((ohb) obj).B0;
                if (cd6Var != null) {
                    if (!cd6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = cd6Var.f;
                        ConnectionsManager.getInstance(cd6Var.e).sendRequest(discardgroupcall, new zc6(cd6Var, (byte) 2));
                        cd6Var.h();
                        return;
                    }
                    return;
                }
                sa8Var.x.u0();
                return;
            case 12:
                l58 l58Var = (l58) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!l58Var.w0) {
                    l58Var.t1.clear();
                }
                l58Var.u1.clear();
                s48 s48Var = l58Var.C1;
                s48Var.d.c1(l58Var.F, l58Var.G, l58Var.H, zArr[0], null, null, s48Var.b);
                l58Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((l58) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(ue6.M0(2131747208, null));
                return;
            case 15:
                ((l58) obj2).u1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            case 16:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.P0();
                return;
        }
    }

    @Override
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    public wp6(Object obj, Object obj2, byte b) {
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
