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
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wbb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public wbb(m4c m4cVar, ArrayList arrayList, kd kdVar) {
        this.a = (byte) 20;
        this.c = m4cVar;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        c88 c88Var;
        c40 c40Var;
        e99 e99Var;
        long j;
        byte b = this.a;
        int i = 2;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                c61 c61Var = (c61) obj2;
                Runnable runnable = (Runnable) obj;
                if (c61Var != null) {
                    c61Var.setLoading(false);
                }
                runnable.run();
                return;
            case 1:
                seb sebVar = (seb) obj2;
                sebVar.d(false);
                hm.r(sebVar.h2);
                sebVar.h2 = null;
                sebVar.T1 = false;
                ((Runnable) obj).run();
                return;
            case 2:
                ((wbb) obj).run();
                ((seb) obj2).p0();
                return;
            case 3:
                kfb kfbVar = (kfb) obj;
                lfb lfbVar = ((cfb) obj2).d;
                x88 currentPeerView = lfbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (c88Var = currentPeerView.S0) != null && (c40Var = lfbVar.G0) != null && ((kfb) c40Var.c) == kfbVar) {
                    c88Var.invalidate();
                    return;
                }
                return;
            case 4:
                ye7.t1(((whb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                return;
            case 5:
                ((gl3) obj2).a((TLRPC.Chat) obj);
                return;
            case 6:
                arb arbVar = (arb) obj2;
                arbVar.b((File) obj, arbVar.i0);
                hm.c3(new jm4(arbVar, (byte) 1));
                return;
            case 7:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                brb.w = str;
                if (str == null) {
                    brb.w = String.format("(%.06f, %.06f)", Double.valueOf(brb.x), Double.valueOf(brb.y));
                }
                brb.u1();
                u99 u99Var = themeActivity.b;
                if (u99Var != null && (e99Var = (e99) u99Var.L(themeActivity.Z)) != null) {
                    View view = e99Var.a;
                    if (view instanceof rpb) {
                        ((rpb) view).c(nd6.M0(2131753742, "AutoNightUpdateLocation"), brb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof xnb) {
                    ((xnb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    return;
                }
                return;
            case 9:
                stb stbVar = (stb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (stbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    stbVar.C0.c(stbVar.M0[0]);
                    return;
                }
                return;
            case 10:
                ((aub) obj2).b0((TLRPC.TL_theme) obj);
                return;
            case 11:
                ((aub) obj2).a0((String) obj);
                return;
            case 12:
                ((f) obj2).B1((arb) obj);
                return;
            case 13:
                kvb kvbVar = (kvb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (kvbVar.k && !kvbVar.i) {
                    kvbVar.d.add(new jvb(kvbVar, bitmap));
                    kvbVar.k = false;
                    kvbVar.n.invalidate();
                    return;
                }
                return;
            case 14:
                hm.g((String) obj);
                ((lwb) obj2).b(true);
                return;
            case 15:
                hm.g(s67.h0(((TLRPC.TodoItem) obj).title, false));
                ((lwb) obj2).b(true);
                return;
            case 16:
                s1c s1cVar = (s1c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    mh7 mh7Var = (mh7) arrayList.get(i2);
                    long j2 = -mh7Var.a;
                    zj6 zj6Var = (zj6) s1cVar.b.f(j2);
                    if (zj6Var != null) {
                        zj6Var.l(mh7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) s1cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (s1cVar.getMessagesController().C2(mh7Var.a)) {
                                j = fh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == mh7Var.b) {
                                arrayList2.remove(i3);
                                s1cVar.getNotificationCenter().k(114, Long.valueOf(-j2), Long.valueOf(mh7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s1cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 17:
                Bundle bundle = new Bundle();
                u2c u2cVar = ((b2c) obj2).b;
                bundle.putLong("dialog_id", -u2cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                u2cVar.presentFragment(new px8(bundle, null));
                return;
            case 18:
                q2c q2cVar = (q2c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = q2cVar.f0;
                u2c u2cVar2 = q2cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = u2cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((m2c) arrayList5.get(i4)).c != null && ((m2c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((m2c) arrayList5.get(i4)).c);
                            ((m2c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        q2cVar.O();
                        if (!arrayList3.isEmpty()) {
                            q2cVar.o0 = false;
                            q2cVar.r0.b(0);
                        }
                        q2cVar.M(str2);
                        return;
                    }
                }
                break;
            case 19:
                a3c a3cVar = ((w2c) obj2).b.a;
                a3cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                a3cVar.a0();
                return;
            case 20:
                m4c m4cVar = (m4c) obj2;
                ye7.t1(m4cVar.e).h4.d((ArrayList) obj, -m4cVar.f);
                return;
            case 21:
                ye7.t1(((m4c) obj2).e).f3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 22:
                vc2 vc2Var = (vc2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (vc2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    vc2Var.Y(i);
                    return;
                }
                return;
            case 23:
                op7 op7Var = (op7) obj2;
                s5c s5cVar = (s5c) obj;
                op7Var.n(s5cVar, 143);
                op7Var.n(s5cVar, 144);
                return;
            case 24:
                s6c s6cVar = (s6c) obj2;
                TLObject tLObject = (TLObject) obj;
                rm9 rm9Var = s6cVar.s1;
                s6cVar.l1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        s6cVar.O1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (rm9Var != null) {
                            rm9Var.set(richMessage);
                            s6cVar.H1.D(rm9Var);
                            return;
                        }
                        return;
                    }
                }
                if (s6cVar.O1) {
                    s6cVar.dismiss();
                    op7.e().k(296, 1, nd6.M0(2131743569, null));
                    return;
                }
                yqb.x(null, 2131743569, new d41((FrameLayout) s6cVar.b, s6cVar.J0), null);
                n6c n6cVar = s6cVar.w1.e;
                String str3 = s6cVar.v1;
                s6cVar.u1 = str3;
                n6cVar.setText(s6c.K0(str3, null, null));
                return;
            case 25:
                at1 at1Var = (at1) obj2;
                ((m8) obj).d(true);
                g7c.a(at1Var.getContext(), at1Var.d);
                return;
            case 26:
                ((b8c) obj).J(((at1) obj2).b, false, false);
                return;
            case 27:
                ((TwoStepVerificationActivity) obj2).r0((byte[]) obj);
                return;
            case 28:
                ((TwoStepVerificationActivity) obj2).q0((TLRPC.TL_error) obj);
                return;
            default:
                ((TwoStepVerificationActivity) obj2).j0((TL_account.updatePasswordSettings) obj);
                return;
        }
    }

    public wbb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
