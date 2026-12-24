package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
public final class zg5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zg5(o6b o6bVar, TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer, long j, long j2, cqc cqcVar) {
        this.d = o6bVar;
        this.e = tL_inputInvoiceStarGiftTransfer;
        this.b = j;
        this.c = j2;
        this.f = cqcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((yg5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, tL_error);
                return;
            default:
                final o6b o6bVar = (o6b) obj3;
                final TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = (TLRPC.TL_inputInvoiceStarGiftTransfer) obj2;
                final cqc cqcVar = (cqc) obj;
                final long j = this.b;
                final long j2 = this.c;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.PaymentForm;
                        o6b o6bVar2 = o6b.this;
                        cqc cqcVar2 = cqcVar;
                        if (z) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                            int i = 0;
                            pk7.u1(o6bVar2.a).m4(paymentForm.users, false);
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftTransfer;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = paymentForm.invoice.prices;
                            int size = arrayList.size();
                            long j3 = 0;
                            while (i < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                                i++;
                                j3 += tL_labeledPrice.amount;
                            }
                            ConnectionsManager.getInstance(o6bVar2.a).sendRequest(tLMethod_payments_sendStarsForm, new k3b(o6bVar2, j, j2, cqcVar2, j3));
                            return;
                        }
                        TLRPC.TL_error tL_error2 = tL_error;
                        cqcVar2.a(tL_error2);
                        b41 Z = o6bVar2.j().Z(tL_error2);
                        Z.u = true;
                        Z.j();
                    }
                });
                return;
        }
    }

    public zg5(GroupCallMessagesController groupCallMessagesController, yg5 yg5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = yg5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}
