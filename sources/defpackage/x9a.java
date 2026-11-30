package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class x9a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public x9a(wza wzaVar, boolean[] zArr, zec zecVar) {
        this.a = (byte) 28;
        this.b = zArr;
        this.c = zecVar;
    }

    @Override
    public final void run() {
        byte b;
        String[] strArr;
        String str;
        String a0;
        TLRPC.Chat M0;
        y57 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z;
        TLRPC.TL_messageReactions tL_messageReactions2;
        long j = 0;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                z9a z9aVar = (z9a) this.b;
                HashMap hashMap = z9aVar.a;
                hashMap.remove((String) this.c);
                z9aVar.o.getNotificationCenter().k(112, z9aVar.e);
                if (hashMap.isEmpty()) {
                    z9aVar.b();
                    return;
                }
                return;
            case 1:
                oaa oaaVar = (oaa) this.b;
                cv1 cv1Var = (cv1) this.c;
                if (cv1Var != null) {
                    cv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    oaaVar.dismiss();
                    return;
                }
                return;
            case 2:
                ((WindowManager) this.c).removeView(((oaa) this.b).B);
                return;
            case 3:
                gl.g((String) this.c);
                e31.b0((gea) this.b).k(false).j();
                return;
            case 4:
                ((gea) this.b).e0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 5:
                xga xgaVar = (xga) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    xgaVar.f2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    xgaVar.W0();
                    if (xgaVar.h2) {
                        xgaVar.G0();
                    }
                }
                xgaVar.g2 = false;
                return;
            case 6:
                nka nkaVar = (nka) this.b;
                ot8 ot8Var = (ot8) this.c;
                nkaVar.G = null;
                nkaVar.H = null;
                ot8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new zq9(ot8Var, (byte) 12)).start();
                return;
            case 7:
                nza nzaVar = (nza) this.b;
                nzaVar.e = !nzaVar.e;
                ((Runnable[]) this.c)[0].run();
                nzaVar.k(true);
                return;
            case 8:
                m8b m8bVar = (m8b) this.c;
                tia tiaVar = ((sla) this.b).c0;
                if (tiaVar != null) {
                    int i = m8bVar.a;
                    tiaVar.b.e(i, tiaVar.d.i(i));
                    return;
                }
                return;
            case 9:
                e31.b0(((eka) this.b).f.y1).Q(2131623990, 36, sc6.a0(null, null, 2131742459, ((TLRPC.Chat) this.c).title)).k(true);
                return;
            case 10:
                pka pkaVar = (pka) this.b;
                String str2 = (String) this.c;
                if (!pkaVar.w.w1[pkaVar.r].a.isEmpty() && ((b = pkaVar.r) == 1 || b == 4)) {
                    y57 y57Var = (y57) b00.g(1, pkaVar.w.w1[b].a);
                    int e1 = y57Var.e1();
                    long B0 = y57.B0(y57Var.k);
                    sla slaVar = pkaVar.w;
                    if (slaVar.m1 == slaVar.y1.getUserConfig().e()) {
                        j = y57Var.P1();
                    }
                    pkaVar.F(e1, B0, j, str2);
                } else if (pkaVar.r == 3) {
                    sla slaVar2 = pkaVar.w;
                    pkaVar.F(0, slaVar2.m1, slaVar2.G, str2);
                }
                byte b2 = pkaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList2 = new ArrayList(pkaVar.w.w1[pkaVar.r].a);
                    pkaVar.s++;
                    Utilities.g.c(new hp9(pkaVar, str2, arrayList2, (byte) 24));
                    return;
                }
                return;
            case 11:
                pka pkaVar2 = (pka) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                sla slaVar3 = pkaVar2.w;
                boolean z2 = slaVar3.Y0;
                nka[] nkaVarArr = slaVar3.n0;
                if (z2) {
                    pkaVar2.s--;
                    int b3 = pkaVar2.b();
                    pkaVar2.d = arrayList3;
                    int b4 = pkaVar2.b();
                    if (pkaVar2.s == 0 || b4 != 0) {
                        slaVar3.z1(false);
                    }
                    for (int i2 = 0; i2 < nkaVarArr.length; i2++) {
                        nka nkaVar2 = nkaVarArr[i2];
                        if (nkaVar2.F == pkaVar2.r) {
                            if (pkaVar2.s == 0 && b4 == 0) {
                                nkaVar2.w.d.setText(sc6.M0(2131747890, "NoResult"));
                                nkaVarArr[i2].w.f.setVisibility(8);
                                nkaVarArr[i2].w.e(false, true);
                            } else if (b3 == 0) {
                                slaVar3.i(nkaVar2.h, 0, null);
                            }
                        }
                    }
                    pkaVar2.f();
                    return;
                }
                return;
            case 12:
                ira iraVar = (ira) this.b;
                hra hraVar = (hra) this.c;
                View view = hraVar.h0;
                View view2 = iraVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    ww4 ww4Var = new ww4(iraVar.getParentActivity(), view, iraVar.getResourceProvider(), new qia(iraVar, (byte) 4));
                    ww4Var.M = gl.M(220.0f);
                    ww4Var.n = gl.M(292.0f);
                    ww4Var.L = 0;
                    ww4Var.b0 = true;
                    int v0 = pqb.v0(pqb.G6, iraVar.getResourceProvider());
                    String i0 = DictationAsr.i0(hraVar.h, hraVar.a);
                    for (String str3 : hraVar.g0) {
                        ww4Var.a(new k7(iraVar.getParentActivity(), ln3.R(str3), null, v0, str3.equals(i0)), 44, new x9a(hraVar, str3, (byte) 13));
                    }
                    ww4Var.setFocusableInTouchMode(true);
                    ww4Var.setOnKeyListener(new ey1(ww4Var, (byte) 4));
                    viewGroup.addView(ww4Var, new FrameLayout.LayoutParams(-1, -1));
                    ww4Var.requestFocus();
                    ww4Var.g();
                    return;
                }
                return;
            case 13:
                hra hraVar2 = (hra) this.b;
                DictationAsr.d0(hraVar2.a, (String) this.c);
                hraVar2.e();
                return;
            case 14:
                e eVar = (e) this.b;
                new eta(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                return;
            case 15:
                kt5 kt5Var = (kt5) this.c;
                Runnable runnable = ((Runnable[]) this.b)[0];
                if (runnable != null) {
                    runnable.run();
                }
                kt5Var.a(0L);
                return;
            case 16:
                kxa kxaVar = (kxa) this.b;
                Long l = (Long) this.c;
                if (l.longValue() < 0 && (M0 = ce7.s1(kxaVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                e31 j2 = kxaVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = sc6.M0(2131749397, null);
                } else {
                    a0 = sc6.a0(null, null, 2131749398, str);
                }
                w21 Q = j2.Q(2131623990, 36, gl.T2(a0));
                Q.u = true;
                Q.j();
                return;
            case 17:
                kxa kxaVar2 = (kxa) this.b;
                if (!((wza) this.c).e) {
                    w21 Q2 = kxaVar2.j().Q(2131624012, 36, sc6.a0(null, null, 2131743525, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    return;
                }
                kxaVar2.f2.setLoading(false);
                kxaVar2.m1();
                return;
            case 18:
                ((kxa) this.b).j().g0((TLRPC.TL_error) this.c, false);
                return;
            case 19:
                ce7.s1(((kxa) this.b).a).Y3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 20:
                kxa kxaVar3 = (kxa) this.b;
                e31.b0((cv1) this.c).L(2131624034, sc6.M0(2131744745, null), gl.T2(sc6.a0(null, null, 2131744743, fg3.s(kxaVar3.S1))), sc6.M0(2131744744, null), new vta(kxaVar3, (byte) 10)).k(true);
                return;
            case 21:
                kxa kxaVar4 = (kxa) this.b;
                ((boolean[]) this.c)[0] = true;
                kxaVar4.f2.setLoading(false);
                kxaVar4.m1();
                return;
            case 22:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                b00.v(sc6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((kxa) this.b).j(), 2131624052, 36);
                return;
            case 23:
                ((kxa) this.b).u2((CharSequence) this.c);
                return;
            case 24:
                ((kxa) this.b).K1((TL_stars.TL_payments_uniqueStarGift) this.c);
                return;
            case 25:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ((hd) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error != null && "STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        ks2.v(null, 2131743527, e31.b0(S), 2131624021, 36);
                        return;
                    } else {
                        ks2.v(null, 2131743528, e31.b0(S), 2131624012, 36);
                        return;
                    }
                }
                return;
            case 26:
                zxa zxaVar = (zxa) this.b;
                cv1 cv1Var2 = (cv1) this.c;
                jf0 jf0Var = zxaVar.b;
                if (jf0Var != null) {
                    try {
                        jf0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    zxaVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    jf0 jf0Var2 = zxaVar.b;
                    if (jf0Var2 instanceof ec2) {
                        messageObject = ((ec2) jf0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        } else {
                            return;
                        }
                    } else if ((jf0Var2 instanceof fl1) && (messageObject = ((fl1) jf0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    } else {
                        return;
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    uza uzaVar = wza.v(messageObject.K1, false).B;
                    if (uzaVar != null) {
                        uzaVar.b();
                    }
                    TLRPC.ChatFull chatFull = cv1Var2.r8;
                    Context context = zxaVar.getContext();
                    int currentAccount = cv1Var2.getCurrentAccount();
                    long a = cv1Var2.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    y57 y57Var2 = messageObject;
                    s2b s2bVar = new s2b(context, currentAccount, a, cv1Var2, y57Var2, arrayList4, z, false, 0L, cv1Var2.getResourceProvider());
                    y57Var2.e1();
                    jf0 jf0Var3 = zxaVar.b;
                    s2bVar.P1 = cv1Var2;
                    s2bVar.Q1 = jf0Var3;
                    s2bVar.show();
                    return;
                }
                return;
            case 27:
                TLObject tLObject2 = (TLObject) this.b;
                ak9 ak9Var = (ak9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    ak9Var.a((TL_stars.StarGifts) tLObject2);
                    return;
                } else {
                    ak9Var.a(null);
                    return;
                }
            case 28:
                boolean[] zArr = (boolean[]) this.b;
                zec zecVar = (zec) this.c;
                if (!zArr[0]) {
                    zecVar.a("cancelled", 0L);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                nza nzaVar2 = (nza) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList5 = nzaVar2.l;
                int i3 = nzaVar2.a;
                if (tLObject3 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject3;
                    ce7.s1(i3).j4(tL_payments_savedStarGifts.users, false);
                    ce7.s1(i3).c4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList5.size() && ((TL_stars.SavedStarGift) arrayList5.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList5.add(i4, savedStarGift);
                        ep7.f(i3).k(233, Long.valueOf(nzaVar2.b), nzaVar2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public x9a(xga xgaVar, TLObject tLObject, Context context) {
        this.a = (byte) 5;
        this.b = xgaVar;
        this.c = tLObject;
    }

    public x9a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
