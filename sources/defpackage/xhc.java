package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class xhc extends d6 {
    public final Context a;
    public final lic b;

    public xhc(lic licVar, Context context) {
        this.b = licVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        khc khcVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        iic iicVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        lic licVar = this.b;
        khc khcVar2 = licVar.s;
        ArrayList arrayList = licVar.b;
        HashSet hashSet = licVar.e0;
        long j = licVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                licVar.L0();
                return;
            } else {
                licVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                khc khcVar3 = licVar.getMessagesController().m4;
                khcVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = khcVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                khcVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new u2a(khcVar3, (byte) 16));
                licVar.M = true;
                zw1 zw1Var = new zw1(ny6.i(j, "chat_id"));
                zw1Var.Pa = true;
                licVar.presentFragment(zw1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = licVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = licVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    cu6 cu6Var = new cu6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            cu6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) licVar).currentAccount;
                    vhc vhcVar = new vhc(this, this.a, i2, cu6Var, N0.id, licVar, j2);
                    vhcVar.e2 = new o22(this, j2, (byte) 15);
                    vhcVar.show();
                    return;
                }
                return;
            case 3:
                qgc m0 = qgc.m0(j, 0L);
                licVar.presentFragment(m0);
                cm.g3(new lgc(m0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    licVar.G0 = true;
                    licVar.R0 = true;
                    khc khcVar4 = licVar.s;
                    long j3 = licVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        khcVar = khcVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        khcVar = khcVar4;
                        i3 = intValue;
                        z = false;
                    }
                    khcVar.t(j3, i3, z, licVar);
                }
                licVar.L0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    licVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), licVar.F0);
                }
                licVar.L0();
                return;
            case 7:
                licVar.M0(hashSet, new stb(this, (byte) 23));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = khcVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        licVar.getMessagesController().w3(-j, f.id);
                        ep7 messagesController = licVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        licVar.getMessagesStorage().j2(f.top_message, 0, licVar.a, f.id);
                    }
                }
                licVar.L0();
                return;
            case 9:
            case 10:
                licVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    khcVar2.z(intValue2, j, z2);
                }
                licVar.L0();
                return;
            case 11:
                TLRPC.Chat M0 = licVar.getMessagesController().M0(Long.valueOf(j));
                ek.r(licVar, false, M0, null, false, true, false, false, new g8a(this, M0, (byte) 18));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < licVar.R.getChildCount()) {
                        View childAt = licVar.R.getChildAt(i9);
                        if ((childAt instanceof iic) && (tL_forumTopic = (iicVar = (iic) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        iicVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((eic) arrayList.get(i5)).c != null && ((eic) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((eic) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (licVar.y <= 0) {
                        licVar.I = true;
                        licVar.H = (byte) 2;
                    }
                    licVar.getMessagesController().m4.A(1, j, tL_forumTopic2.hidden);
                    if (iicVar != null) {
                        licVar.g1 = iicVar;
                    }
                    int i10 = jic.s3;
                    licVar.R.I1(!tL_forumTopic2.hidden, iicVar);
                    licVar.h1(true, true);
                    if (iicVar != null) {
                        iicVar.setTopicIcon(iicVar.f5);
                    }
                }
                licVar.L0();
                return;
            case 14:
                if (dg2.N(licVar.getMessagesController().M0(Long.valueOf(j)))) {
                    kq0 kq0Var = new kq0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = licVar.b0;
                    kq0Var.X = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        kq0Var.getMessagesController().G0().b(kq0Var.V, kq0Var.X, new bq0(kq0Var, (byte) 0));
                    }
                    licVar.presentFragment(kq0Var);
                    return;
                }
                licVar.getNotificationCenter().k(v18.q3, Long.valueOf(-j));
                return;
            case 15:
                or9.A0(-j, licVar);
                return;
            default:
                return;
        }
    }
}
