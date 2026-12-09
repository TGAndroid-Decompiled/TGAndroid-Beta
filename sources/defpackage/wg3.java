package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class wg3 extends wz0 {
    public bic O1;
    public final TLRPC.Chat P1;
    public final TLRPC.Chat Q1;
    public final boolean R1;
    public final ArrayList S1;
    public final long T1;
    public final int U1;
    public final int V1;
    public final Runnable W1;
    public boolean X1;
    public final boolean Y1;
    public final vg3 Z1;
    public final vg3 a2;
    public final vg3 b2;
    public final vg3 c2;
    public final boolean[] d2;
    public final boolean[] e2;
    public final boolean f2;
    public boolean g2;
    public final long h2;
    public TL_communities.ParticipantJoinedChats i2;
    public int[] j2;
    public boolean k2;
    public boolean l2;
    public final TLRPC.TL_chatBannedRights m2;
    public final TLRPC.TL_chatBannedRights n2;
    public final ArrayList o2;
    public boolean p2;
    public final boolean q2;
    public final boolean r2;
    public boolean s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public float w2;
    public int x2;

    public wg3(org.telegram.ui.ActionBar.e r20, org.telegram.tgnet.TLRPC.Chat r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg3.<init>(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$Chat, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, this.n1.getClassGuid(), true, new pg3(this, (byte) 0), this.H0);
        this.O1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        boolean[] zArr;
        if (this.r2) {
            if (this.t2) {
                return kh6.M0(2131751481, null);
            }
            if (this.u2) {
                return kh6.M0(2131751463, null);
            }
            return kh6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.S1;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        iArr[0] = i;
        int[] iArr2 = this.j2;
        if (iArr2 != null && this.l2) {
            if (this.q2) {
                if (this.t2) {
                    for (int i2 : iArr2) {
                        iArr[0] = iArr[0] + i2;
                    }
                }
            } else {
                int i3 = 0;
                while (true) {
                    vg3 vg3Var = this.a2;
                    if (i3 >= vg3Var.g) {
                        break;
                    }
                    if (vg3Var.d[i3] && ((zArr = vg3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) vg3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.j2[i3];
                    }
                    i3++;
                }
            }
        }
        return kh6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean T0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.m2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void U0(ArrayList arrayList, vg3 vg3Var) {
        boolean z;
        boolean e = vg3Var.e();
        int i = vg3Var.g;
        byte b = vg3Var.a;
        if (e) {
            boolean d = vg3Var.d();
            String str = vg3Var.b;
            boolean z2 = false;
            if (!d) {
                sgc A = sgc.A(b, str);
                if (vg3Var.i > 0) {
                    z2 = true;
                }
                A.M(z2);
                arrayList.add(A);
                return;
            }
            int i2 = vg3Var.i;
            if (i2 <= 0) {
                if (vg3Var.e != null) {
                    i2 = vg3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            sgc sgcVar = new sgc(36);
            sgcVar.d = b;
            sgcVar.m = str;
            sgcVar.p = valueOf;
            if (vg3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            sgcVar.M(z);
            sgcVar.f = vg3Var.f;
            sgcVar.E = new cd1(this, vg3Var, (byte) 29);
            arrayList.add(sgcVar);
            if (!vg3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = vg3Var.e;
                    if (zArr == null || zArr[i3]) {
                        sgc sgcVar2 = new sgc(37);
                        sgcVar2.d = (b << 24) | i3;
                        sgcVar2.H = (TLObject) vg3Var.c.get(i3);
                        sgcVar2.M(vg3Var.d[i3]);
                        sgcVar2.i = 1;
                        arrayList.add(sgcVar2);
                    }
                }
            }
        }
    }

    public final void V0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.j2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.EL.stream(this.S1).filter(new kn1(inputPeer, (byte) 1)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.k2 = false;
            this.l2 = true;
            S0();
        }
    }

    public final void W0() {
        if (this.l2) {
            S0();
        } else if (!this.k2) {
            this.k2 = true;
            vg3 vg3Var = this.a2;
            int i = vg3Var.g;
            this.j2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < vg3Var.g; i2++) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.peer = xi7.l1(this.P1);
                tL_messages_search.q = "";
                TLRPC.InputPeer k1 = xi7.k1((TLObject) vg3Var.c.get(i2));
                tL_messages_search.from_id = k1;
                tL_messages_search.flags |= 1;
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new fi(this, k1, i2, iArr, (byte) 3));
            }
        }
    }

    public final void X0() {
        boolean z;
        boolean z2;
        boolean z3 = this.X1;
        boolean z4 = false;
        vg3 vg3Var = this.c2;
        if (z3 && vg3Var.e()) {
            if (vg3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.v2 = z2;
        }
        if (this.X1 && vg3Var.e() && vg3Var.i == 0) {
            vg3Var.f();
        } else if (!this.X1 && vg3Var.e()) {
            boolean z5 = this.v2;
            if (vg3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                vg3Var.f();
            }
        }
        if (!this.X1 && vg3Var.e()) {
            if (vg3Var.i > 0) {
                z4 = true;
            }
            this.v2 = z4;
        }
    }

    @Override
    public final void Y() {
        Rect rect = bm.Q;
        hf9 hf9Var = this.j1;
        rect.set(0, 0, hf9Var.getMeasuredWidth(), hf9Var.getMeasuredHeight() - bm.M(34.0f));
        hf9Var.setClipBounds(rect);
    }

    public final void Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        vg3 vg3Var;
        boolean[] zArr;
        TL_communities.ParticipantJoinedChats participantJoinedChats;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.h2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.g2 && (participantJoinedChats = this.i2) != null && !participantJoinedChats.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            iwb iwbVar = this.H0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.i2.creator_chat_ids;
            rg3 rg3Var = new rg3(this, (byte) 6);
            qg3 qg3Var = new qg3(this, (byte) 0);
            Pattern pattern = dk.a;
            LinearLayout j2 = op9.j(context, 1);
            de[] deVarArr = new de[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
            String M0 = kh6.M0(2131751913, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(kh6.G(arrayList.size(), "CommunityBanWarningMessage", gi3.r(i3, j)));
            alertDialog$Builder.j(kh6.M0(2131753714, null), new m0(qg3Var, (byte) 13));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                de deVar2 = deVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = xi7.s1(i3).M0(l2);
                TLRPC.ChatFull N0 = xi7.s1(i3).N0(longValue);
                if (M02 == null) {
                    deVar = deVar2;
                } else {
                    m91 m91Var = new m91(iwbVar, context, z4);
                    ((TextView) m91Var.c).setText(gi3.l(M02));
                    TextView textView = (TextView) m91Var.d;
                    if (N0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = kh6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((lf0) m91Var.b).g(M02, new zc0(M02));
                    m91Var.setBackground(nwb.M0(z3));
                    m91Var.setOnClickListener(new xg(deVarArr, rg3Var, longValue, (byte) 0));
                    j2.addView(m91Var, k1f.o(-1, -2));
                    deVar = deVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            de deVar3 = deVar;
            deVarArr[z5 ? 1 : 0] = deVar3;
            deVar3.show();
            TextView textView2 = (TextView) deVar3.d(-1);
            if (textView2 != null) {
                lxb.X(textView2, nwb.q7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.W1;
        if (runnable != null) {
            runnable.run();
        }
        vg3 vg3Var2 = this.Z1;
        int i5 = vg3Var2.i;
        if (i5 > 0) {
            str = kh6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        vg3 vg3Var3 = this.c2;
        if (vg3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.X1;
            int i6 = vg3Var3.i;
            if (z6) {
                str = str.concat(kh6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(kh6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.r2;
        if (z7 && !this.t2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (vg3Var3.i > 0) {
            i = 2131624050;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748195;
        e eVar = this.n1;
        if (isEmpty) {
            m41 b0 = m41.b0(eVar);
            if (z2) {
                i7 = 2131746047;
            }
            lu2.u(null, i7, b0, i, 36);
        } else {
            m41 b02 = m41.b0(eVar);
            if (z2) {
                i7 = 2131746047;
            }
            b02.I(i, kh6.M0(i7, null), str).j();
        }
        if (j != 0 && this.g2) {
            xi7 s1 = xi7.s1(this.a);
            long j3 = this.Q1.id;
            b = 0;
            xq0 xq0Var = new xq0((byte) 0);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j3);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new tc((byte) 0), new uz(s1, j3, xq0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.S1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final wg3 b;

            {
                this.b = this;
            }

            public final Predicate and(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$and(this, predicate);
            }

            public final Predicate negate() {
                byte b2 = b;
                return Predicate$CC.$default$negate(this);
            }

            public final Predicate or(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override
            public final boolean test(Object obj) {
                byte b2 = b;
                wg3 wg3Var = this.b;
                pa7 pa7Var = (pa7) obj;
                switch (b2) {
                    case 0:
                        long j4 = wg3Var.T1;
                        TLRPC.Peer peer = pa7Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = pa7Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = wg3Var.T1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = pa7Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-wg3Var.T1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new h10((byte) 6)).collect(Collectors.toCollection(new ln1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final wg3 b;

            {
                this.b = this;
            }

            public final Predicate and(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$and(this, predicate);
            }

            public final Predicate negate() {
                byte b2 = b;
                return Predicate$CC.$default$negate(this);
            }

            public final Predicate or(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override
            public final boolean test(Object obj) {
                byte b2 = b;
                wg3 wg3Var = this.b;
                pa7 pa7Var = (pa7) obj;
                switch (b2) {
                    case 0:
                        long j4 = wg3Var.T1;
                        TLRPC.Peer peer = pa7Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = pa7Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = wg3Var.T1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = pa7Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-wg3Var.T1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new h10((byte) 6)).collect(Collectors.toCollection(new ln1((byte) 0)));
        TLRPC.Chat chat = this.P1;
        vg3 vg3Var4 = this.a2;
        if (z7) {
            if (!this.u2) {
                vg3Var4.b(new lw2(this, arrayList3, arrayList4, (byte) 6));
            }
            vg3Var = vg3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                vg3Var = vg3Var4;
                xi7.s1(this.a).X(arrayList3, null, null, -chat.id, this.U1, false, this.V1);
            } else {
                vg3Var = vg3Var4;
            }
            if (!arrayList4.isEmpty()) {
                xi7.s1(this.a).X(arrayList4, null, null, this.T1, this.U1, true, this.V1);
            }
        }
        vg3Var3.c(new rg3(this, (byte) 3));
        for (int i8 = 0; i8 < vg3Var2.g; i8++) {
            if (vg3Var2.d[i8] && ((zArr = vg3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) vg3Var2.c.get(i8);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                    public final wg3 b;

                    {
                        this.b = this;
                    }

                    public final Predicate and(Predicate predicate) {
                        byte b2 = b;
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final Predicate negate() {
                        byte b2 = b;
                        return Predicate$CC.$default$negate(this);
                    }

                    public final Predicate or(Predicate predicate) {
                        byte b2 = b;
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override
                    public final boolean test(Object obj) {
                        byte b2 = b;
                        wg3 wg3Var = this.b;
                        pa7 pa7Var = (pa7) obj;
                        switch (b2) {
                            case 0:
                                long j4 = wg3Var.T1;
                                TLRPC.Peer peer = pa7Var.k.peer_id;
                                if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                                    return false;
                                }
                                return true;
                            case 1:
                                TLRPC.Peer peer2 = pa7Var.k.peer_id;
                                if (peer2 == null) {
                                    return false;
                                }
                                long j5 = peer2.chat_id;
                                long j6 = wg3Var.T1;
                                if (j5 != (-j6) || j6 == 0) {
                                    return false;
                                }
                                return true;
                            default:
                                TLRPC.Peer peer3 = pa7Var.k.peer_id;
                                if (peer3 == null || peer3.chat_id == (-wg3Var.T1)) {
                                    return false;
                                }
                                return true;
                        }
                    }
                }).filter(new kn1(tLObject, (byte) 2)).map(new h10((byte) 6)).collect(Collectors.toCollection(new ln1((byte) 0)));
                if (z7 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = xi7.l1(chat);
                    tL_messages_reportReaction.user_id = xi7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = xi7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = xi7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = xi7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
        }
        if (this.q2) {
            vg3Var.b(new rg3(this, (byte) 0));
            return;
        }
        vg3Var.c(new rg3(this, (byte) 1));
        this.b2.c(new rg3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = xi7.s1(this.a).a4.edit();
        edit.putBoolean("delete_report", this.Z1.a());
        edit.putBoolean("delete_deleteAll", this.a2.a());
        if (!this.X1 && this.c2.a()) {
            z = true;
        } else {
            z = false;
        }
        edit.putBoolean("delete_ban", z);
        edit.apply();
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int w0 = nwb.w0(nwb.a7, this.H0);
        if (w0 != this.x2) {
            this.x2 = w0;
            o0(w0);
        }
    }

    @Override
    public final void show() {
        super.show();
        e41.e();
    }

    @Override
    public final boolean z0(View view, float f, float f2) {
        return !(view instanceof ln2);
    }
}
