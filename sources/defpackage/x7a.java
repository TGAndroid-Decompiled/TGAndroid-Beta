package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.VideoSink;
public final class x7a extends ym6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean R;
    public NativeInstance S;
    public final u7a T;
    public boolean U;
    public long V;
    public boolean W;
    public final HashSet X;
    public l9a Y;
    public m9a Z;
    public boolean a0;
    public z21 b0;
    public volatile boolean c0;
    public String d0;
    public VideoSink e0;

    public x7a(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, inputGroupCall, z2);
        this.R = false;
        this.X = new HashSet();
        this.U = z3;
        u7a u7aVar = new u7a(this);
        this.T = u7aVar;
        if (z2) {
            this.V = NativeInstance.createVideoCapturer(u7aVar, z3 ? 1 : 0);
        }
        I();
    }

    public static NativeInstance.SsrcGroup[] J(TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo) {
        if (tL_groupCallParticipantVideo.source_groups.isEmpty()) {
            return null;
        }
        int size = tL_groupCallParticipantVideo.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            l3c l3cVar = tL_groupCallParticipantVideo.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = l3cVar.semantics;
            ssrcGroup.ssrcs = new int[l3cVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = l3cVar.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    @Override
    public final void D(boolean z) {
        if (this.n && this.R != z) {
            this.R = z;
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.setMuteMicrophone(z);
            }
        }
    }

    @Override
    public final void H() {
        if (!this.n) {
            return;
        }
        long j = this.V;
        boolean z = !this.U;
        this.U = z;
        NativeInstance.switchCameraCapturer(j, z);
    }

    public final void I() {
        boolean z;
        CallAudioDevice.setPlayoutUsage(1);
        AudioManager audioManager = (AudioManager) this.d.getSystemService("audio");
        if (this.h) {
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else if (this.n) {
            audioManager.setMode(3);
            if (audioManager.requestAudioFocus(this, 0, 2) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.W = z;
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            audioManager.setBluetoothScoOn(false);
            voipAudioManager.setSpeakerphoneOn(true);
        }
    }

    public final void K(NativeInstance.SsrcGroup[] ssrcGroupArr) {
        int length;
        int i = 0;
        while (true) {
            if (ssrcGroupArr == null) {
                length = 0;
            } else {
                length = ssrcGroupArr.length;
            }
            if (i >= length) {
                break;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    this.X.add(Integer.valueOf(iArr[i2]));
                    i2++;
                }
            }
            i++;
        }
        if (!this.w) {
            a();
        }
    }

    public final void L(VideoSink videoSink) {
        if (this.e0 == videoSink) {
            return;
        }
        this.e0 = videoSink;
        this.T.setTarget(videoSink);
    }

    public final void M() {
        mre mreVar;
        z21 z21Var = this.b0;
        if (z21Var != null) {
            z21Var.k();
            this.b0 = null;
        }
        this.c0 = false;
        if (this.S != null) {
            jv3 jv3Var = Utilities.e;
            NativeInstance nativeInstance = this.S;
            Objects.requireNonNull(nativeInstance);
            jv3Var.b(new q7a(nativeInstance, (byte) 0));
            this.X.clear();
            this.S = null;
        }
        l9a l9aVar = this.Y;
        if (l9aVar != null) {
            m9a m9aVar = this.Z;
            if (m9aVar != null) {
                mreVar = new mre(m9aVar, (byte) 3);
            } else {
                mreVar = null;
            }
            if (!l9aVar.b.post(new d9a(l9aVar, mreVar, (byte) 1)) && mreVar != null) {
                mreVar.run();
            }
            this.Y = null;
            this.Z = null;
        }
        this.a0 = false;
    }

    public final void N() {
        if (this.b0 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = this.d0;
        if (str != null) {
            arrayList.add(new n21(str, 2));
        }
        z21 z21Var = this.b0;
        z21Var.getClass();
        z21Var.b.post(new y20(z21Var, new ArrayList(arrayList), (byte) 28));
    }

    @Override
    public final void a() {
        l9a l9aVar = this.Y;
        if (l9aVar != null) {
            l9aVar.b.post(new gv(l9aVar, this.K, (byte) 6));
        }
        if (this.S != null) {
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                this.S.setVolume(((Integer) it.next()).intValue(), this.K);
            }
        }
    }

    @Override
    public final boolean b() {
        TLRPC.GroupCall groupCall;
        if (!this.w && !this.n && this.r && ym6.Q == null && (groupCall = this.s) != null && !groupCall.rtmp_stream && groupCall.creator) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        if (this.S != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void d() {
        L(null);
    }

    @Override
    public final void f() {
        if (this.n) {
            return;
        }
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        o3h.b(strArr, strArr, new rx9(this, (byte) 2));
    }

    @Override
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(lre.d("live_" + this.f.id), 0L, false, pxa.E0, new t7a(this), new jv9((byte) 8), new t7a(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.S = makeGroup;
        makeGroup.setBroadcastStateCallback(new r7a(this, makeGroup));
        this.S.setOnStateUpdatedListener(new v7a(this));
        this.S.resetGroupInstance(false, false);
    }

    @Override
    public final boolean r() {
        if (this.n && this.R) {
            return true;
        }
        return false;
    }

    @Override
    public final void t() {
        if (this.n) {
            this.T.setTarget(null);
            NativeInstance.destroyVideoCapturer(this.V);
        }
        M();
        if (this.W) {
            ((AudioManager) this.d.getSystemService("audio")).abandonAudioFocus(this);
            this.W = false;
        }
        if (this.n) {
            VoipAudioManager.get().setSpeakerphoneOn(false);
        }
    }

    @Override
    public final void u() {
        if (this.c0) {
            this.c0 = false;
            z21 z21Var = this.b0;
            if (z21Var != null) {
                Handler handler = z21Var.b;
                q21 q21Var = z21Var.d;
                Objects.requireNonNull(q21Var);
                handler.post(new z11(q21Var, (byte) 7));
            }
        }
    }

    @Override
    public final void x() {
        M();
        n();
    }

    @Override
    public final void y(l2c l2cVar, boolean z) {
        if (l2cVar != null && !l2cVar.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.setJoinResponsePayload(l2cVar.data);
            }
        } else {
            NativeInstance nativeInstance2 = this.S;
            if (nativeInstance2 != null) {
                nativeInstance2.prepareForStream(z);
            }
        }
        if (this.n) {
            this.S.setMuteMicrophone(this.R);
            this.S.activateVideoCapturer(this.V);
            this.S.setupOutgoingVideoCreated(this.V);
        } else if (z) {
            an.h3(new s7a(this, (byte) 0));
        } else if (!this.c0) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.y;
            if (groupCallParticipant == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.call = this.f;
                tLMethod.limit = 10;
                ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new lk5(this, (byte) 29));
                return;
            }
            TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.video;
            if (tL_groupCallParticipantVideo != null) {
                NativeInstance nativeInstance3 = this.S;
                String str = tL_groupCallParticipantVideo.endpoint;
                NativeInstance.SsrcGroup[] J = J(tL_groupCallParticipantVideo);
                K(J);
                nativeInstance3.addIncomingVideoOutput(2, str, J, this.T, dm3.n(this.y.peer));
                an.h3(new wy9(this, this.y.video.endpoint, (byte) 16));
                return;
            }
            an.h3(new s7a(this, (byte) 1));
        }
    }

    @Override
    public final void z(boolean z) {
        l9a l9aVar = this.Y;
        if (l9aVar != null) {
            l9aVar.k(z);
        }
        z21 z21Var = this.b0;
        if (z21Var != null) {
            z21Var.b.post(new lfe((byte) 6, z21Var, z));
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
    }
}
