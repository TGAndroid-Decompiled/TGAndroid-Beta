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
public final class wj3 extends k01 {
    public int A2;
    public ksc R1;
    public final TLRPC.Chat S1;
    public final TLRPC.Chat T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final vj3 c2;
    public final vj3 d2;
    public final vj3 e2;
    public final vj3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public TL_communities.ParticipantJoinedChats l2;
    public int[] m2;
    public boolean n2;
    public boolean o2;
    public final TLRPC.TL_chatBannedRights p2;
    public final TLRPC.TL_chatBannedRights q2;
    public final ArrayList r2;
    public boolean s2;
    public final boolean t2;
    public final boolean u2;
    public boolean v2;
    public boolean w2;
    public boolean x2;
    public boolean y2;
    public float z2;

    public wj3(org.telegram.ui.ActionBar.e r20, org.telegram.tgnet.TLRPC.Chat r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj3.<init>(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$Chat, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, this.q1.getClassGuid(), true, new pj3(this, (byte) 0), this.K0);
        this.R1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        boolean[] zArr;
        if (this.u2) {
            if (this.w2) {
                return on6.M0(2131751482, null);
            }
            if (this.x2) {
                return on6.M0(2131751464, null);
            }
            return on6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        iArr[0] = i;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (this.t2) {
                if (this.w2) {
                    for (int i2 : iArr2) {
                        iArr[0] = iArr[0] + i2;
                    }
                }
            } else {
                int i3 = 0;
                while (true) {
                    vj3 vj3Var = this.d2;
                    if (i3 >= vj3Var.g) {
                        break;
                    }
                    if (vj3Var.d[i3] && ((zArr = vj3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) vj3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.m2[i3];
                    }
                    i3++;
                }
            }
        }
        return on6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean T0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void U0(ArrayList arrayList, vj3 vj3Var) {
        boolean z;
        boolean e = vj3Var.e();
        int i = vj3Var.g;
        byte b = vj3Var.a;
        if (e) {
            boolean d = vj3Var.d();
            String str = vj3Var.b;
            boolean z2 = false;
            if (!d) {
                zqc A = zqc.A(b, str);
                if (vj3Var.i > 0) {
                    z2 = true;
                }
                A.N(z2);
                arrayList.add(A);
                return;
            }
            int i2 = vj3Var.i;
            if (i2 <= 0) {
                if (vj3Var.e != null) {
                    i2 = vj3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            zqc zqcVar = new zqc(36);
            zqcVar.d = b;
            zqcVar.m = str;
            zqcVar.p = valueOf;
            if (vj3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            zqcVar.N(z);
            zqcVar.f = vj3Var.f;
            zqcVar.E = new wd1(this, vj3Var, (byte) 29);
            arrayList.add(zqcVar);
            if (!vj3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = vj3Var.e;
                    if (zArr == null || zArr[i3]) {
                        zqc zqcVar2 = new zqc(37);
                        zqcVar2.d = (b << 24) | i3;
                        zqcVar2.H = (TLObject) vj3Var.c.get(i3);
                        zqcVar2.N(vj3Var.d[i3]);
                        zqcVar2.i = 1;
                        arrayList.add(zqcVar2);
                    }
                }
            }
        }
    }

    public final void V0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.m2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.EL.stream(this.V1).filter(new bo1(inputPeer, (byte) 1)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.n2 = false;
            this.o2 = true;
            S0();
        }
    }

    public final void W0() {
        if (this.o2) {
            S0();
        } else if (!this.n2) {
            this.n2 = true;
            vj3 vj3Var = this.d2;
            int i = vj3Var.g;
            this.m2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < vj3Var.g; i2++) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.peer = ep7.l1(this.S1);
                tL_messages_search.q = "";
                TLRPC.InputPeer k1 = ep7.k1((TLObject) vj3Var.c.get(i2));
                tL_messages_search.from_id = k1;
                tL_messages_search.flags |= 1;
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new gi(this, k1, i2, iArr, (byte) 3));
            }
        }
    }

