package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class wr1 extends d6 {
    public final Context a;
    public final gw1 b;

    public wr1(gw1 gw1Var, Context context) {
        this.b = gw1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        boolean z3;
        boolean z4;
        int i2;
        ayb aybVar;
        int i3;
        int i4;
        boolean z5;
        long j;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        boolean z6;
        TLRPC.User user2;
        a aVar;
        uac uacVar;
        gw1 gw1Var = this.b;
        SparseArray[] sparseArrayArr = gw1Var.q6;
        SparseArray[] sparseArrayArr2 = gw1Var.p6;
        SparseArray[] sparseArrayArr3 = gw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (uacVar = gw1Var.n0) != null && uacVar.y > 0.0f) {
            uacVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!gw1Var.Ed.f) {
                aVar = ((e) gw1Var).actionBar;
                if (aVar.C()) {
                    gw1Var.K5(false);
                    return;
                } else if (gw1Var.g4 == 5 && (gw1Var.M6.isEmpty() || gw1Var.s4 == 0)) {
                    gw1Var.sc();
                    return;
                } else if (gw1Var.g4 == 6 && gw1Var.a0.B()) {
                    gw1Var.Wb(new Runnable(this) {
                        public final wr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            wr1 wr1Var = this.b;
                            switch (b) {
                                case 0:
                                    wr1Var.b.finishFragment();
                                    return;
                                default:
                                    gw1 gw1Var2 = wr1Var.b;
                                    Intent intent = new Intent(gw1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", gw1Var2.e4.link);
                                    gw1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!gw1Var.i5(true, true)) {
                    gw1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            gw1Var.Ga();
        } else if (i == 59) {
            if (gw1Var.getUserConfig().e() == gw1Var.l6) {
                gw1Var.getMessagesController().c5(true);
                gw1Var.p1.e(false, true);
                return;
            }
            b9c b9cVar = gw1Var.getMessagesController().j4;
            b9cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = b9cVar.getMessagesController().h1(-gw1Var.l6);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            b9cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new vv9(b9cVar, (byte) 16));
            bac.N0(gw1Var);
        } else {
            String str = null;
            bb7 bb7Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (gw1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        bb7 bb7Var2 = (bb7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((user2 = gw1Var.f) == null || !user2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) gw1.X6(j3, bb7Var2, z6));
                        j3 = bb7Var2.a1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    bm.g(spannableStringBuilder);
                    gw1Var.h6();
                    gw1Var.N3.j(58, 0L, null);
                }
                gw1Var.K5(false);
            } else if (i == 12) {
                if (gw1Var.getParentActivity() != null) {
                    gw1Var.S5(null, null, false);
                }
            } else if (i == 11) {
                gw1Var.na(true);
            } else if (i == 69) {
                gw1Var.Qb();
            } else if (i == 70) {
                TLRPC.Chat chat = gw1Var.e;
                if (chat != null) {
                    gw1Var.presentFragment(gw1.da(-chat.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = gw1Var.l6;
                if (bf2.p0(gw1Var.e)) {
                    i8 = ((e) gw1Var).currentAccount;
                    if (bf2.A(i8, gw1Var.e, 24)) {
                        j4 = gw1Var.s4;
                        j2 = gw1Var.l6;
                        long j5 = j4;
                        i7 = ((e) gw1Var).currentAccount;
                        e7b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) gw1Var).currentAccount;
                e7b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = gw1Var.l6;
                if (bf2.p0(gw1Var.e)) {
                    i6 = ((e) gw1Var).currentAccount;
                    if (bf2.A(i6, gw1Var.e, 24)) {
                        j6 = gw1Var.s4;
                        j = gw1Var.l6;
                        long j7 = j6;
                        i5 = ((e) gw1Var).currentAccount;
                        e7b.v(i5, false).z(j7, j, new no1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) gw1Var).currentAccount;
                e7b.v(i5, false).z(j72, j, new no1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (gw1Var.Yb == null) {
                    gw1Var.wc();
                } else {
                    gw1Var.G7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((bb7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (gw1Var.x6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                gw1Var.y7();
                gw1Var.hd(0, true);
                gw1Var.Hd(false);
                MediaController.d0(gw1Var.getParentActivity(), gw1Var.getAccountInstance(), arrayList2, new ur1((byte) 0, this, z5));
            } else if (i == 13) {
                if (gw1Var.getParentActivity() != null) {
                    gw1Var.showDialog(dk.S(gw1Var.getParentActivity(), gw1Var.h, gw1Var.Ga).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (gw1Var.f != null && gw1Var.getParentActivity() != null) {
                        TextView textView = gw1Var.a2;
                        if (textView != null && textView.getTag() != null) {
                            gw1Var.Rb(((Integer) gw1Var.a2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", gw1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        gw1Var.presentFragment(new tw2(bundle));
                    }
                } else if (i == 18) {
                    gw1Var.Gc(false);
                } else if (i == 24) {
                    try {
                        qy6 mediaDataController = gw1Var.getMediaDataController();
                        long j8 = gw1Var.f.id;
                        Pattern pattern = qy6.U1;
                        mediaDataController.z0(j8, 0, null);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                } else if (i == 29) {
                    if (bf2.N(gw1Var.e)) {
                        up0 up0Var = new up0(gw1Var.l6);
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = gw1Var.S1;
                        up0Var.U = tL_premium_boostsStatus;
                        if (tL_premium_boostsStatus != null) {
                            up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                        }
                        gw1Var.presentFragment(up0Var);
                        return;
                    }
                    gw1Var.getNotificationCenter().k(sv7.q3, Long.valueOf(gw1Var.l6));
                } else if (i == 21) {
                    int i14 = pk9.r1;
                    int currentAccount = gw1Var.getCurrentAccount();
                    Activity parentActivity = gw1Var.getParentActivity();
                    long a = gw1Var.a();
                    if (parentActivity != null) {
                        pk9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            bb7 bb7Var3 = (bb7) sparseArrayArr[i15].valueAt(i16);
                            gw1Var.getMediaDataController().d(2, bb7Var3, bb7Var3.F0(), (int) (System.currentTimeMillis() / 1000), !gw1Var.r6);
                        }
                    }
                    gw1Var.K5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (bb7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            bb7Var = (bb7) gw1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (bb7Var != null && bb7Var.E4()) {
                        gw1Var.v5 = bb7Var;
                        gw1Var.Qa(109);
                    } else {
                        gw1Var.Bc(bb7Var, false);
                    }
                    gw1Var.y7();
                    gw1Var.hd(0, true);
                    gw1Var.Hd(false);
                } else if (i == 64) {
                    i3 = ((e) gw1Var).currentAccount;
                    da9 c = ea9.f(i3).c(gw1Var.c7());
                    Activity parentActivity2 = gw1Var.getParentActivity();
                    i4 = ((e) gw1Var).currentAccount;
                    aa9.i0(parentActivity2, i4, gw1Var.f4, c, gw1Var.getResourceProvider(), new y0(this, c, (byte) 25));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, gw1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(ii6.M0(2131753938, null), 2131231501, null);
                    c8Var.setOnClickListener(new x81(this, (byte) 9));
                    t7 t7Var = gw1Var.j0;
                    r6 r6Var = gw1Var.g0;
                    r6Var.a();
                    t7Var.U(c8Var, r6Var.m);
                } else if (i == 30) {
                    gw1Var.getSendMessagesHelper().q0(pga.b("/help", gw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    gw1Var.getSendMessagesHelper().q0(pga.b("/settings", gw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (gw1Var.f8()) {
                        str = "";
                    }
                    gw1Var.ya(str);
                } else if (i == 62) {
                    gw1Var.getMessagesController().l4.K(gw1Var.a(), false, true);
                    if (!gw1Var.getMessagesController().l4.L(gw1Var.a(), true)) {
                        gw1Var.Ad(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        gw1Var.Yb();
                    } else if (i == 60) {
                        if (gw1Var.r4 != null) {
                            b9c b9cVar2 = gw1Var.getMessagesController().j4;
                            long j9 = gw1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = gw1Var.r4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            b9cVar2.z(i19, j9, true);
                            gw1Var.Bd();
                            gw1Var.Oc(false);
                            gw1Var.Ad(true);
                        }
                    } else if (i == 61) {
                        bac.N0(gw1Var);
                    } else if (i == 65) {
                        bm.g(gw1Var.e4.link);
                        m41.b0(LaunchActivity.Q()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final wr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                wr1 wr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        wr1Var.b.finishFragment();
                                        return;
                                    default:
                                        gw1 gw1Var2 = wr1Var.b;
                                        Intent intent = new Intent(gw1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", gw1Var2.e4.link);
                                        gw1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (gw1Var.a0.B()) {
                            gw1Var.Wb(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = gw1Var.getParentActivity();
                        i2 = ((e) gw1Var).currentAccount;
                        TL_account.TL_businessChatLink tL_businessChatLink = gw1Var.e4;
                        aybVar = ((e) gw1Var).resourceProvider;
                        w51.h0(parentActivity3, i2, tL_businessChatLink, aybVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
                        String M0 = ii6.M0(2131752682, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = ii6.M0(2131752683, null);
                        alertDialog$Builder.j(ii6.M0(2131745963, null), new ff1(this, (byte) 7));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        gw1Var.showDialog(deVar);
                        TextView textView2 = (TextView) deVar.d(-1);
                        if (textView2 != null) {
                            gzb.X(textView2, eyb.k7, gw1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (gw1Var.h8() && gw1Var.B6() != null) {
                            bm.w1(gw1Var.m1);
                            gw1Var.n0.requestLayout();
                            uac uacVar2 = gw1Var.n0;
                            uacVar2.n();
                            uacVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        h8c g0 = h8c.g0(-gw1Var.l6, 0L);
                        g0.E = gw1Var;
                        gw1Var.presentFragment(g0);
                    } else if (i == 888) {
                        gw1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = o.d1;
                        m41.b0(gw1Var).t("No rich message copied", null).j();
                    }
                } else if (gw1Var.f != null && gw1Var.getParentActivity() != null) {
                    TLRPC.User user3 = gw1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TLRPC.UserFull userFull = gw1Var.t8;
                    if (userFull != null && userFull.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    jvc.m(user3, z3, z4, gw1Var.getParentActivity(), gw1Var.getMessagesController().Y1(gw1Var.f.id), gw1Var.getAccountInstance());
                }
            } else if (gw1Var.getParentActivity() != null) {
                if (i == 15 && bf2.p0(gw1Var.e)) {
                    if (gw1Var.s4 != 0 && (X1 = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.s4))) != null) {
                        dk.q(gw1Var, -1, X1, gw1Var.e, true, new q11(this, X1, (byte) 17), gw1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                TLRPC.ChatFull chatFull2 = gw1Var.s8;
                if (chatFull2 != null && chatFull2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26 && (i != 15 || gw1Var.h != null || (((user = gw1Var.f) == null || tlc.D(user) || tlc.z(gw1Var.f)) && ((chatFull = gw1Var.s8) == null || !chatFull.can_delete_channel)))) {
                    if (i == 15) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    TLRPC.Chat chat2 = gw1Var.e;
                    boolean z8 = z2;
                    TLRPC.User user4 = gw1Var.f;
                    if (gw1Var.h == null) {
                        z7 = false;
                    }
                    dk.r(gw1Var, z8, chat2, user4, z7, true, false, z, new qh(this, i, z));
                    return;
                }
                boolean z9 = z;
                dk.q(gw1Var, -1, gw1Var.f, gw1Var.e, z9, new vr1(this, z9), gw1Var.getResourceProvider());
            }
        }
    }
}
