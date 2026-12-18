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
public final class wo5 extends fvc {
    public final vo5 M1;
    public int N1;
    public final TLRPC.Chat O1;
    public final TLRPC.ChatFull P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final cu6 T1;
    public final cu6 U1;
    public boolean V1;
    public boolean W1;
    public final cu6 X1;
    public final HashSet Y1;
    public vh5 Z1;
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

    public wo5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, cu6 cu6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new cu6();
        this.U1 = new cu6();
        this.r0 = (byte) 75;
        this.O1 = chat;
        this.P1 = chatFull;
        this.X1 = cu6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new qo4(this, (byte) 6));
        vo5 vo5Var = new vo5(this, context);
        this.M1 = vo5Var;
        this.n1 = vo5Var;
        mca mcaVar = this.m1;
        so5 so5Var = new so5(this, context);
        this.o1 = so5Var;
        mcaVar.setAdapter(so5Var);
        if (!this.V1) {
            this.S1 = false;
            I0();
        }
        J0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        vo5 vo5Var = this.M1;
        ica icaVar = vo5Var.d;
        wo5 wo5Var = vo5Var.x;
        to5 to5Var = vo5Var.e;
        if (to5Var != null) {
            cm.r(to5Var);
            vo5Var.e = null;
        }
        icaVar.f(null, null);
        TLRPC.Chat chat = wo5Var.O1;
        mca mcaVar = wo5Var.m1;
        icaVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            wo5Var.s1.e(true, true);
            mcaVar.a2 = false;
            mcaVar.b2 = false;
            vo5Var.f();
            mcaVar.a2 = true;
            mcaVar.b2 = false;
            vo5Var.h = true;
            int i = vo5Var.n + 1;
            vo5Var.n = i;
            to5 to5Var2 = new to5(vo5Var, str, i, (byte) 0);
            vo5Var.e = to5Var2;
            cm.g3(to5Var2, 300L);
            gn9 adapter = mcaVar.getAdapter();
            an9 an9Var = wo5Var.n1;
            if (adapter != an9Var) {
                mcaVar.setAdapter(an9Var);
                return;
            }
            return;
        }
        vo5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.B1 = j6c.yh;
        this.C1 = j6c.Ng;
        this.D1 = j6c.Og;
        this.E1 = j6c.ch;
        this.F1 = j6c.Wg;
        this.G1 = j6c.Xg;
        this.H1 = j6c.Ug;
        this.I1 = j6c.ah;
        this.J1 = j6c.Vg;
    }

    public final void H0() {
        if (!this.a2) {
            return;
        }
        ArrayList arrayList = gz2.r(this.a).i0;
        ArrayList arrayList2 = this.R1;
        arrayList2.addAll(arrayList);
        long j = ztc.h(this.a).n;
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
        Collections.sort(arrayList2, new iy2(ep7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void I0() {
        cu6 cu6Var;
        TLRPC.Chat chat = this.O1;
        boolean T = dg2.T(chat);
        TLRPC.ChatFull chatFull = this.P1;
        if (!T) {
            this.V1 = false;
            ArrayList arrayList = this.Q1;
            arrayList.clear();
            this.R1.clear();
            cu6 cu6Var2 = this.T1;
            cu6Var2.b();
            this.U1.b();
            if (chatFull != null) {
                long j = ztc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((cu6Var = this.X1) == null || cu6Var.h(j2) < 0)) {
                        TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!muc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            cu6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.a2 = true;
                    H0();
                }
            }
            J0();
            an9 an9Var = this.o1;
            if (an9Var != null) {
                an9Var.f();
                return;
            }
            return;
        }
        this.V1 = true;
        rkb rkbVar = this.s1;
        if (rkbVar != null) {
            rkbVar.e(true, false);
        }
        an9 an9Var2 = this.o1;
        if (an9Var2 != null) {
            an9Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ep7.i1(chat);
        if (chatFull != null && chatFull.participants_count <= 200) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        } else if (!this.S1) {
            this.N1 = 2;
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
            this.S1 = true;
            I0();
        } else {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        }
        tL_channels_getParticipants.filter.q = "";
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new i24(this, tL_channels_getParticipants, (byte) 11));
    }

    public final void J0() {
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
        if (dg2.t0(chat) || dg2.y(3, chat)) {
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

    @Override
    public final void y0(MotionEvent motionEvent, n7 n7Var) {
        rk5 rk5Var = this.Z1.a;
        if (!rk5Var.p2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                rk5Var.f1(rk5Var.x3, null, n7Var, true);
            } else {
                rk5Var.f1(rk5Var.x3, null, n7Var, false);
            }
        }
    }
}