    @Override
    public final void X() {
        Rect rect = cm.Q;
        bn9 bn9Var = this.m1;
        rect.set(0, 0, bn9Var.getMeasuredWidth(), bn9Var.getMeasuredHeight() - cm.M(34.0f));
        bn9Var.setClipBounds(rect);
    }

    public final void X0() {
        boolean z;
        boolean z2;
        boolean z3 = this.a2;
        boolean z4 = false;
        vj3 vj3Var = this.f2;
        if (z3 && vj3Var.e()) {
            if (vj3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.y2 = z2;
        }
        if (this.a2 && vj3Var.e() && vj3Var.i == 0) {
            vj3Var.f();
        } else if (!this.a2 && vj3Var.e()) {
            boolean z5 = this.y2;
            if (vj3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                vj3Var.f();
            }
        }
        if (!this.a2 && vj3Var.e()) {
            if (vj3Var.i > 0) {
                z4 = true;
            }
            this.y2 = z4;
        }
    }

    public final void Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        vj3 vj3Var;
        boolean[] zArr;
        TL_communities.ParticipantJoinedChats participantJoinedChats;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.k2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.j2 && (participantJoinedChats = this.l2) != null && !participantJoinedChats.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            f6c f6cVar = this.K0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            rj3 rj3Var = new rj3(this, (byte) 6);
            qj3 qj3Var = new qj3(this, (byte) 0);
            Pattern pattern = ek.a;
            LinearLayout k = le9.k(context, 1);
            ee[] eeVarArr = new ee[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
            String M0 = on6.M0(2131751914, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = cm.V2(on6.G(arrayList.size(), "CommunityBanWarningMessage", gl3.r(i3, j)));
            alertDialog$Builder.j(on6.M0(2131753715, null), new l0(qj3Var, (byte) 13));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.n(k);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                ee eeVar2 = eeVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = ep7.s1(i3).M0(l2);
                TLRPC.ChatFull N0 = ep7.s1(i3).N0(longValue);
                if (M02 == null) {
                    eeVar = eeVar2;
                } else {
                    ga1 ga1Var = new ga1(f6cVar, context, z4);
                    ((TextView) ga1Var.c).setText(gl3.l(M02));
                    TextView textView = (TextView) ga1Var.d;
                    if (N0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = on6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((xf0) ga1Var.b).g(M02, new ld0(M02));
                    ga1Var.setBackground(j6c.K0(z3));
                    ga1Var.setOnClickListener(new yg(eeVarArr, rj3Var, longValue, (byte) 0));
                    k.addView(ga1Var, zdf.o(-1, -2));
                    eeVar = eeVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            ee eeVar3 = eeVar;
            eeVarArr[z5 ? 1 : 0] = eeVar3;
            eeVar3.show();
            TextView textView2 = (TextView) eeVar3.d(-1);
            if (textView2 != null) {
                m7c.X(textView2, j6c.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        vj3 vj3Var2 = this.c2;
        int i5 = vj3Var2.i;
        if (i5 > 0) {
            str = on6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        vj3 vj3Var3 = this.f2;
        if (vj3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.a2;
            int i6 = vj3Var3.i;
            if (z6) {
                str = str.concat(on6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(on6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.u2;
        if (z7 && !this.w2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (vj3Var3.i > 0) {
            i = 2131624064;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748135;
        e eVar = this.q1;
        if (isEmpty) {
            d51 b0 = d51.b0(eVar);
            if (z2) {
                i7 = 2131745987;
            }
            xv2.v(null, i7, b0, i, 36);
        } else {
            d51 b02 = d51.b0(eVar);
            if (z2) {
                i7 = 2131745987;
            }
            b02.I(i, on6.M0(i7, null), str).j();
        }
        if (j != 0 && this.j2) {
            ep7 s1 = ep7.s1(this.a);
            long j2 = this.T1.id;
            b = 0;
            or0 or0Var = new or0((byte) 0);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j2);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new tc((byte) 0), new zz(s1, j2, or0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final wj3 b;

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
                wj3 wj3Var = this.b;
                ug7 ug7Var = (ug7) obj;
                switch (b2) {
                    case 0:
                        long j3 = wj3Var.W1;
                        TLRPC.Peer peer = ug7Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j3)) && j3 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = ug7Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j4 = peer2.chat_id;
                        long j5 = wj3Var.W1;
                        if (j4 != (-j5) || j5 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = ug7Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-wj3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new m10((byte) 6)).collect(Collectors.toCollection(new co1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final wj3 b;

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
                wj3 wj3Var = this.b;
                ug7 ug7Var = (ug7) obj;
                switch (b2) {
                    case 0:
                        long j3 = wj3Var.W1;
                        TLRPC.Peer peer = ug7Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j3)) && j3 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = ug7Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j4 = peer2.chat_id;
                        long j5 = wj3Var.W1;
                        if (j4 != (-j5) || j5 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = ug7Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-wj3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new m10((byte) 6)).collect(Collectors.toCollection(new co1((byte) 0)));
        TLRPC.Chat chat = this.S1;
        vj3 vj3Var4 = this.d2;
        if (z7) {
            if (!this.x2) {
                vj3Var4.b(new by2(this, arrayList3, arrayList4, (byte) 6));
            }
            vj3Var = vj3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                vj3Var = vj3Var4;
                ep7.s1(this.a).X(arrayList3, null, null, -chat.id, this.X1, false, this.Y1);
            } else {
                vj3Var = vj3Var4;
            }
            if (!arrayList4.isEmpty()) {
                ep7.s1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        vj3Var3.c(new rj3(this, (byte) 3));
        for (int i8 = 0; i8 < vj3Var2.g; i8++) {
            if (vj3Var2.d[i8] && ((zArr = vj3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) vj3Var2.c.get(i8);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                    public final wj3 b;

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
                        wj3 wj3Var = this.b;
                        ug7 ug7Var = (ug7) obj;
                        switch (b2) {
                            case 0:
                                long j3 = wj3Var.W1;
                                TLRPC.Peer peer = ug7Var.k.peer_id;
                                if ((peer == null || peer.chat_id == (-j3)) && j3 != 0) {
                                    return false;
                                }
                                return true;
                            case 1:
                                TLRPC.Peer peer2 = ug7Var.k.peer_id;
                                if (peer2 == null) {
                                    return false;
                                }
                                long j4 = peer2.chat_id;
                                long j5 = wj3Var.W1;
                                if (j4 != (-j5) || j5 == 0) {
                                    return false;
                                }
                                return true;
                            default:
                                TLRPC.Peer peer3 = ug7Var.k.peer_id;
                                if (peer3 == null || peer3.chat_id == (-wj3Var.W1)) {
                                    return false;
                                }
                                return true;
                        }
                    }
                }).filter(new bo1(tLObject, (byte) 2)).map(new m10((byte) 6)).collect(Collectors.toCollection(new co1((byte) 0)));
                if (z7 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = ep7.l1(chat);
                    tL_messages_reportReaction.user_id = ep7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = ep7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = ep7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = ep7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
        }
        if (this.t2) {
            vj3Var.b(new rj3(this, (byte) 0));
            return;
        }
        vj3Var.c(new rj3(this, (byte) 1));
        this.e2.c(new rj3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = ep7.s1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        if (!this.a2 && this.f2.a()) {
            z = true;
        } else {
            z = false;
        }
        edit.putBoolean("delete_ban", z);
        edit.apply();
        super.dismiss();
    }

    @Override
    public final void k0() {
        super.k0();
        int u0 = j6c.u0(j6c.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            n0(u0);
        }
    }

    @Override
    public final void show() {
        super.show();
        w41.e();
    }

    @Override
    public final boolean y0(View view, float f, float f2) {
        return !(view instanceof ap2);
    }
}
