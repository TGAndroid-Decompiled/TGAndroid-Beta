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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class xr1 extends c6 {
    public final Context a;
    public final yv1 b;

    public xr1(yv1 yv1Var, Context context) {
        this.b = yv1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        k2d k2dVar;
        dxb dxbVar;
        k2d b2;
        boolean z3;
        boolean z4;
        int i2;
        ule uleVar;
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
        k2d k2dVar2;
        a aVar;
        rye ryeVar;
        yv1 yv1Var = this.b;
        SparseArray[] sparseArrayArr = yv1Var.v6;
        SparseArray[] sparseArrayArr2 = yv1Var.u6;
        SparseArray[] sparseArrayArr3 = yv1Var.t6;
        if (i != -2 && i != 75 && i != -1 && (ryeVar = yv1Var.r0) != null && ryeVar.y > 0.0f) {
            ryeVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!yv1Var.Nd.f) {
                aVar = ((e) yv1Var).actionBar;
                if (aVar.D()) {
                    yv1Var.S5(false);
                    return;
                } else if (yv1Var.k4 == 5 && (yv1Var.R6.isEmpty() || yv1Var.w4 == 0)) {
                    yv1Var.Kc();
                    return;
                } else if (yv1Var.k4 == 6 && yv1Var.e0.C()) {
                    yv1Var.oc(new Runnable(this) {
                        public final xr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            xr1 xr1Var = this.b;
                            switch (b) {
                                case 0:
                                    xr1Var.b.finishFragment();
                                    return;
                                default:
                                    yv1 yv1Var2 = xr1Var.b;
                                    Intent intent = new Intent(yv1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", yv1Var2.i4.link);
                                    yv1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!yv1Var.q5(true, true)) {
                    yv1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            yv1Var.Ua();
        } else if (i == 59) {
            if (yv1Var.getUserConfig().e() == yv1Var.q6) {
                yv1Var.getMessagesController().g5(true);
                yv1Var.t1.e(false, true);
                return;
            }
            wwe wweVar = yv1Var.getMessagesController().m4;
            wweVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.channel = wweVar.getMessagesController().j1(-yv1Var.q6);
            tLMethod.enabled = false;
            wweVar.getConnectionsManager().sendRequest(tLMethod, new dra(wweVar, (byte) 13));
            xxe.U0(yv1Var);
        } else {
            String str = null;
            dc7 dc7Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (yv1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        dc7 dc7Var2 = (dc7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((k2dVar2 = yv1Var.f) == null || !k2dVar2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) yv1.i7(j3, dc7Var2, z6));
                        j3 = dc7Var2.d1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    nm.g(spannableStringBuilder);
                    yv1Var.o6();
                    yv1Var.R3.j(58, 0L, null);
                }
                yv1Var.S5(false);
            } else if (i == 12) {
                if (yv1Var.getParentActivity() != null) {
                    yv1Var.a6(null, null, false);
                }
            } else if (i == 11) {
                yv1Var.Ba(true);
            } else if (i == 69) {
                yv1Var.hc();
            } else if (i == 70) {
                bxb bxbVar = yv1Var.e;
                if (bxbVar != null) {
                    yv1Var.presentFragment(yv1.ra(-bxbVar.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = yv1Var.q6;
                if (qe2.p0(yv1Var.e)) {
                    i8 = ((e) yv1Var).currentAccount;
                    if (qe2.A(i8, yv1Var.e, 24)) {
                        j4 = yv1Var.w4;
                        j2 = yv1Var.q6;
                        long j5 = j4;
                        i7 = ((e) yv1Var).currentAccount;
                        h7b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) yv1Var).currentAccount;
                h7b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = yv1Var.q6;
                if (qe2.p0(yv1Var.e)) {
                    i6 = ((e) yv1Var).currentAccount;
                    if (qe2.A(i6, yv1Var.e, 24)) {
                        j6 = yv1Var.w4;
                        j = yv1Var.q6;
                        long j7 = j6;
                        i5 = ((e) yv1Var).currentAccount;
                        h7b.v(i5, false).z(j7, j, new ro1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) yv1Var).currentAccount;
                h7b.v(i5, false).z(j72, j, new ro1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (yv1Var.fc == null) {
                    yv1Var.Oc();
                } else {
                    yv1Var.S7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((dc7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (yv1Var.C6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                yv1Var.K7();
                yv1Var.Bd(0, true);
                yv1Var.be(false);
                MediaController.d0(yv1Var.getParentActivity(), yv1Var.getAccountInstance(), arrayList2, new wr1(this, z5, (byte) 0));
            } else if (i == 13) {
                if (yv1Var.getParentActivity() != null) {
                    yv1Var.showDialog(qk.S(yv1Var.getParentActivity(), yv1Var.h, yv1Var.Na).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (yv1Var.f != null && yv1Var.getParentActivity() != null) {
                        TextView textView = yv1Var.e2;
                        if (textView != null && textView.getTag() != null) {
                            yv1Var.ic(((Integer) yv1Var.e2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", yv1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        yv1Var.presentFragment(new cw2(bundle));
                    }
                } else if (i == 18) {
                    yv1Var.Zc(false);
                } else if (i == 24) {
                    try {
                        zz6 mediaDataController = yv1Var.getMediaDataController();
                        long j8 = yv1Var.f.id;
                        Pattern pattern = zz6.X1;
                        mediaDataController.A0(j8, 0, null);
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                } else if (i == 29) {
                    if (qe2.N(yv1Var.e)) {
                        hq0 hq0Var = new hq0(yv1Var.q6);
                        ujd ujdVar = yv1Var.W1;
                        hq0Var.X = ujdVar;
                        if (ujdVar != null) {
                            hq0Var.getMessagesController().I0().b(hq0Var.V, hq0Var.X, new aq0(hq0Var, (byte) 0));
                        }
                        yv1Var.presentFragment(hq0Var);
                        return;
                    }
                    yv1Var.getNotificationCenter().k(ex7.t3, Long.valueOf(yv1Var.q6));
                } else if (i == 21) {
                    int i14 = ml9.u1;
                    int currentAccount = yv1Var.getCurrentAccount();
                    Activity parentActivity = yv1Var.getParentActivity();
                    long a = yv1Var.a();
                    if (parentActivity != null) {
                        ml9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            dc7 dc7Var3 = (dc7) sparseArrayArr[i15].valueAt(i16);
                            yv1Var.getMediaDataController().d(2, dc7Var3, dc7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !yv1Var.w6);
                        }
                    }
                    yv1Var.S5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (dc7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            dc7Var = (dc7) yv1Var.L6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (dc7Var != null && dc7Var.Q4()) {
                        yv1Var.A5 = dc7Var;
                        yv1Var.eb(109);
                    } else {
                        yv1Var.Uc(dc7Var, false);
                    }
                    yv1Var.K7();
                    yv1Var.Bd(0, true);
                    yv1Var.be(false);
                } else if (i == 64) {
                    i3 = ((e) yv1Var).currentAccount;
                    ib9 c = jb9.f(i3).c(yv1Var.n7());
                    Activity parentActivity2 = yv1Var.getParentActivity();
                    i4 = ((e) yv1Var).currentAccount;
                    fb9.p0(parentActivity2, i4, yv1Var.j4, c, yv1Var.getResourceProvider(), new x0(this, c, (byte) 25));
                } else if (i == 14) {
                    a8 a8Var = new a8(0, yv1Var.getResourceProvider(), this.a, true, true);
                    a8Var.k(fj6.M0(2131753906, null), 2131231504, null);
                    a8Var.setOnClickListener(new p81(this, (byte) 10));
                    r7 r7Var = yv1Var.n0;
                    q6 q6Var = yv1Var.k0;
                    q6Var.a();
                    r7Var.V(a8Var, q6Var.m);
                } else if (i == 30) {
                    yv1Var.getSendMessagesHelper().q0(mha.c("/help", yv1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    yv1Var.getSendMessagesHelper().q0(mha.c("/settings", yv1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (yv1Var.t8()) {
                        str = "";
                    }
                    yv1Var.Ma(str);
                } else if (i == 62) {
                    yv1Var.getMessagesController().o4.T(yv1Var.a(), false, true);
                    if (!yv1Var.getMessagesController().o4.U(yv1Var.a(), true)) {
                        yv1Var.Ud(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        yv1Var.qc();
                    } else if (i == 60) {
                        if (yv1Var.v4 != null) {
                            wwe wweVar2 = yv1Var.getMessagesController().m4;
                            long j9 = yv1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = yv1Var.v4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            wweVar2.A(i19, j9, true);
                            yv1Var.Vd();
                            yv1Var.hd(false);
                            yv1Var.Ud(true);
                        }
                    } else if (i == 61) {
                        xxe.U0(yv1Var);
                    } else if (i == 65) {
                        nm.g(yv1Var.i4.link);
                        v41.b0(LaunchActivity.R()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final xr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                xr1 xr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        xr1Var.b.finishFragment();
                                        return;
                                    default:
                                        yv1 yv1Var2 = xr1Var.b;
                                        Intent intent = new Intent(yv1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", yv1Var2.i4.link);
                                        yv1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (yv1Var.e0.C()) {
                            yv1Var.oc(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = yv1Var.getParentActivity();
                        i2 = ((e) yv1Var).currentAccount;
                        eub eubVar = yv1Var.i4;
                        uleVar = ((e) yv1Var).resourceProvider;
                        f61.p0(parentActivity3, i2, eubVar, uleVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
                        String M0 = fj6.M0(2131752650, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131752651, null);
                        alertDialog$Builder.j(fj6.M0(2131745852, null), new md1(this, (byte) 9));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        yv1Var.showDialog(zeVar);
                        TextView textView2 = (TextView) zeVar.d(-1);
                        if (textView2 != null) {
                            ane.X(textView2, yle.k7, yv1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (yv1Var.v8() && yv1Var.K6() != null) {
                            nm.x1(yv1Var.q1);
                            yv1Var.r0.requestLayout();
                            rye ryeVar2 = yv1Var.r0;
                            ryeVar2.n();
                            ryeVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        cwe n0 = cwe.n0(-yv1Var.q6, 0L);
                        n0.H = yv1Var;
                        yv1Var.presentFragment(n0);
                    } else if (i == 888) {
                        yv1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = l.g1;
                        v41.b0(yv1Var).t("No rich message copied", null).j();
                    }
                } else if (yv1Var.f != null && yv1Var.getParentActivity() != null) {
                    k2d k2dVar3 = yv1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    l2d l2dVar = yv1Var.z8;
                    if (l2dVar != null && l2dVar.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ulf.m(k2dVar3, z3, z4, yv1Var.getParentActivity(), yv1Var.getMessagesController().c2(yv1Var.f.id), yv1Var.getAccountInstance());
                }
            } else if (yv1Var.getParentActivity() != null) {
                if (i == 15 && qe2.p0(yv1Var.e)) {
                    if (yv1Var.w4 != 0 && (b2 = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.w4))) != null) {
                        qk.q(yv1Var, -1, b2, yv1Var.e, true, new z11(this, b2, (byte) 17), yv1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                dxb dxbVar2 = yv1Var.y8;
                if (dxbVar2 != null && dxbVar2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (yv1Var.h != null || (((k2dVar = yv1Var.f) == null || faf.D(k2dVar) || faf.z(yv1Var.f)) && ((dxbVar = yv1Var.y8) == null || !dxbVar.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bxb bxbVar2 = yv1Var.e;
                    boolean z8 = z2;
                    k2d k2dVar4 = yv1Var.f;
                    if (yv1Var.h == null) {
                        z7 = false;
                    }
                    qk.r(yv1Var, z8, bxbVar2, k2dVar4, z7, true, false, z, new oi(this, i, z));
                    return;
                }
                boolean z9 = z;
                qk.q(yv1Var, -1, yv1Var.f, yv1Var.e, z9, new f51(this, z9, (byte) 2), yv1Var.getResourceProvider());
            }
        }
    }
}
