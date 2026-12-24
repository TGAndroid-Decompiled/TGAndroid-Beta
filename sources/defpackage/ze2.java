package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_phone_editGroupCallTitle;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;
import org.telegram.tlgen.TLMethod_phone_toggleGroupCallRecord;
public final class ze2 {
    public static int R;
    public af2 A;
    public boolean B;
    public k5 C;
    public boolean E;
    public int F;
    public long I;
    public TLRPC.Peer J;
    public Runnable M;
    public long N;
    public boolean O;
    public boolean a;
    public TLRPC.GroupCall b;
    public long c;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public af2 z;
    public kp6 d = new kp6();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final HashSet n = new HashSet();
    public final ArrayList o = new ArrayList();
    public final SparseArray p = new SparseArray();
    public final SparseArray q = new SparseArray();
    public final SparseArray r = new SparseArray();
    public final te2 D = new te2(this, (byte) 1);
    public final HashSet G = new HashSet();
    public final ArrayList H = new ArrayList();
    public final HashSet K = new HashSet();
    public final HashSet L = new HashSet();
    public final kp6 P = new kp6();
    public final xe2 Q = new xe2(this);

    public static boolean E(TLRPC.GroupCallParticipant groupCallParticipant, boolean z, ze2 ze2Var) {
        VoIPService sharedInstance;
        af2 af2Var;
        if (groupCallParticipant == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return false;
        }
        if (groupCallParticipant.self) {
            if (sharedInstance.getVideoState(z) != 2) {
                return false;
            }
            return true;
        }
        af2 af2Var2 = ze2Var.A;
        if ((af2Var2 != null && af2Var2.a == groupCallParticipant) || (((af2Var = ze2Var.z) != null && af2Var.a == groupCallParticipant) || ze2Var.d.f(fc7.F1(groupCallParticipant.peer)) != null)) {
            if (z) {
                if (groupCallParticipant.presentation == null) {
                    return false;
                }
                return true;
            } else if (groupCallParticipant.video != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo, TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2) {
        if (tL_groupCallParticipantVideo == null) {
            if (tL_groupCallParticipantVideo2 != null) {
                return false;
            }
            return true;
        }
        if (tL_groupCallParticipantVideo2 != null && TextUtils.equals(tL_groupCallParticipantVideo.endpoint, tL_groupCallParticipantVideo2.endpoint) && tL_groupCallParticipantVideo.source_groups.size() == tL_groupCallParticipantVideo2.source_groups.size()) {
            int size = tL_groupCallParticipantVideo.source_groups.size();
            for (int i = 0; i < size; i++) {
                TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = tL_groupCallParticipantVideo.source_groups.get(i);
                TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = tL_groupCallParticipantVideo2.source_groups.get(i);
                if (TextUtils.equals(tL_groupCallParticipantVideoSourceGroup.semantics, tL_groupCallParticipantVideoSourceGroup2.semantics) && tL_groupCallParticipantVideoSourceGroup.sources.size() == tL_groupCallParticipantVideoSourceGroup2.sources.size()) {
                    int size2 = tL_groupCallParticipantVideoSourceGroup.sources.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (tL_groupCallParticipantVideoSourceGroup2.sources.contains(tL_groupCallParticipantVideoSourceGroup.sources.get(i2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A() {
        TLRPC.GroupCall groupCall = this.b;
        if (groupCall.participants_count <= 0 && !groupCall.rtmp_stream && !k()) {
            return false;
        }
        return true;
    }

    public final void B() {
        ArrayList<TLRPC.GroupCallParticipant> arrayList;
        ArrayList arrayList2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        int i;
        String str;
        int size;
        String str2;
        af2 af2Var;
        char c;
        boolean z;
        int i2;
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        ArrayList arrayList4 = this.g;
        arrayList4.clear();
        TLRPC.Chat M0 = pk7.u1(this.C.a).M0(Long.valueOf(this.c));
        final boolean w = bf2.w(14, M0);
        af2 af2Var2 = this.A;
        if (af2Var2 != null) {
            arrayList3.add(af2Var2);
        }
        final long i3 = i();
        VoIPService.getSharedInstance();
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.d.f(i3);
        this.x = true;
        int i4 = 0;
        this.y = 0;
        int i5 = 0;
        boolean z2 = false;
        while (true) {
            arrayList = this.e;
            int size2 = arrayList.size();
            arrayList2 = this.o;
            if (i5 >= size2) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant3 = arrayList.get(i5);
            boolean E = E(groupCallParticipant3, false, this);
            boolean E2 = E(groupCallParticipant3, true, this);
            if (!groupCallParticipant3.self && (E || E2)) {
                this.y++;
            }
            if (arrayList2.contains(Long.valueOf(qi3.n(groupCallParticipant3.peer)))) {
                arrayList.remove(i5);
                i5--;
            }
            if (!E && !E2) {
                if (groupCallParticipant3.self || !this.x || (groupCallParticipant3.video == null && groupCallParticipant3.presentation == null)) {
                    groupCallParticipant3.videoIndex = 0;
                }
            } else {
                if (this.x) {
                    if (groupCallParticipant3.videoIndex == 0) {
                        if (groupCallParticipant3.self) {
                            groupCallParticipant3.videoIndex = Integer.MAX_VALUE;
                        } else {
                            int i6 = R + 1;
                            R = i6;
                            groupCallParticipant3.videoIndex = i6;
                        }
                    }
                } else {
                    groupCallParticipant3.videoIndex = 0;
                }
                z2 = true;
            }
            i5++;
        }
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r9, java.lang.Object r10) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.we2.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception unused) {
        }
        if (arrayList.isEmpty()) {
            groupCallParticipant = null;
        } else {
            groupCallParticipant = (TLRPC.GroupCallParticipant) o40.h(1, arrayList);
        }
        char c2 = 2;
        if ((E(groupCallParticipant, false, this) || E(groupCallParticipant, true, this)) && (i = this.b.unmuted_video_count) > this.y) {
            this.y = i;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) {
                this.y--;
            }
        }
        int i7 = 5000;
        if (arrayList.size() > 5000 && (!bf2.w(14, M0) || groupCallParticipant.raise_hand_rating == 0)) {
            int size3 = arrayList.size();
            int i8 = 5000;
            while (i8 < size3) {
                TLRPC.GroupCallParticipant groupCallParticipant4 = arrayList.get(i7);
                char c3 = c2;
                if (groupCallParticipant4.raise_hand_rating != 0) {
                    c = c3;
                    z = z2;
                    i2 = 5000;
                } else {
                    o(groupCallParticipant4, false);
                    c = c3;
                    z = z2;
                    this.d.l(fc7.F1(groupCallParticipant4.peer));
                    i2 = 5000;
                    arrayList.remove(5000);
                }
                i8++;
                z2 = z;
                i7 = i2;
                c2 = c;
            }
        }
        boolean z3 = z2;
        d();
        if (!this.x && z3 && (af2Var = this.z) != null) {
            arrayList3.add(af2Var);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            TLRPC.GroupCallParticipant groupCallParticipant5 = arrayList.get(i10);
            if (this.x && groupCallParticipant5.videoIndex != 0) {
                boolean z4 = groupCallParticipant5.self;
                HashMap hashMap = this.i;
                if (!z4 && E(groupCallParticipant5, true, this) && E(groupCallParticipant5, false, this)) {
                    af2 af2Var3 = (af2) hashMap.get(groupCallParticipant5.videoEndpoint);
                    if (af2Var3 == null) {
                        af2Var3 = new af2(groupCallParticipant5, false);
                        hashMap.put(groupCallParticipant5.videoEndpoint, af2Var3);
                    } else {
                        af2Var3.a = groupCallParticipant5;
                        af2Var3.b = false;
                    }
                    af2 af2Var4 = (af2) hashMap.get(groupCallParticipant5.presentationEndpoint);
                    if (af2Var4 == null) {
                        af2Var4 = new af2(groupCallParticipant5, true);
                    } else {
                        af2Var4.a = groupCallParticipant5;
                        af2Var4.b = true;
                    }
                    arrayList3.add(af2Var3);
                    if (af2Var3.c > 1.0f) {
                        i9 = arrayList3.size() - 1;
                    }
                    arrayList3.add(af2Var4);
                    if (af2Var4.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                } else if (groupCallParticipant5.self) {
                    if (E(groupCallParticipant5, true, this)) {
                        arrayList3.add(new af2(groupCallParticipant5, true));
                    }
                    if (E(groupCallParticipant5, false, this)) {
                        arrayList3.add(new af2(groupCallParticipant5, false));
                    }
                } else {
                    boolean E3 = E(groupCallParticipant5, true, this);
                    if (E3) {
                        str = groupCallParticipant5.presentationEndpoint;
                    } else {
                        str = groupCallParticipant5.videoEndpoint;
                    }
                    af2 af2Var5 = (af2) hashMap.get(str);
                    if (af2Var5 == null) {
                        af2Var5 = new af2(groupCallParticipant5, E3);
                        if (E3) {
                            str2 = groupCallParticipant5.presentationEndpoint;
                        } else {
                            str2 = groupCallParticipant5.videoEndpoint;
                        }
                        hashMap.put(str2, af2Var5);
                    } else {
                        af2Var5.a = groupCallParticipant5;
                        af2Var5.b = E3;
                    }
                    arrayList3.add(af2Var5);
                    if (af2Var5.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                }
            } else {
                arrayList4.add(groupCallParticipant5);
            }
        }
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            TLRPC.GroupCallParticipant groupCallParticipant6 = arrayList.get(i11);
            i11++;
            arrayList2.remove(Long.valueOf(qi3.n(groupCallParticipant6.peer)));
        }
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (this.b != null && sharedInstance2 != null && sharedInstance2.isConference() && sharedInstance2.groupCall == this) {
            int size5 = arrayList.size();
            int i12 = 0;
            while (i12 < size5) {
                TLRPC.GroupCallParticipant groupCallParticipant7 = arrayList.get(i12);
                i12++;
                sharedInstance2.conference.joiningBlockchainParticipants.remove(Long.valueOf(qi3.n(groupCallParticipant7.peer)));
            }
            ArrayList arrayList5 = this.l;
            arrayList5.clear();
            arrayList5.addAll(sharedInstance2.conference.getShadyLeftParticipants(arrayList));
            ArrayList arrayList6 = this.m;
            arrayList6.clear();
            arrayList6.addAll(sharedInstance2.conference.getShadyJoiningParticipants(arrayList));
            int size6 = arrayList.size();
            while (i4 < size6) {
                TLRPC.GroupCallParticipant groupCallParticipant8 = arrayList.get(i4);
                i4++;
                long n = qi3.n(groupCallParticipant8.peer);
                Long valueOf = Long.valueOf(n);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    hashSet.remove(Long.valueOf(n));
                    this.j.remove(Long.valueOf(n));
                }
            }
        }
        if (!jg5.q5 && arrayList3.size() % 2 == 1) {
            arrayList3.add((af2) arrayList3.remove(i9));
        }
    }

    public final void C(int i, String str) {
        boolean z;
        this.w = !this.w;
        TLMethod_phone_toggleGroupCallRecord tLMethod_phone_toggleGroupCallRecord = new TLMethod_phone_toggleGroupCallRecord();
        tLMethod_phone_toggleGroupCallRecord.call = h(this.a);
        tLMethod_phone_toggleGroupCallRecord.start = this.w;
        if (str != null) {
            tLMethod_phone_toggleGroupCallRecord.title = str;
            tLMethod_phone_toggleGroupCallRecord.flags |= 2;
        }
        if (i == 1 || i == 2) {
            tLMethod_phone_toggleGroupCallRecord.flags |= 4;
            tLMethod_phone_toggleGroupCallRecord.video = true;
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod_phone_toggleGroupCallRecord.video_portrait = z;
        }
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod_phone_toggleGroupCallRecord, new ue2(this, (byte) 2));
        xw7.f(this.C.a).k(xw7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void D() {
        B();
        xw7.f(this.C.a).k(xw7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE, 0L);
    }

    public final void a(long j) {
        if (this.d.f(j) == null) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.n;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(j));
                this.j.add(Long.valueOf(j));
                this.o.remove(Long.valueOf(j));
                B();
                xw7.f(this.C.a).k(xw7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
            }
        }
    }

    public final void b(boolean z) {
        boolean z2;
        long i = i();
        if (this.d.h(i) < 0) {
            TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
            tL_groupCallParticipant.peer = this.J;
            tL_groupCallParticipant.muted = true;
            tL_groupCallParticipant.self = true;
            tL_groupCallParticipant.video_joined = this.b.can_start_video;
            TLRPC.Chat M0 = pk7.u1(this.C.a).M0(Long.valueOf(this.c));
            if (this.b.join_muted && !bf2.w(14, M0)) {
                z2 = false;
            } else {
                z2 = true;
            }
            tL_groupCallParticipant.can_self_unmute = z2;
            tL_groupCallParticipant.date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            if (bf2.w(14, M0) || !bf2.T(M0) || M0.megagroup || tL_groupCallParticipant.can_self_unmute) {
                tL_groupCallParticipant.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            }
            int i2 = (i > 0L ? 1 : (i == 0L ? 0 : -1));
            k5 k5Var = this.C;
            if (i2 > 0) {
                TLRPC.UserFull a2 = pk7.u1(k5Var.a).a2(i);
                if (a2 != null) {
                    tL_groupCallParticipant.about = a2.about;
                }
            } else {
                TLRPC.ChatFull N0 = pk7.u1(k5Var.a).N0(-i);
                if (N0 != null) {
                    tL_groupCallParticipant.about = N0.about;
                }
            }
            this.d.k(i, tL_groupCallParticipant);
            this.e.add(tL_groupCallParticipant);
            B();
            if (z) {
                xw7.f(this.C.a).k(xw7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
            }
        }
    }

    public final boolean c() {
        VoIPService sharedInstance;
        if (!this.x || (((sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall != this || (sharedInstance.getVideoState(false) != 2 && sharedInstance.getVideoState(true) != 2)) && this.y >= this.b.unmuted_video_limit)) {
            return false;
        }
        return true;
    }

    public final void d() {
        boolean z = this.E;
        te2 te2Var = this.D;
        if (z) {
            bm.r(te2Var);
            this.E = false;
        }
        int currentTime = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i2);
            int i3 = currentTime - groupCallParticipant.active_date;
            if (i3 < 5) {
                i = Math.min(i3, i);
            }
            if (Math.max(groupCallParticipant.date, groupCallParticipant.active_date) <= currentTime - 5) {
                break;
            }
        }
        if (i != Integer.MAX_VALUE) {
            bm.h3(te2Var, i * 1000);
            this.E = true;
        }
    }

    public final void e() {
        this.M = null;
        if (this.I != 0 && System.currentTimeMillis() - this.I >= 1500) {
            if (l21.a) {
                zf4.b("QUEUE GROUP CALL UPDATES WAIT TIMEOUT - CHECK QUEUE");
            }
            s();
        }
        if (!this.H.isEmpty()) {
            te2 te2Var = new te2(this, (byte) 3);
            this.M = te2Var;
            bm.h3(te2Var, 1000L);
        }
    }

    public final void f() {
        if (this.z != null) {
            return;
        }
        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
        TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
        tL_groupCallParticipant.peer = tL_peerChannel;
        tL_peerChannel.channel_id = this.c;
        tL_groupCallParticipant.muted = true;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = new TLRPC.TL_groupCallParticipantVideo();
        tL_groupCallParticipant.video = tL_groupCallParticipantVideo;
        tL_groupCallParticipantVideo.paused = true;
        tL_groupCallParticipantVideo.endpoint = "";
        this.z = new af2(tL_groupCallParticipant, false);
    }

    public final void g(List list) {
        TLRPC.GroupCallParticipant tL_groupCallParticipant;
        if (this.B && this.A != null) {
            return;
        }
        af2 af2Var = this.A;
        if (af2Var != null) {
            tL_groupCallParticipant = af2Var.a;
        } else {
            tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
        }
        TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
        tL_groupCallParticipant.peer = tL_peerChat;
        tL_peerChat.channel_id = this.c;
        tL_groupCallParticipant.video = new TLRPC.TL_groupCallParticipantVideo();
        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) it.next()).channel));
        }
        tL_groupCallParticipant.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
        tL_groupCallParticipant.video.endpoint = "unified";
        tL_groupCallParticipant.videoEndpoint = "unified";
        this.A = new af2(tL_groupCallParticipant, false);
        B();
        bm.g3(new te2(this, (byte) 0));
    }

