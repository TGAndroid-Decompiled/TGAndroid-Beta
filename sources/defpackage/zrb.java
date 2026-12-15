package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class zrb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zrb(kbc kbcVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 15;
        this.b = kbcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        kf9 kf9Var;
        long j;
        byte b = this.a;
        int i = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((sm3) obj2).a((TLRPC.Chat) obj);
                return;
            case 1:
                uxb uxbVar = (uxb) obj2;
                uxbVar.b((File) obj, uxbVar.i0);
                bm.f3(new ap4(uxbVar, (byte) 1));
                return;
            case 2:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                vxb.w = str;
                if (str == null) {
                    vxb.w = String.format("(%.06f, %.06f)", Double.valueOf(vxb.x), Double.valueOf(vxb.y));
                }
                vxb.u1();
                ag9 ag9Var = themeActivity.b;
                if (ag9Var != null && (kf9Var = (kf9) ag9Var.M(themeActivity.Z)) != null) {
                    View view = kf9Var.a;
                    if (view instanceof nwb) {
                        ((nwb) view).c(fi6.M0(2131753767, "AutoNightUpdateLocation"), vxb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof tub) {
                    ((tub) view2).setChecked(themeActivity2.getMessagesController().h5());
                    return;
                }
                return;
            case 4:
                p0c p0cVar = (p0c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (p0cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    p0cVar.C0.c(p0cVar.M0[0]);
                    return;
                }
                return;
            case 5:
                ((y0c) obj2).c0((TLRPC.TL_theme) obj);
                return;
            case 6:
                ((y0c) obj2).b0((String) obj);
                return;
            case 7:
                ((f) obj2).G1((uxb) obj);
                return;
            case 8:
                i2c i2cVar = (i2c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (i2cVar.k && !i2cVar.i) {
                    i2cVar.d.add(new h2c(i2cVar, bitmap));
                    i2cVar.k = false;
                    i2cVar.n.invalidate();
                    return;
                }
                return;
            case 9:
                bm.g((String) obj);
                ((l3c) obj2).b(true);
                return;
            case 10:
                bm.g(xa7.h0(((TLRPC.TodoItem) obj).title, false));
                ((l3c) obj2).b(true);
                return;
            case 11:
                s8c s8cVar = (s8c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vl7 vl7Var = (vl7) arrayList.get(i2);
                    long j2 = -vl7Var.a;
                    ro6 ro6Var = (ro6) s8cVar.b.f(j2);
                    if (ro6Var != null) {
                        ro6Var.l(vl7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) s8cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (s8cVar.getMessagesController().B2(vl7Var.a)) {
                                j = ri3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == vl7Var.b) {
                                arrayList2.remove(i3);
                                s8cVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(vl7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s8cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 12:
                Bundle bundle = new Bundle();
                s9c s9cVar = ((a9c) obj2).b;
                bundle.putLong("dialog_id", -s9cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                s9cVar.presentFragment(new b49(bundle, null));
                return;
            case 13:
                o9c o9cVar = (o9c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = o9cVar.f0;
                s9c s9cVar2 = o9cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = s9cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((l9c) arrayList5.get(i4)).c != null && ((l9c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((l9c) arrayList5.get(i4)).c);
                            ((l9c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        o9cVar.N();
                        if (!arrayList3.isEmpty()) {
                            o9cVar.o0 = false;
                            o9cVar.r0.b(0);
                        }
                        o9cVar.L(str2);
                        return;
                    }
                }
                break;
            case 14:
                y9c y9cVar = ((u9c) obj2).b.a;
                y9cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                y9cVar.b0();
                return;
            case 15:
                kbc kbcVar = (kbc) obj2;
                ij7.s1(kbcVar.e).j4.d((ArrayList) obj, -kbcVar.f);
                return;
            case 16:
                ij7.s1(((kbc) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 17:
                sd2 sd2Var = (sd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (sd2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    sd2Var.e0(i);
                    return;
                }
                return;
            case 18:
                ov7 ov7Var = (ov7) obj2;
                qcc qccVar = (qcc) obj;
                ov7Var.n(qccVar, 145);
                ov7Var.n(qccVar, 146);
                return;
            case 19:
                qdc qdcVar = (qdc) obj2;
                TLObject tLObject = (TLObject) obj;
                rs9 rs9Var = qdcVar.o1;
                qdcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        qdcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (rs9Var != null) {
                            rs9Var.set(richMessage);
                            qdcVar.D1.D(rs9Var);
                            return;
                        }
                        return;
                    }
                }
                if (qdcVar.K1) {
                    qdcVar.dismiss();
                    ov7.e().k(298, 1, fi6.M0(2131743504, null));
                    return;
                }
                c4c.x(null, 2131743504, new m41((FrameLayout) qdcVar.b, qdcVar.H0), null);
                ldc ldcVar = qdcVar.s1.e;
                String str3 = qdcVar.r1;
                qdcVar.q1 = str3;
                ldcVar.setText(qdc.F0(str3, null, null, false));
                return;
            case 20:
                it1 it1Var = (it1) obj2;
                ((o8) obj).d(true);
                eec.a(it1Var.getContext(), it1Var.d);
                return;
            case 21:
                ((afc) obj).K(((it1) obj2).b, false, false);
                return;
            case 22:
                ((TwoStepVerificationActivity) obj2).k0((TL_account.updatePasswordSettings) obj);
                return;
            case 23:
                ((TwoStepVerificationActivity) obj2).r0((TLRPC.TL_error) obj);
                return;
            case 24:
                ((TwoStepVerificationActivity) obj2).s0((byte[]) obj);
                return;
            case 25:
                ((mhc) obj2).o0((String) obj);
                return;
            case 26:
                Runnable runnable = (Runnable) obj;
                for (zm2 zm2Var : ((mhc) obj2).s.f) {
                    zm2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 27:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i5 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    return;
                }
                return;
            case 28:
                ((zhc) obj2).E.onClick((sub) obj);
                return;
            default:
                wkc wkcVar = (wkc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                wkcVar.getClass();
                if (tLObject3 != null) {
                    wkcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    wkcVar.getNotificationCenter().k(327, new Object[0]);
                    wkcVar.r0 = false;
                    wkcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
        }
    }

    public zrb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
