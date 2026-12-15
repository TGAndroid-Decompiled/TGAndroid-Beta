package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class y88 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public y88(vda vdaVar, TLObject tLObject, TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 21;
        this.c = vdaVar;
        this.d = tLObject;
        this.e = tL_inputStorePaymentGiftPremium;
        this.b = tL_error;
        this.f = tL_payments_canPurchaseStore;
    }

    private final void a() {
        nga ngaVar = (nga) this.c;
        zfa zfaVar = (zfa) this.b;
        TLRPC.Document document = (TLRPC.Document) this.e;
        xa7 xa7Var = (xa7) this.f;
        zfaVar.l = null;
        zfaVar.m.k.attachPath = ((File) this.d).toString();
        if (!document.thumbs.isEmpty()) {
            TLRPC.PhotoSize photoSize = document.thumbs.get(0);
            if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                zfaVar.g = photoSize;
                zfaVar.h = document;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(xa7Var.k);
        ngaVar.getMessagesStorage().m1(arrayList, false, true, false, 0, false, xa7Var.r1 ? 1 : 0, 0L);
        zfaVar.p = true;
        ngaVar.L(zfaVar, -1);
        ngaVar.getNotificationCenter().k(ov7.n0, zfaVar.m.k);
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y88.b():void");
    }

    private final void c() {
        a7b a7bVar = (a7b) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        xg2 xg2Var = (xg2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            xg2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            ij7.s1(a7bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            pVar.a1 = new jpa(xg2Var, (byte) 10);
            e Q = LaunchActivity.Q();
            if (Q == 0) {
                return;
            }
            if (bm.v1(Q)) {
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(pVar, obj);
                return;
            }
            Q.presentFragment(pVar);
            return;
        }
        xg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    private final void d() {
        a7b a7bVar = (a7b) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        wz4 wz4Var = (wz4) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            wz4Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            ij7.s1(a7bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            pVar.a1 = new jpa(wz4Var, (byte) 9);
            e Q = LaunchActivity.Q();
            if (Q == 0) {
                return;
            }
            if (bm.v1(Q)) {
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(pVar, obj);
                return;
            }
            Q.presentFragment(pVar);
            return;
        }
        wz4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y88.run():void");
    }

    public y88(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = tL_error;
        this.e = obj3;
        this.f = obj4;
    }

    public y88(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public y88(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.b = tL_error;
    }
}
