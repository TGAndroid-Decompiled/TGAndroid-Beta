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
public final class yaa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yaa(e1b e1bVar, boolean[] zArr, ggc ggcVar) {
        this.a = (byte) 29;
        this.c = zArr;
        this.b = ggcVar;
    }

    @Override
    public final void run() {
        byte b;
        String[] strArr;
        String str;
        String a0;
        TLRPC.Chat M0;
        a77 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z;
        TLRPC.TL_messageReactions tL_messageReactions2;
        long j = 0;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                bba bbaVar = ((zaa) this.c).b;
                HashSet hashSet = bbaVar.c;
                hashSet.remove((String) this.b);
                kba kbaVar = bbaVar.q;
                kbaVar.getNotificationCenter().k(111, Long.valueOf(bbaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = bbaVar.g;
                    tL_messages_startHistoryImport.import_id = bbaVar.k;
                    kbaVar.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new aba(bbaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 1:
                fba fbaVar = (fba) this.c;
                HashMap hashMap = fbaVar.a;
                hashMap.remove((String) this.b);
                fbaVar.o.getNotificationCenter().k(112, fbaVar.e);
                if (hashMap.isEmpty()) {
                    fbaVar.b();
                    return;
                }
                return;
            case 2:
                uba ubaVar = (uba) this.c;
                cv1 cv1Var = (cv1) this.b;
                if (cv1Var != null) {
                    cv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ubaVar.dismiss();
                    return;
                }
                return;
            case 3:
                ((WindowManager) this.b).removeView(((uba) this.c).B);
                return;
            case 4:
                hl.g((String) this.b);
                e31.b0((mfa) this.c).k(false).j();
                return;
            case 5:
                ((mfa) this.c).f0((TLRPC.TL_attachMenuBot) this.b);
                return;
            case 6:
                dia diaVar = (dia) this.c;
                TLObject tLObject = (TLObject) this.b;
                if (tLObject != null) {
                    diaVar.f2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    diaVar.W0();
                    if (diaVar.h2) {
                        diaVar.G0();
                    }
                }
                diaVar.g2 = false;
                return;
            case 7:
                tla tlaVar = (tla) this.c;
                xu8 xu8Var = (xu8) this.b;
                tlaVar.G = null;
                tlaVar.H = null;
                xu8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new gs9(xu8Var, (byte) 12)).start();
                return;
            case 8:
                v0b v0bVar = (v0b) this.c;
                v0bVar.e = !v0bVar.e;
                ((Runnable[]) this.b)[0].run();
                v0bVar.k(true);
                return;
            case 9:
                t9b t9bVar = (t9b) this.b;
                zja zjaVar = ((yma) this.c).c0;
                if (zjaVar != null) {
                    int i = t9bVar.a;
                    zjaVar.b.e(i, zjaVar.d.i(i));
                    return;
                }
                return;
            case 10:
                e31.b0(((kla) this.c).f.y1).Q(2131623990, 36, xd6.a0(null, null, 2131742386, ((TLRPC.Chat) this.b).title)).k(true);
                return;
            case 11:
                vla vlaVar = (vla) this.c;
                String str2 = (String) this.b;
                if (!vlaVar.w.w1[vlaVar.r].a.isEmpty() && ((b = vlaVar.r) == 1 || b == 4)) {
                    a77 a77Var = (a77) b00.g(1, vlaVar.w.w1[b].a);
                    int e1 = a77Var.e1();
                    long B0 = a77.B0(a77Var.k);
                    yma ymaVar = vlaVar.w;
                    if (ymaVar.m1 == ymaVar.y1.getUserConfig().e()) {
                        j = a77Var.P1();
                    }
                    vlaVar.F(e1, B0, j, str2);
                } else if (vlaVar.r == 3) {
                    yma ymaVar2 = vlaVar.w;
                    vlaVar.F(0, ymaVar2.m1, ymaVar2.G, str2);
                }
                byte b2 = vlaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList2 = new ArrayList(vlaVar.w.w1[vlaVar.r].a);
                    vlaVar.s++;
                    Utilities.g.c(new oq9(vlaVar, str2, arrayList2, (byte) 24));
                    return;
                }
                return;
            case 12:
                vla vlaVar2 = (vla) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                yma ymaVar3 = vlaVar2.w;
                boolean z2 = ymaVar3.Y0;
                tla[] tlaVarArr = ymaVar3.n0;
                if (z2) {
                    vlaVar2.s--;
                    int b3 = vlaVar2.b();
                    vlaVar2.d = arrayList3;
                    int b4 = vlaVar2.b();
                    if (vlaVar2.s == 0 || b4 != 0) {
                        ymaVar3.z1(false);
                    }
                    for (int i2 = 0; i2 < tlaVarArr.length; i2++) {
                        tla tlaVar2 = tlaVarArr[i2];
                        if (tlaVar2.F == vlaVar2.r) {
                            if (vlaVar2.s == 0 && b4 == 0) {
                                tlaVar2.w.d.setText(xd6.M0(2131747890, "NoResult"));
                                tlaVarArr[i2].w.f.setVisibility(8);
                                tlaVarArr[i2].w.e(false, true);
                            } else if (b3 == 0) {
                                ymaVar3.i(tlaVar2.h, 0, null);
                            }
                        }
                    }
                    vlaVar2.f();
                    return;
                }
                return;
            case 13:
                qsa qsaVar = (qsa) this.c;
                psa psaVar = (psa) this.b;
                View view = psaVar.h0;
                View view2 = qsaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    rx4 rx4Var = new rx4(qsaVar.getParentActivity(), view, qsaVar.getResourceProvider(), new bna(qsaVar, (byte) 3));
                    rx4Var.M = hl.M(220.0f);
                    rx4Var.n = hl.M(292.0f);
                    rx4Var.L = 0;
                    rx4Var.b0 = true;
                    int v0 = xrb.v0(xrb.G6, qsaVar.getResourceProvider());
                    String j0 = DictationAsr.j0(psaVar.h, psaVar.a);
                    for (String str3 : psaVar.g0) {
                        rx4Var.a(new k7(qsaVar.getParentActivity(), on3.R(str3), null, v0, str3.equals(j0)), 44, new yaa(psaVar, str3, (byte) 14));
                    }
                    rx4Var.setFocusableInTouchMode(true);
                    rx4Var.setOnKeyListener(new ey1(rx4Var, (byte) 4));
                    viewGroup.addView(rx4Var, new FrameLayout.LayoutParams(-1, -1));
                    rx4Var.requestFocus();
                    rx4Var.g();
                    return;
                }
                return;
            case 14:
                psa psaVar2 = (psa) this.c;
                DictationAsr.e0(psaVar2.a, (String) this.b);
                psaVar2.e();
                return;
            case 15:
                e eVar = (e) this.c;
                new mua(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.b).show();
                return;
            case 16:
                nu5 nu5Var = (nu5) this.b;
                Runnable runnable = ((Runnable[]) this.c)[0];
                if (runnable != null) {
                    runnable.run();
                }
                nu5Var.a(0L);
                return;
            case 17:
                sya syaVar = (sya) this.c;
                Long l = (Long) this.b;
                if (l.longValue() < 0 && (M0 = ef7.s1(syaVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                e31 j2 = syaVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = xd6.M0(2131749397, null);
                } else {
                    a0 = xd6.a0(null, null, 2131749398, str);
                }
                w21 Q = j2.Q(2131623990, 36, hl.T2(a0));
                Q.u = true;
                Q.j();
                return;
            case 18:
                sya syaVar2 = (sya) this.c;
                if (!((e1b) this.b).e) {
                    w21 Q2 = syaVar2.j().Q(2131624012, 36, xd6.a0(null, null, 2131743525, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    return;
                }
                syaVar2.f2.setLoading(false);
                syaVar2.m1();
                return;
            case 19:
                ((sya) this.c).j().g0((TLRPC.TL_error) this.b, false);
                return;
            case 20:
                ef7.s1(((sya) this.c).a).Y3((TLRPC.Updates) ((TLObject) this.b), false);
                return;
            case 21:
                sya syaVar3 = (sya) this.c;
                e31.b0((cv1) this.b).L(2131624034, xd6.M0(2131744745, null), hl.T2(xd6.a0(null, null, 2131744743, ig3.s(syaVar3.S1))), xd6.M0(2131744744, null), new dva(syaVar3, (byte) 10)).k(true);
                return;
            case 22:
                sya syaVar4 = (sya) this.c;
                ((boolean[]) this.b)[0] = true;
                syaVar4.f2.setLoading(false);
                syaVar4.m1();
                return;
            case 23:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.b;
                b00.v(xd6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((sya) this.c).j(), 2131624052, 36);
                return;
            case 24:
                ((sya) this.c).u2((CharSequence) this.b);
                return;
            case 25:
                ((sya) this.c).K1((TL_stars.TL_payments_uniqueStarGift) this.b);
                return;
            case 26:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                ((id) this.c).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error != null && "STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        ls2.u(null, 2131743527, e31.b0(S), 2131624021, 36);
                        return;
                    } else {
                        ls2.u(null, 2131743528, e31.b0(S), 2131624012, 36);
                        return;
                    }
                }
                return;
            case 27:
                gza gzaVar = (gza) this.c;
                cv1 cv1Var2 = (cv1) this.b;
                jf0 jf0Var = gzaVar.b;
                if (jf0Var != null) {
                    try {
                        jf0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    gzaVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    jf0 jf0Var2 = gzaVar.b;
                    if (jf0Var2 instanceof fc2) {
                        messageObject = ((fc2) jf0Var2).getPrimaryMessageObject();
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
                    c1b c1bVar = e1b.v(messageObject.K1, false).B;
                    if (c1bVar != null) {
                        c1bVar.b();
                    }
                    TLRPC.ChatFull chatFull = cv1Var2.s8;
                    Context context = gzaVar.getContext();
                    int currentAccount = cv1Var2.getCurrentAccount();
                    long a = cv1Var2.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a77 a77Var2 = messageObject;
                    y3b y3bVar = new y3b(context, currentAccount, a, cv1Var2, a77Var2, arrayList4, z, false, 0L, cv1Var2.getResourceProvider());
                    a77Var2.e1();
                    jf0 jf0Var3 = gzaVar.b;
                    y3bVar.P1 = cv1Var2;
                    y3bVar.Q1 = jf0Var3;
                    y3bVar.show();
                    return;
                }
                return;
            case 28:
                TLObject tLObject2 = (TLObject) this.c;
                hl9 hl9Var = (hl9) this.b;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    hl9Var.a((TL_stars.StarGifts) tLObject2);
                    return;
                } else {
                    hl9Var.a(null);
                    return;
                }
            default:
                boolean[] zArr = (boolean[]) this.c;
                ggc ggcVar = (ggc) this.b;
                if (!zArr[0]) {
                    ggcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public yaa(dia diaVar, TLObject tLObject, Context context) {
        this.a = (byte) 6;
        this.c = diaVar;
        this.b = tLObject;
    }

    public yaa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
