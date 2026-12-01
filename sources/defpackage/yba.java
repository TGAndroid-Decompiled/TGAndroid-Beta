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
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class yba implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yba(f2b f2bVar, boolean[] zArr, ihc ihcVar) {
        this.a = (byte) 29;
        this.c = zArr;
        this.b = ihcVar;
    }

    @Override
    public final void run() {
        byte b;
        String[] strArr;
        String str;
        String a0;
        TLRPC.Chat M0;
        z77 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z;
        TLRPC.TL_messageReactions tL_messageReactions2;
        long j = 0;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                bca bcaVar = ((zba) this.c).b;
                HashSet hashSet = bcaVar.c;
                hashSet.remove((String) this.b);
                kca kcaVar = bcaVar.q;
                kcaVar.getNotificationCenter().k(111, Long.valueOf(bcaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = bcaVar.g;
                    tL_messages_startHistoryImport.import_id = bcaVar.k;
                    kcaVar.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new aca(bcaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 1:
                fca fcaVar = (fca) this.c;
                HashMap hashMap = fcaVar.a;
                hashMap.remove((String) this.b);
                fcaVar.o.getNotificationCenter().k(112, fcaVar.e);
                if (hashMap.isEmpty()) {
                    fcaVar.b();
                    return;
                }
                return;
            case 2:
                uca ucaVar = (uca) this.c;
                ov1 ov1Var = (ov1) this.b;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ucaVar.dismiss();
                    return;
                }
                return;
            case 3:
                ((WindowManager) this.b).removeView(((uca) this.c).B);
                return;
            case 4:
                gl.g((String) this.b);
                p31.b0((nga) this.c).k(false).j();
                return;
            case 5:
                ((nga) this.c).f0((TLRPC.TL_attachMenuBot) this.b);
                return;
            case 6:
                fja fjaVar = (fja) this.c;
                TLObject tLObject = (TLObject) this.b;
                if (tLObject != null) {
                    fjaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    fjaVar.Q0();
                    if (fjaVar.d2) {
                        fjaVar.A0();
                    }
                }
                fjaVar.c2 = false;
                return;
            case 7:
                wma wmaVar = (wma) this.c;
                xv8 xv8Var = (xv8) this.b;
                wmaVar.G = null;
                wmaVar.H = null;
                xv8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new va9(xv8Var, (byte) 14)).start();
                return;
            case 8:
                w1b w1bVar = (w1b) this.c;
                w1bVar.e = !w1bVar.e;
                ((Runnable[]) this.b)[0].run();
                w1bVar.k(true);
                return;
            case 9:
                uab uabVar = (uab) this.b;
                cla claVar = ((coa) this.c).c0;
                if (claVar != null) {
                    int i = uabVar.a;
                    claVar.b.e(i, claVar.d.i(i));
                    return;
                }
                return;
            case 10:
                p31.b0(((nma) this.c).f.y1).Q(2131623990, 36, ue6.a0(null, null, 2131742386, ((TLRPC.Chat) this.b).title)).k(true);
                return;
            case 11:
                yma ymaVar = (yma) this.c;
                String str2 = (String) this.b;
                if (!ymaVar.w.w1[ymaVar.r].a.isEmpty() && ((b = ymaVar.r) == 1 || b == 4)) {
                    z77 z77Var = (z77) m00.g(1, ymaVar.w.w1[b].a);
                    int e1 = z77Var.e1();
                    long B0 = z77.B0(z77Var.k);
                    coa coaVar = ymaVar.w;
                    if (coaVar.m1 == coaVar.y1.getUserConfig().e()) {
                        j = z77Var.P1();
                    }
                    ymaVar.F(e1, B0, j, str2);
                } else if (ymaVar.r == 3) {
                    coa coaVar2 = ymaVar.w;
                    ymaVar.F(0, coaVar2.m1, coaVar2.G, str2);
                }
                byte b2 = ymaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList2 = new ArrayList(ymaVar.w.w1[ymaVar.r].a);
                    ymaVar.s++;
                    Utilities.g.c(new ls9(ymaVar, str2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 12:
                yma ymaVar2 = (yma) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                coa coaVar3 = ymaVar2.w;
                boolean z2 = coaVar3.Y0;
                wma[] wmaVarArr = coaVar3.n0;
                if (z2) {
                    ymaVar2.s--;
                    int b3 = ymaVar2.b();
                    ymaVar2.d = arrayList3;
                    int b4 = ymaVar2.b();
                    if (ymaVar2.s == 0 || b4 != 0) {
                        coaVar3.z1(false);
                    }
                    for (int i2 = 0; i2 < wmaVarArr.length; i2++) {
                        wma wmaVar2 = wmaVarArr[i2];
                        if (wmaVar2.F == ymaVar2.r) {
                            if (ymaVar2.s == 0 && b4 == 0) {
                                wmaVar2.w.d.setText(ue6.M0(2131747890, "NoResult"));
                                wmaVarArr[i2].w.f.setVisibility(8);
                                wmaVarArr[i2].w.e(false, true);
                            } else if (b3 == 0) {
                                coaVar3.i(wmaVar2.h, 0, null);
                            }
                        }
                    }
                    ymaVar2.f();
                    return;
                }
                return;
            case 13:
                rta rtaVar = (rta) this.c;
                qta qtaVar = (qta) this.b;
                View view = qtaVar.h0;
                View view2 = rtaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    ny4 ny4Var = new ny4(rtaVar.getParentActivity(), view, rtaVar.getResourceProvider(), new zka(rtaVar, (byte) 4));
                    ny4Var.M = gl.M(220.0f);
                    ny4Var.n = gl.M(292.0f);
                    ny4Var.L = 0;
                    ny4Var.b0 = true;
                    int v0 = zsb.v0(zsb.G6, rtaVar.getResourceProvider());
                    String j0 = DictationAsr.j0(qtaVar.h, qtaVar.a);
                    for (String str3 : qtaVar.g0) {
                        ny4Var.a(new k7(rtaVar.getParentActivity(), ho3.R(str3), null, v0, str3.equals(j0)), 44, new yba(qtaVar, str3, (byte) 14));
                    }
                    ny4Var.setFocusableInTouchMode(true);
                    ny4Var.setOnKeyListener(new qy1(ny4Var, (byte) 4));
                    viewGroup.addView(ny4Var, new FrameLayout.LayoutParams(-1, -1));
                    ny4Var.requestFocus();
                    ny4Var.g();
                    return;
                }
                return;
            case 14:
                qta qtaVar2 = (qta) this.c;
                DictationAsr.e0(qtaVar2.a, (String) this.b);
                qtaVar2.e();
                return;
            case 15:
                e eVar = (e) this.c;
                new nva(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.b).show();
                return;
            case 16:
                lv5 lv5Var = (lv5) this.b;
                Runnable runnable = ((Runnable[]) this.c)[0];
                if (runnable != null) {
                    runnable.run();
                }
                lv5Var.a(0L);
                return;
            case 17:
                tza tzaVar = (tza) this.c;
                Long l = (Long) this.b;
                if (l.longValue() < 0 && (M0 = fg7.s1(tzaVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                p31 j2 = tzaVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = ue6.M0(2131749397, null);
                } else {
                    a0 = ue6.a0(null, null, 2131749398, str);
                }
                h31 Q = j2.Q(2131623990, 36, gl.T2(a0));
                Q.u = true;
                Q.j();
                return;
            case 18:
                tza tzaVar2 = (tza) this.c;
                if (!((f2b) this.b).e) {
                    h31 Q2 = tzaVar2.j().Q(2131624012, 36, ue6.a0(null, null, 2131743525, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    return;
                }
                tzaVar2.b2.setLoading(false);
                tzaVar2.g1();
                return;
            case 19:
                ((tza) this.c).j().g0((TLRPC.TL_error) this.b, false);
                return;
            case 20:
                fg7.s1(((tza) this.c).a).Y3((TLRPC.Updates) ((TLObject) this.b), false);
                return;
            case 21:
                tza tzaVar3 = (tza) this.c;
                p31.b0((ov1) this.b).L(2131624034, ue6.M0(2131744745, null), gl.T2(ue6.a0(null, null, 2131744743, bh3.s(tzaVar3.O1))), ue6.M0(2131744744, null), new ewa(tzaVar3, (byte) 10)).k(true);
                return;
            case 22:
                tza tzaVar4 = (tza) this.c;
                ((boolean[]) this.b)[0] = true;
                tzaVar4.b2.setLoading(false);
                tzaVar4.g1();
                return;
            case 23:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.b;
                m00.v(ue6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((tza) this.c).j(), 2131624052, 36);
                return;
            case 24:
                ((tza) this.c).o2((CharSequence) this.b);
                return;
            case 25:
                ((tza) this.c).E1((TL_stars.TL_payments_uniqueStarGift) this.b);
                return;
            case 26:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                ((hd) this.c).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error != null && "STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        et2.u(null, 2131743527, p31.b0(S), 2131624021, 36);
                        return;
                    } else {
                        et2.u(null, 2131743528, p31.b0(S), 2131624012, 36);
                        return;
                    }
                }
                return;
            case 27:
                h0b h0bVar = (h0b) this.c;
                ov1 ov1Var2 = (ov1) this.b;
                tf0 tf0Var = h0bVar.b;
                if (tf0Var != null) {
                    try {
                        tf0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    h0bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    tf0 tf0Var2 = h0bVar.b;
                    if (tf0Var2 instanceof yc2) {
                        messageObject = ((yc2) tf0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        } else {
                            return;
                        }
                    } else if ((tf0Var2 instanceof rl1) && (messageObject = ((rl1) tf0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    } else {
                        return;
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    d2b d2bVar = f2b.v(messageObject.K1, false).B;
                    if (d2bVar != null) {
                        d2bVar.b();
                    }
                    TLRPC.ChatFull chatFull = ov1Var2.s8;
                    Context context = h0bVar.getContext();
                    int currentAccount = ov1Var2.getCurrentAccount();
                    long a = ov1Var2.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    z77 z77Var2 = messageObject;
                    z4b z4bVar = new z4b(context, currentAccount, a, ov1Var2, z77Var2, arrayList4, z, false, 0L, ov1Var2.getResourceProvider());
                    z77Var2.e1();
                    tf0 tf0Var3 = h0bVar.b;
                    z4bVar.L1 = ov1Var2;
                    z4bVar.M1 = tf0Var3;
                    z4bVar.show();
                    return;
                }
                return;
            case 28:
                TLObject tLObject2 = (TLObject) this.c;
                hm9 hm9Var = (hm9) this.b;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    hm9Var.a((TL_stars.StarGifts) tLObject2);
                    return;
                } else {
                    hm9Var.a(null);
                    return;
                }
            default:
                boolean[] zArr = (boolean[]) this.c;
                ihc ihcVar = (ihc) this.b;
                if (!zArr[0]) {
                    ihcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public yba(fja fjaVar, TLObject tLObject, Context context) {
        this.a = (byte) 6;
        this.c = fjaVar;
        this.b = tLObject;
    }

    public yba(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
