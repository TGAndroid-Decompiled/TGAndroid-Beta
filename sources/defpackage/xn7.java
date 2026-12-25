package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_sendConfirmPhoneCode;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xn7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public xn7(cg8 cg8Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, dg8 dg8Var, TLRPC.TL_error tL_error, at4 at4Var) {
        this.a = (byte) 15;
        this.b = cg8Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = dg8Var;
        this.d = tL_error;
        this.n = at4Var;
    }

    private final void a() {
        zfb zfbVar = (zfb) this.b;
        List list = (List) this.f;
        e55 e55Var = (e55) this.h;
        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) this.c;
        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) this.d;
        bl0 bl0Var = (bl0) this.e;
        Activity activity = (Activity) this.n;
        if (list.isEmpty()) {
            cn.g3(new neb(e55Var, (byte) 0));
            return;
        }
        c59 c59Var = (c59) list.get(0);
        z49 a = c59Var.a();
        if (a == null) {
            cn.g3(new neb(e55Var, (byte) 1));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(zfbVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new kq0(c59Var, bl0Var, (vwc) e55Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    private final void b() {
        String str;
        zfb zfbVar = (zfb) this.b;
        TLObject tLObject = (TLObject) this.f;
        qh7 qh7Var = (qh7) this.h;
        TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.c;
        cxc cxcVar = (cxc) this.e;
        b61 b61Var = (b61) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            zfbVar.Y(qh7Var, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, cxcVar);
            return;
        }
        cxcVar.a(Boolean.FALSE);
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = "FAILED_GETTING_FORM";
        }
        b61Var.Q(2131624012, 36, uo6.a0(null, null, 2131743327, str)).j();
    }

    private final void c() {
        vib vibVar = (vib) this.b;
        nm6[] nm6VarArr = (nm6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        ql9 ql9Var = (ql9) this.e;
        nl9 nl9Var = (nl9) this.n;
        if (vibVar.m1) {
            nm6 nm6Var = nm6VarArr[0];
            if (nm6Var == null) {
                nm6Var = vibVar.I1.c(vibVar.J1);
                nm6VarArr[0] = nm6Var;
            }
            if (nm6Var != null) {
                nm6Var.setDrawStar(false);
                nm6Var.getLocationInWindow(iArr);
                TextView textView = nm6Var.I;
                nr2[] nr2VarArr = nm6Var.K;
                if (nr2VarArr[0] != null && textView.getLayout() != null) {
                    float x = textView.getX() + textView.getPaddingLeft() + nr2VarArr[0].r;
                    float y = textView.getY() + textView.getPaddingTop();
                    nr2 nr2Var = nr2VarArr[0];
                    float f = y + nr2Var.s;
                    rectF.set(x, f, nr2Var.c.getBounds().width() + x, nr2VarArr[0].c.getBounds().height() + f);
                }
                rectF.offset(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        view.getLocationInWindow(iArr);
        rectF.set(cn.M(4.0f) + iArr[0] + ql9Var.b + nl9Var.w, ((nl9Var.A - cn.M(22.0f)) / 2.0f) + iArr[1] + ql9Var.c + nl9Var.x, cn.M(26.0f) + iArr[0] + ql9Var.b + nl9Var.w, ((cn.M(22.0f) + nl9Var.A) / 2.0f) + iArr[1] + ql9Var.c + nl9Var.x);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn7.run():void");
    }

    public xn7(wx1 wx1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, op1 op1Var, String str, at1 at1Var) {
        this.a = (byte) 6;
        this.b = wx1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = op1Var;
        this.e = str;
        this.n = at1Var;
    }

    public xn7(gx1 gx1Var, ef efVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, qh7 qh7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = gx1Var;
        this.c = efVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = qh7Var;
        this.d = tL_error;
    }

    public xn7(zfb zfbVar, TLObject tLObject, qh7 qh7Var, TLRPC.InputInvoice inputInvoice, cxc cxcVar, b61 b61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = zfbVar;
        this.f = tLObject;
        this.h = qh7Var;
        this.c = inputInvoice;
        this.e = cxcVar;
        this.n = b61Var;
        this.d = tL_error;
    }

    public xn7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public xn7(TLRPC.TL_error tL_error, cxc cxcVar, TLObject tLObject, cq7 cq7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, cxc cxcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = cxcVar;
        this.h = tLObject;
        this.b = cq7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = cxcVar2;
    }

    public xn7(LaunchActivity launchActivity, ef efVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TLMethod_account_sendConfirmPhoneCode tLMethod_account_sendConfirmPhoneCode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = efVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = tLMethod_account_sendConfirmPhoneCode;
    }
}
