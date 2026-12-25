package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
public final class zp5 extends jwc {
    public final yp5 M1;
    public int N1;
    public final TLRPC.Chat O1;
    public final TLRPC.ChatFull P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final jv6 T1;
    public final jv6 U1;
    public boolean V1;
    public boolean W1;
    public final jv6 X1;
    public final HashSet Y1;
    public yi5 Z1;
    public boolean a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;

    public zp5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, jv6 jv6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new jv6();
        this.U1 = new jv6();
        this.r0 = (byte) 75;
        this.O1 = chat;
        this.P1 = chatFull;
        this.X1 = jv6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new cp4(this, (byte) 7));
        yp5 yp5Var = new yp5(this, context);
        this.M1 = yp5Var;
        this.n1 = yp5Var;
        bda bdaVar = this.m1;
        vp5 vp5Var = new vp5(this, context);
        this.o1 = vp5Var;
        bdaVar.setAdapter(vp5Var);
        if (!this.V1) {
            this.S1 = false;
            J0();
        }
        K0();
        D0(0.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        ul5 ul5Var = this.Z1.a;
        if (!ul5Var.p2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                ul5Var.g1(ul5Var.x3, null, n7Var, true);
            } else {
                ul5Var.g1(ul5Var.x3, null, n7Var, false);
            }
        }
    }

    @Override
    public final void C0(String str) {
        yp5 yp5Var = this.M1;
        wca wcaVar = yp5Var.d;
        zp5 zp5Var = yp5Var.x;
        wp5 wp5Var = yp5Var.e;
        if (wp5Var != null) {
            cn.r(wp5Var);
            yp5Var.e = null;
        }
        wcaVar.f(null, null);
        TLRPC.Chat chat = zp5Var.O1;
        bda bdaVar = zp5Var.m1;
        wcaVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            zp5Var.s1.e(true, true);
            bdaVar.a2 = false;
            bdaVar.b2 = false;
            yp5Var.f();
            bdaVar.a2 = true;
            bdaVar.b2 = false;
            yp5Var.h = true;
            int i = yp5Var.n + 1;
            yp5Var.n = i;
            wp5 wp5Var2 = new wp5(yp5Var, str, i, (byte) 0);
            yp5Var.e = wp5Var2;
            cn.h3(wp5Var2, 300L);
            zn9 adapter = bdaVar.getAdapter();
            tn9 tn9Var = zp5Var.n1;
            if (adapter != tn9Var) {
                bdaVar.setAdapter(tn9Var);
                return;
            }
            return;
        }
        yp5Var.n = -1;
    }

    @Override
    public final void G0() {
        this.B1 = d7c.yh;
        this.C1 = d7c.Ng;
        this.D1 = d7c.Og;
        this.E1 = d7c.ch;
        this.F1 = d7c.Wg;
        this.G1 = d7c.Xg;
        this.H1 = d7c.Ug;
        this.I1 = d7c.ah;
        this.J1 = d7c.Vg;
    }

    public final void I0() {
        if (!this.a2) {
            return;
        }
        ArrayList arrayList = h03.r(this.a).i0;
        ArrayList arrayList2 = this.R1;
        arrayList2.addAll(arrayList);
        long j = yuc.h(this.a).n;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLObject tLObject = (TLObject) arrayList2.get(i);
            if (tLObject instanceof TLRPC.TL_contact) {
                long j2 = ((TLRPC.TL_contact) tLObject).user_id;
                if (j2 == j || this.X1.h(j2) >= 0 || this.Y1.contains(Long.valueOf(j2))) {
                    arrayList2.remove(i);
                    i--;
                    size--;
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new jz2(cq7.w1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void J0() {
        jv6 jv6Var;
        TLRPC.Chat chat = this.O1;
        boolean T = fh2.T(chat);
        TLRPC.ChatFull chatFull = this.P1;
        if (!T) {
            this.V1 = false;
            ArrayList arrayList = this.Q1;
            arrayList.clear();
            this.R1.clear();
            jv6 jv6Var2 = this.T1;
            jv6Var2.b();
            this.U1.b();
            if (chatFull != null) {
                long j = yuc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((jv6Var = this.X1) == null || jv6Var.h(j2) < 0)) {
                        TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(chatParticipant.user_id));
                        if (!lvc.z(b2) && !b2.bot) {
                            arrayList.add(chatParticipant);
                            jv6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.a2 = true;
                    I0();
                }
            }
            K0();
            tn9 tn9Var = this.o1;
            if (tn9Var != null) {
                tn9Var.f();
                return;
            }
            return;
        }
        this.V1 = true;
        plb plbVar = this.s1;
        if (plbVar != null) {
            plbVar.e(true, false);
        }
        tn9 tn9Var2 = this.o1;
        if (tn9Var2 != null) {
            tn9Var2.f();
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = cq7.k1(chat);
        if (chatFull != null && chatFull.participants_count <= 200) {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        } else if (!this.S1) {
            this.N1 = 2;
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
            this.S1 = true;
            J0();
        } else {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        }
        tLMethod_channels_getParticipants.filter.q = "";
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_getParticipants, new o34(this, tLMethod_channels_getParticipants, (byte) 12));
    }

    public final void K0() {
        this.b2 = -1;
        this.d2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.c2 = -1;
        boolean z = true;
        this.k2 = 1;
        TLRPC.Chat chat = this.O1;
        if (fh2.t0(chat) || fh2.y(3, chat)) {
            int i = this.k2;
            this.k2 = i + 1;
            this.b2 = i;
        }
        if (!this.V1 || this.W1) {
            ArrayList arrayList = this.R1;
            if (!arrayList.isEmpty()) {
                int i2 = this.k2;
                int i3 = i2 + 1;
                this.k2 = i3;
                this.f2 = i2;
                this.g2 = i3;
                int size = arrayList.size() + i3;
                this.k2 = size;
                this.h2 = size;
            } else {
                z = false;
            }
            ArrayList arrayList2 = this.Q1;
            if (!arrayList2.isEmpty()) {
                if (z) {
                    int i4 = this.k2;
                    this.k2 = i4 + 1;
                    this.i2 = i4;
                }
                int i5 = this.k2;
                this.d2 = i5;
                int size2 = arrayList2.size() + i5;
                this.k2 = size2;
                this.e2 = size2;
            }
        }
        if (this.V1) {
            int i6 = this.k2;
            this.k2 = i6 + 1;
            this.j2 = i6;
        }
        int i7 = this.k2;
        this.k2 = i7 + 1;
        this.c2 = i7;
    }
}
