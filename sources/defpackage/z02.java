package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
public final class z02 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final int n;
    public final Object r;
    public final Object s;

    public z02(hu6 hu6Var, TLObject tLObject, TLRPC.TL_error tL_error, t59 t59Var, int i, w59 w59Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, tcd tcdVar) {
        this.a = (byte) 4;
        this.b = hu6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = t59Var;
        this.n = i;
        this.s = w59Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tcdVar;
    }

    @Override
    public final void run() {
        int[] iArr;
        int[] iArr2;
        eo0 eo0Var;
        char c;
        boolean z;
        hue hueVar;
        String str;
        boolean z2;
        eue eueVar;
        t65 t65Var;
        bue bueVar;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        hue hueVar2;
        float f;
        float f2;
        eo0 eo0Var2;
        wn0 wn0Var;
        String H;
        byte b = this.a;
        int i2 = this.n;
        Object obj = this.r;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.s;
        Object obj5 = this.c;
        Object obj6 = this.d;
        Object obj7 = this.e;
        Object obj8 = this.b;
        switch (b) {
            case 0:
                c cVar2 = (c) obj8;
                bue bueVar2 = (bue) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                a12 a12Var = (a12) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                bueVar2.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a12Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                a12Var.setLayoutParams(layoutParams);
                a12Var.post(new z02(cVar2, a12Var, frameLayout, bueVar2, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (eue) obj));
                return;
            case 1:
                c cVar3 = (c) obj8;
                a12 a12Var2 = (a12) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                bue bueVar3 = (bue) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                eue eueVar2 = (eue) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                rx1 rx1Var = chatActivityEnterView2.H3;
                t65 t65Var2 = new t65(context, a12Var2, chatActivityEnterView2.N4, new w02(cVar3, frameLayout2, (byte) 0));
                t65Var2.f0 = true;
                t65Var2.d0 = true;
                t65Var2.P = an.M(220.0f);
                t65Var2.O = 0;
                float f3 = ChatActivityEnterView.s9;
                wd2 I0 = chatActivityEnterView2.I0();
                go0 go0Var = chatActivityEnterView2.N1;
                if (go0Var != null && I0 != null && (eo0Var2 = I0.r) != null && (wn0Var = eo0Var2.w) != null) {
                    eo0Var = go0Var.c(t65Var2, wn0Var, false);
                } else {
                    eo0Var = null;
                }
                t65Var2.V = eo0Var;
                t65Var2.c0 = new a31(t65Var2, bueVar3, (byte) 22);
                t65Var2.b0 = new dr1(bueVar3, frameLayout2, a12Var2, (byte) 8);
                bueVar3.setLanguageMenuUp(true);
                int M0 = chatActivityEnterView2.M0(ord.A6);
                int M = layoutParams2.topMargin - an.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 < arrayList2.size() && arrayList2.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += an.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout2.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = an.M(8.0f);
                if (rx1Var != null && rx1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    rx1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = an.M(8.0f) + rx1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - an.M(8.0f);
                int M4 = (M3 - i5) - an.M(12.0f);
                if (M < an.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    t65Var2.W = i5;
                    t65Var2.a0 = M3;
                }
                int min = Math.min(i3, an.M(286.0f));
                int M5 = an.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new s8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    if (i6 < arrayList2.size()) {
                        hueVar = (hue) arrayList2.get(i6);
                    } else {
                        hueVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    if (hueVar != null) {
                        str = hueVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d93 d93Var = nt3.M0;
                    m7 m7Var = new m7(context2, charSequence, str, M0, z2);
                    int i7 = M0;
                    FrameLayout frameLayout3 = frameLayout2;
                    c cVar4 = cVar3;
                    m7Var.setBackground(ord.d0(ord.q1(0.08f, i7), 2, -1));
                    if (hueVar == null) {
                        m7Var.setOnClickListener(new vf(t65Var2, eueVar2, i6, (byte) 4));
                        eueVar = eueVar2;
                        t65Var = t65Var2;
                        M0 = i7;
                        bueVar = bueVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        hueVar2 = hueVar;
                    } else {
                        eueVar = eueVar2;
                        M0 = i7;
                        t65Var = t65Var2;
                        bueVar = bueVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        hueVar2 = hueVar;
                        m7Var.setOnClickListener(new dh(cVar, hueVar2, M0, t65Var, (byte) 3));
                    }
                    if (hueVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(i, an.M(f)));
                    i6++;
                    eueVar2 = eueVar;
                    cVar3 = cVar;
                    t65Var2 = t65Var;
                    frameLayout2 = frameLayout3;
                    chatActivityEnterView2 = chatActivityEnterView;
                    bueVar3 = bueVar;
                }
                FrameLayout frameLayout4 = frameLayout2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                bue bueVar4 = bueVar3;
                t65 t65Var3 = t65Var2;
                c cVar5 = cVar3;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout5 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout5.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                t65Var3.a(frameLayout5, Math.round(min2 / an.p) + 12, null);
                frameLayout5.setBackground(null);
                if (frameLayout5.getParent() instanceof View) {
                    ((View) frameLayout5.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new av(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = t65Var3;
                t65Var3.U = new xq1(cVar5, t65Var3, bueVar4, frameLayout4, (byte) 5);
                frameLayout4.addView(t65Var3, new FrameLayout.LayoutParams(-1, -1));
                t65Var3.setFocusableInTouchMode(true);
                t65Var3.setOnKeyListener(new x02(t65Var3, (byte) 0));
                t65Var3.requestFocus();
                t65Var3.g();
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                hc6 hc6Var = (hc6) obj7;
                TLObject tLObject = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                csc cscVar = (csc) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (tLObject != null) {
                    kq7.w1(i2).q4(authorizationform.users, false);
                    launchActivity.u0(new rh8(5, cscVar.bot_id, cscVar.scope, cscVar.public_key, str2, str3, str4, authorizationform, (TL_account.Password) tLObject));
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                hc6 hc6Var2 = (hc6) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.I1;
                if (tLObject2 instanceof hlc) {
                    hlc hlcVar = (hlc) tLObject2;
                    if (!hlcVar.chats.isEmpty()) {
                        kq7.w1(launchActivity2.S).j4(hlcVar.chats, false);
                        iArr6[0] = launchActivity2.A0(this.n, hc6Var2, num, num2, l, num3, null, hlcVar.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    hc6Var2.run();
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                launchActivity2.G0(dl.E(launchActivity2, qo6.M0(2131751377, null), qo6.M0(2131748534, null)));
                return;
            case 4:
                hu6 hu6Var = (hu6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                t59 t59Var = (t59) obj5;
                w59 w59Var = (w59) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                tcd tcdVar = (tcd) obj;
                xu6 xu6Var = hu6Var.w;
                z71 z71Var = hu6Var.b;
                mk4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    z71Var.i(qo6.a0(null, null, 2131745529, t59Var.a), false, true);
                    if (i2 == 7) {
                        H = qo6.M0(2131745533, null);
                    } else {
                        H = qo6.H(',', "SMSFeePurchaseTextDays", i2);
                    }
                    z71Var.g(H, false);
                    z71Var.setLoading(false);
                    z71Var.setOnClickListener(new hj(hu6Var, w59Var, tL_inputStorePaymentAuthCode, str7, tcdVar, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    hu6Var.e = "RESPONSE_FALSE";
                    new x51(xu6Var.d0, null).H(2131624012, qo6.a0(null, null, 2131743327, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    hu6Var.e = tL_error.text;
                    new x51(xu6Var.d0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                sgb sgbVar = (sgb) obj8;
                ((boolean[]) obj7)[0] = true;
                sgbVar.Y((vh7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new bfb(sgbVar, (boolean[]) obj3, this.n, (qhe) obj2, (qhe) obj));
                return;
        }
    }

    public z02(sgb sgbVar, boolean[] zArr, vh7 vh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, qhe qheVar, qhe qheVar2) {
        this.a = (byte) 5;
        this.b = sgbVar;
        this.e = zArr;
        this.d = vh7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = qheVar;
        this.r = qheVar2;
    }

    public z02(c cVar, a12 a12Var, FrameLayout frameLayout, bue bueVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, eue eueVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = a12Var;
        this.d = frameLayout;
        this.e = bueVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = eueVar;
    }

    public z02(c cVar, bue bueVar, FrameLayout frameLayout, a12 a12Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, eue eueVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = bueVar;
        this.d = frameLayout;
        this.c = a12Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = eueVar;
    }

    public z02(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.e = obj;
        this.d = obj2;
        this.n = i;
        this.c = obj3;
        this.s = obj4;
        this.f = obj5;
        this.h = obj6;
        this.r = obj7;
    }
}