    public final TLRPC.InputGroupCall h(boolean z) {
        TLRPC.GroupCall groupCall = this.b;
        if (groupCall == null) {
            return null;
        }
        if (z) {
            if (groupCall.invite_link == null) {
                return null;
            }
            TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
            tL_inputGroupCallSlug.slug = (String) xr1.p(1, Uri.parse(this.b.invite_link).getPathSegments());
            return tL_inputGroupCallSlug;
        }
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        TLRPC.GroupCall groupCall2 = this.b;
        tL_inputGroupCall.id = groupCall2.id;
        tL_inputGroupCall.access_hash = groupCall2.access_hash;
        return tL_inputGroupCall;
    }

    public final long i() {
        TLRPC.Peer peer = this.J;
        if (peer != null) {
            return fc7.F1(peer);
        }
        return znc.h(this.C.a).e();
    }

    public final boolean k() {
        if ((this.b.flags & 128) != 0) {
            return true;
        }
        return false;
    }

    public final void l(boolean z) {
        int i;
        if (z) {
            if (!this.v) {
                this.t = false;
                this.s = null;
            } else {
                return;
            }
        }
        if (!this.t && this.e.size() <= 5000) {
            if (z) {
                this.v = true;
            }
            this.u = true;
            TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = new TLMethod_phone_getGroupParticipants();
            tLMethod_phone_getGroupParticipants.call = h(this.a);
            String str = this.s;
            if (str == null) {
                str = "";
            }
            tLMethod_phone_getGroupParticipants.offset = str;
            if (this.a) {
                i = pk7.u1(this.C.a).n4.L3.f();
            } else {
                i = 20;
            }
            tLMethod_phone_getGroupParticipants.limit = i;
            ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod_phone_getGroupParticipants, new fk1(this, z, tLMethod_phone_getGroupParticipants, (byte) 1));
        }
    }

    public final void m(ArrayList arrayList, boolean z, ut0 ut0Var) {
        HashSet hashSet;
        if (z) {
            hashSet = this.K;
        } else {
            hashSet = this.L;
        }
        HashSet hashSet2 = hashSet;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            if (hashSet2.contains(arrayList.get(i))) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = this.F + 1;
        this.F = i2;
        this.G.add(Integer.valueOf(i2));
        hashSet2.addAll(arrayList);
        TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = new TLMethod_phone_getGroupParticipants();
        tLMethod_phone_getGroupParticipants.call = h(this.a);
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            long longValue = ((Long) arrayList.get(i3)).longValue();
            if (z) {
                tLMethod_phone_getGroupParticipants.ids.add(pk7.u1(this.C.a).l1(longValue));
            } else {
                tLMethod_phone_getGroupParticipants.sources.add(Integer.valueOf((int) longValue));
            }
        }
        tLMethod_phone_getGroupParticipants.offset = "";
        tLMethod_phone_getGroupParticipants.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod_phone_getGroupParticipants, new jv0(this, i2, ut0Var, arrayList, hashSet2, (byte) 2));
    }

    public final void n(ArrayList arrayList, boolean z, String str, String str2, int i, int i2) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        boolean z2;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        int max;
        int max2;
        System.currentTimeMillis();
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.d.f(i());
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList2 = this.e;
        kp6 kp6Var = null;
        if (isEmpty) {
            int m = this.d.m();
            kp6 kp6Var2 = this.d;
            if (m != 0) {
                this.d = new kp6();
                kp6Var = kp6Var2;
            } else {
                kp6Var2.b();
            }
            arrayList2.clear();
            this.p.clear();
            this.q.clear();
            this.r.clear();
            this.G.clear();
        }
        this.s = str2;
        if (arrayList.isEmpty() || TextUtils.isEmpty(this.s)) {
            this.t = true;
        }
        if (TextUtils.isEmpty(str)) {
            TLRPC.GroupCall groupCall = this.b;
            groupCall.version = i;
            groupCall.participants_count = i2;
            if (l21.a) {
                o40.q(this.b.participants_count, new StringBuilder("new participants count "));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        xw7.f(this.C.a).k(xw7.C2, Long.valueOf(elapsedRealtime));
        int size = arrayList.size();
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= size) {
            if (i3 == size) {
                if (z && groupCallParticipant3 != null && !z4) {
                    groupCallParticipant = groupCallParticipant3;
                    z4 = z4;
                } else {
                    z2 = z3;
                    i3++;
                    z3 = z2;
                    z4 = z4;
                }
            } else {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                z4 = z4;
                if (groupCallParticipant.self) {
                    z4 = true;
                }
            }
            TLRPC.GroupCallParticipant groupCallParticipant4 = (TLRPC.GroupCallParticipant) this.d.f(fc7.F1(groupCallParticipant.peer));
            if (groupCallParticipant4 != null) {
                arrayList2.remove(groupCallParticipant4);
                o(groupCallParticipant4, z3);
                if (groupCallParticipant4.self) {
                    max2 = groupCallParticipant4.active_date;
                    groupCallParticipant.lastTypingDate = max2;
                } else {
                    max2 = Math.max(groupCallParticipant.active_date, groupCallParticipant4.active_date);
                    groupCallParticipant.lastTypingDate = max2;
                }
                if (elapsedRealtime != groupCallParticipant.lastVisibleDate) {
                    groupCallParticipant.active_date = max2;
                }
            } else if (kp6Var != null && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) kp6Var.f(fc7.F1(groupCallParticipant.peer))) != null) {
                if (groupCallParticipant2.self) {
                    max = groupCallParticipant2.active_date;
                    groupCallParticipant.lastTypingDate = max;
                } else {
                    max = Math.max(groupCallParticipant.active_date, groupCallParticipant2.active_date);
                    groupCallParticipant.lastTypingDate = max;
                }
                z2 = z3;
                if (elapsedRealtime != groupCallParticipant.lastVisibleDate) {
                    groupCallParticipant.active_date = max;
                } else {
                    groupCallParticipant.active_date = groupCallParticipant2.active_date;
                }
                this.d.k(fc7.F1(groupCallParticipant.peer), groupCallParticipant);
                arrayList2.add(groupCallParticipant);
                o(groupCallParticipant, true);
                i3++;
                z3 = z2;
                z4 = z4;
            }
            z2 = z3;
            this.d.k(fc7.F1(groupCallParticipant.peer), groupCallParticipant);
            arrayList2.add(groupCallParticipant);
            o(groupCallParticipant, true);
            i3++;
            z3 = z2;
            z4 = z4;
        }
        boolean z5 = z3;
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        B();
        xw7 f = xw7.f(this.C.a);
        Long valueOf = Long.valueOf(this.c);
        Long valueOf2 = Long.valueOf(this.b.id);
        Object[] objArr = new Object[3];
        objArr[z5 ? 1 : 0] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = Boolean.FALSE;
        f.k(xw7.x2, objArr);
        x();
    }

    public final void o(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        SparseArray sparseArray;
        int i;
        int i2 = groupCallParticipant.source;
        SparseArray sparseArray2 = this.p;
        if (i2 != 0) {
            if (z) {
                sparseArray2.put(i2, groupCallParticipant);
            } else {
                sparseArray2.remove(i2);
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                tL_groupCallParticipantVideo = groupCallParticipant.video;
            } else {
                tL_groupCallParticipantVideo = groupCallParticipant.presentation;
            }
            if (tL_groupCallParticipantVideo != null) {
                if ((tL_groupCallParticipantVideo.flags & 2) != 0 && (i = tL_groupCallParticipantVideo.audio_source) != 0) {
                    if (z) {
                        sparseArray2.put(i, groupCallParticipant);
                    } else {
                        sparseArray2.remove(i);
                    }
                }
                if (i3 == 0) {
                    sparseArray = this.q;
                } else {
                    sparseArray = this.r;
                }
                int size = tL_groupCallParticipantVideo.source_groups.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = tL_groupCallParticipantVideo.source_groups.get(i4);
                    int size2 = tL_groupCallParticipantVideoSourceGroup.sources.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int intValue = tL_groupCallParticipantVideoSourceGroup.sources.get(i5).intValue();
                        if (z) {
                            sparseArray.put(intValue, groupCallParticipant);
                        } else {
                            sparseArray.remove(intValue);
                        }
                    }
                }
                if (z) {
                    String str = tL_groupCallParticipantVideo.endpoint;
                    if (i3 == 0) {
                        groupCallParticipant.videoEndpoint = str;
                    } else {
                        groupCallParticipant.presentationEndpoint = str;
                    }
                } else if (i3 == 0) {
                    groupCallParticipant.videoEndpoint = null;
                } else {
                    groupCallParticipant.presentationEndpoint = null;
                }
            }
        }
    }

    public final void p(TLRPC.GroupCall groupCall) {
        boolean z;
        if (this.b.version < groupCall.version) {
            this.s = null;
            l(true);
        }
        c6c.a(this.b, groupCall);
        this.b = groupCall;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.d.f(i());
        if (this.b.record_start_date != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        xw7.f(this.C.a).k(xw7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void q(TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants, boolean z) {
        int i;
        long j;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        String str2;
        String str3;
        String str4;
        long j2 = 0;
        boolean z2 = true;
        if (!z) {
            int size = tL_updateGroupCallParticipants.participants.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                } else if (tL_updateGroupCallParticipants.participants.get(i2).versioned) {
                    int i3 = this.b.version;
                    int i4 = i3 + 1;
                    int i5 = tL_updateGroupCallParticipants.version;
                    if (i4 < i5) {
                        if (!this.v && this.I != 0 && Math.abs(System.currentTimeMillis() - this.I) > 1500) {
                            this.s = null;
                            l(true);
                            return;
                        }
                        if (this.I == 0) {
                            this.I = System.currentTimeMillis();
                        }
                        if (l21.a) {
                            o40.q(tL_updateGroupCallParticipants.version, new StringBuilder("add TL_updateGroupCallParticipants to queue "));
                        }
                        this.H.add(tL_updateGroupCallParticipants);
                        if (this.M == null) {
                            te2 te2Var = new te2(this, (byte) 2);
                            this.M = te2Var;
                            bm.h3(te2Var, 1500L);
                            return;
                        }
                        return;
                    } else if (i5 < i3) {
                        if (l21.a) {
                            zf4.b("ignore processParticipantsUpdate because of version");
                            return;
                        }
                        return;
                    }
                } else {
                    i2++;
                }
            }
        }
        long i6 = i();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            i = ((TLRPC.GroupCallParticipant) o40.h(1, arrayList)).date;
        } else {
            i = 0;
        }
        xw7.f(this.C.a).k(xw7.C2, Long.valueOf(elapsedRealtime));
        int size2 = tL_updateGroupCallParticipants.participants.size();
        long j3 = 0;
        int i7 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (i7 < size2) {
            long j4 = j2;
            TLRPC.GroupCallParticipant groupCallParticipant = tL_updateGroupCallParticipants.participants.get(i7);
            boolean z8 = z2;
            long F1 = fc7.F1(groupCallParticipant.peer);
            if (l21.a) {
                StringBuilder o = vu8.o(F1, "process participant ", " left = ");
                o.append(groupCallParticipant.left);
                o.append(" versioned ");
                o.append(groupCallParticipant.versioned);
                o.append(" flags = ");
                o.append(groupCallParticipant.flags);
                o.append(" self = ");
                o.append(i6);
                o.append(" volume = ");
                o40.q(groupCallParticipant.volume, o);
            }
            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.d.f(F1);
            boolean z9 = groupCallParticipant.left;
            int i8 = size2;
            long j5 = i6;
            kp6 kp6Var = this.P;
            if (z9) {
                if (groupCallParticipant2 == null && tL_updateGroupCallParticipants.version == this.b.version) {
                    if (l21.a) {
                        zf4.b("unknowd participant left, reload call");
                    }
                    z3 = z8;
                }
                if (groupCallParticipant2 != null) {
                    this.d.l(F1);
                    o(groupCallParticipant2, false);
                    arrayList.remove(groupCallParticipant2);
                    this.g.remove(groupCallParticipant2);
                    if (kp6Var.g(F1, null) != null) {
                        int i9 = (F1 > j4 ? 1 : (F1 == j4 ? 0 : -1));
                        k5 k5Var = this.C;
                        if (i9 > 0) {
                            j = elapsedRealtime;
                            TLRPC.User Z1 = pk7.u1(k5Var.a).Z1(Long.valueOf(F1));
                            StringBuilder o2 = vu8.o(F1, "left remove from speaking ", " ");
                            if (Z1 == null) {
                                str4 = null;
                            } else {
                                str4 = Z1.first_name;
                            }
                            o2.append(str4);
                            Log.d("GroupCall", o2.toString());
                        } else {
                            j = elapsedRealtime;
                            TLRPC.Chat M0 = pk7.u1(k5Var.a).M0(Long.valueOf(-F1));
                            StringBuilder o3 = vu8.o(F1, "left remove from speaking ", " ");
                            if (M0 == null) {
                                str3 = null;
                            } else {
                                str3 = M0.title;
                            }
                            o3.append(str3);
                            Log.d("GroupCall", o3.toString());
                        }
                        kp6Var.l(F1);
                        z6 = z8;
                    } else {
                        j = elapsedRealtime;
                    }
                    int i10 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.f;
                        if (i10 >= arrayList2.size()) {
                            break;
                        }
                        if (fc7.F1(((af2) arrayList2.get(i10)).a.peer) == fc7.F1(groupCallParticipant2.peer)) {
                            arrayList2.remove(i10);
                            i10--;
                        }
                        i10++;
                    }
                } else {
                    j = elapsedRealtime;
                }
                TLRPC.GroupCall groupCall = this.b;
                int i11 = groupCall.participants_count - 1;
                groupCall.participants_count = i11;
                if (i11 < 0) {
                    groupCall.participants_count = 0;
                }
            } else {
                j = elapsedRealtime;
                Long valueOf = Long.valueOf(F1);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    Long valueOf2 = Long.valueOf(F1);
                    hashSet.remove(valueOf2);
                    this.j.remove(valueOf2);
                }
                if (groupCallParticipant2 != null) {
                    if (l21.a) {
                        zf4.b("new participant, update old");
                    }
                    groupCallParticipant2.muted = groupCallParticipant.muted;
                    if (groupCallParticipant.muted && kp6Var.g(F1, null) != null) {
                        kp6Var.l(F1);
                        int i12 = (F1 > j4 ? 1 : (F1 == j4 ? 0 : -1));
                        k5 k5Var2 = this.C;
                        if (i12 > 0) {
                            TLRPC.User Z12 = pk7.u1(k5Var2.a).Z1(Long.valueOf(F1));
                            StringBuilder o4 = vu8.o(F1, "muted remove from speaking ", " ");
                            if (Z12 == null) {
                                str2 = null;
                            } else {
                                str2 = Z12.first_name;
                            }
                            o4.append(str2);
                            Log.d("GroupCall", o4.toString());
                        } else {
                            TLRPC.Chat M02 = pk7.u1(k5Var2.a).M0(Long.valueOf(-F1));
                            StringBuilder o5 = vu8.o(F1, "muted remove from speaking ", " ");
                            if (M02 == null) {
                                str = null;
                            } else {
                                str = M02.title;
                            }
                            o5.append(str);
                            Log.d("GroupCall", o5.toString());
                        }
                        z6 = z8;
                    }
                    if (!groupCallParticipant.min) {
                        groupCallParticipant2.volume = groupCallParticipant.volume;
                        groupCallParticipant2.muted_by_you = groupCallParticipant.muted_by_you;
                    } else {
                        int i13 = groupCallParticipant.flags;
                        if ((i13 & 128) != 0 && (groupCallParticipant2.flags & 128) == 0) {
                            groupCallParticipant.flags = i13 & (-129);
                        }
                        if (groupCallParticipant.volume_by_admin && groupCallParticipant2.volume_by_admin) {
                            groupCallParticipant2.volume = groupCallParticipant.volume;
                        }
                    }
                    groupCallParticipant2.flags = groupCallParticipant.flags;
                    groupCallParticipant2.can_self_unmute = groupCallParticipant.can_self_unmute;
                    groupCallParticipant2.video_joined = groupCallParticipant.video_joined;
                    if (groupCallParticipant2.raise_hand_rating == j4 && groupCallParticipant.raise_hand_rating != j4) {
                        groupCallParticipant2.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    groupCallParticipant2.raise_hand_rating = groupCallParticipant.raise_hand_rating;
                    groupCallParticipant2.date = groupCallParticipant.date;
                    int max = Math.max(groupCallParticipant2.active_date, groupCallParticipant.active_date);
                    groupCallParticipant2.lastTypingDate = max;
                    if (j != groupCallParticipant2.lastVisibleDate) {
                        groupCallParticipant2.active_date = max;
                    }
                    if (groupCallParticipant2.source == groupCallParticipant.source && j(groupCallParticipant2.video, groupCallParticipant.video) && j(groupCallParticipant2.presentation, groupCallParticipant.presentation)) {
                        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2 = groupCallParticipant2.video;
                        if (tL_groupCallParticipantVideo2 != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            tL_groupCallParticipantVideo2.paused = tL_groupCallParticipantVideo.paused;
                        }
                    } else {
                        o(groupCallParticipant2, false);
                        groupCallParticipant2.video = groupCallParticipant.video;
                        groupCallParticipant2.presentation = groupCallParticipant.presentation;
                        groupCallParticipant2.source = groupCallParticipant.source;
                        o(groupCallParticipant2, z8);
                        groupCallParticipant.presentationEndpoint = groupCallParticipant2.presentationEndpoint;
                        groupCallParticipant.videoEndpoint = groupCallParticipant2.videoEndpoint;
                        groupCallParticipant.videoIndex = groupCallParticipant2.videoIndex;
                    }
                } else {
                    if (groupCallParticipant.just_joined) {
                        if (F1 != j5) {
                            j3 = F1;
                        }
                        TLRPC.GroupCall groupCall2 = this.b;
                        groupCall2.participants_count++;
                        if (tL_updateGroupCallParticipants.version == groupCall2.version) {
                            if (l21.a) {
                                zf4.b("new participant, just joined, reload call");
                            }
                            z3 = true;
                        } else if (l21.a) {
                            zf4.b("new participant, just joined");
                        }
                    }
                    if (groupCallParticipant.raise_hand_rating != j4) {
                        groupCallParticipant.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    if (F1 == j5 || arrayList.size() < 20 || groupCallParticipant.date <= i || groupCallParticipant.active_date != 0 || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || !groupCallParticipant.min || this.t) {
                        arrayList.add(groupCallParticipant);
                    }
                    this.d.k(F1, groupCallParticipant);
                    o(groupCallParticipant, true);
                }
                if (F1 == j5 && groupCallParticipant.active_date == 0 && (groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
                    groupCallParticipant.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
                }
                z5 = true;
            }
            if (F1 == j5) {
                z7 = true;
            }
            i7++;
            j2 = j4;
            size2 = i8;
            i6 = j5;
            elapsedRealtime = j;
            z2 = true;
            z4 = true;
        }
        int i14 = tL_updateGroupCallParticipants.version;
        TLRPC.GroupCall groupCall3 = this.b;
        if (i14 > groupCall3.version) {
            groupCall3.version = i14;
            if (!z) {
                s();
            }
        }
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        if (l21.a) {
            o40.q(this.b.participants_count, new StringBuilder("new participants count after update "));
        }
        if (z3 && !this.O && SystemClock.elapsedRealtime() - this.N >= 30000) {
            this.O = true;
            TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = new TLMethod_phone_getGroupParticipants();
            tLMethod_phone_getGroupParticipants.call = h(this.a);
            tLMethod_phone_getGroupParticipants.offset = "";
            tLMethod_phone_getGroupParticipants.limit = 1;
            ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod_phone_getGroupParticipants, new ue2(this, (byte) 0));
        }
        if (z4) {
            if (z5) {
                B();
            }
            xw7.f(this.C.a).k(xw7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.valueOf(z7), Long.valueOf(j3));
        }
        if (z6) {
            xw7.f(this.C.a).k(xw7.z2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void r(int i, ArrayList arrayList) {
        xw7.f(this.C.a).k(xw7.C2, Long.valueOf(SystemClock.elapsedRealtime()));
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Long l = (Long) arrayList.get(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.d.f(l.longValue());
            if (groupCallParticipant != null) {
                if (i - groupCallParticipant.lastTypingDate > 10) {
                    if (groupCallParticipant.lastVisibleDate != i) {
                        groupCallParticipant.active_date = i;
                    }
                    groupCallParticipant.lastTypingDate = i;
                    z = true;
                }
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(l);
            }
        }
        if (arrayList2 != null) {
            m(arrayList2, true, null);
        }
        if (z) {
            B();
            xw7.f(this.C.a).k(xw7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void s() {
        char c;
        wa waVar = new wa((byte) 25);
        ArrayList arrayList = this.H;
        Collections.sort(arrayList, waVar);
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean z = false;
            while (arrayList.size() > 0) {
                TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) arrayList.get(0);
                int i = this.b.version;
                int i2 = i + 1;
                int i3 = tL_updateGroupCallParticipants.version;
                if (i2 != i3 && i != i3) {
                    if (i < i3) {
                        c = 1;
                    } else {
                        c = 2;
                    }
                } else {
                    c = 0;
                }
                if (c == 0) {
                    q(tL_updateGroupCallParticipants, true);
                    arrayList.remove(0);
                    z = true;
                } else if (c == 1) {
                    if (this.I != 0 && (z || Math.abs(System.currentTimeMillis() - this.I) <= 1500)) {
                        if (l21.a) {
                            zf4.b("HOLE IN GROUP CALL UPDATES QUEUE - will wait more time");
                        }
                        if (z) {
                            this.I = System.currentTimeMillis();
                            return;
                        }
                        return;
                    }
                    if (l21.a) {
                        zf4.b("HOLE IN GROUP CALL UPDATES QUEUE - reload participants");
                    }
                    this.I = 0L;
                    arrayList.clear();
                    this.s = null;
                    l(true);
                    return;
                } else {
                    arrayList.remove(0);
                }
            }
            arrayList.clear();
            if (l21.a) {
                zf4.b("GROUP CALL UPDATES QUEUE PROCEED - OK");
            }
        }
        this.I = 0L;
    }

    public final void t() {
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = h(this.a);
        tLMethod_phone_getGroupCall.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod_phone_getGroupCall, new ue2(this, (byte) 3));
    }

    public final void u(long j) {
        this.n.remove(Long.valueOf(j));
        this.j.remove(Long.valueOf(j));
        B();
        xw7.f(this.C.a).k(xw7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void v(k5 k5Var, long j, TL_phone.groupCall groupcall) {
        boolean z;
        this.c = j;
        this.C = k5Var;
        TLRPC.GroupCall groupCall = this.b;
        TLRPC.GroupCall groupCall2 = groupcall.call;
        c6c.a(groupCall, groupCall2);
        this.b = groupCall2;
        int i = groupCall2.record_start_date;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        int size = groupcall.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.GroupCallParticipant groupCallParticipant = groupcall.participants.get(i2);
            this.d.k(fc7.F1(groupCallParticipant.peer), groupCallParticipant);
            this.e.add(groupCallParticipant);
            o(groupCallParticipant, true);
        }
        B();
        this.s = groupcall.participants_next_offset;
        l(true);
        f();
        if (this.b.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void w(k5 k5Var, TLRPC.GroupCall groupCall) {
        boolean z;
        this.c = 0L;
        this.C = k5Var;
        c6c.a(this.b, groupCall);
        this.b = groupCall;
        if (groupCall.record_start_date != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        B();
        l(true);
        f();
        if (groupCall.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void x() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getAccount() == this.C.a && sharedInstance.getChat() != null && sharedInstance.getChat().id == (-this.c)) {
            sharedInstance.setParticipantsVolume();
        }
    }

    public final void y(TLRPC.InputPeer inputPeer) {
        if (inputPeer == null) {
            this.J = null;
        } else if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            this.J = tL_peerUser;
            tL_peerUser.user_id = znc.h(this.C.a).e();
        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            this.J = tL_peerUser2;
            tL_peerUser2.user_id = inputPeer.user_id;
        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
            this.J = tL_peerChat;
            tL_peerChat.chat_id = inputPeer.chat_id;
        } else {
            TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
            this.J = tL_peerChannel;
            tL_peerChannel.channel_id = inputPeer.channel_id;
        }
    }

    public final void z(String str) {
        TLMethod_phone_editGroupCallTitle tLMethod_phone_editGroupCallTitle = new TLMethod_phone_editGroupCallTitle();
        tLMethod_phone_editGroupCallTitle.call = h(this.a);
        tLMethod_phone_editGroupCallTitle.title = str;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod_phone_editGroupCallTitle, new ue2(this, (byte) 1));
    }
}
