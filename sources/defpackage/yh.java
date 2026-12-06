package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class yh implements td, j59, fj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public yh(gj0 gj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, ij0 ij0Var) {
        this.a = (byte) 1;
        this.c = gj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = ij0Var;
    }

    @Override
    public final void a(defpackage.kj0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh.a(kj0, java.util.List):void");
    }

    @Override
    public final void g(kj0 kj0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj6;
                pv8 a = ((sv8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, gj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new po0((mkc) obj3, list, kj0Var, (mkc) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                pv8 a2 = ((sv8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, gj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new po0((wo0) obj3, list, kj0Var, (wo0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                TLRPC.User user = (TLRPC.User) obj6;
                k5 k5Var = (k5) obj5;
                gw1 gw1Var = (gw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k97 k97Var = (k97) obj2;
                ni2[] ni2VarArr = (ni2[]) obj;
                if (user != null) {
                    gk7 a0 = gk7.a0(k5Var.a);
                    a0.a.b(new xi7(a0, gw1Var.a(), user.id, (byte) 3));
                } else {
                    gk7 a02 = gk7.a0(k5Var.a);
                    a02.a.b(new xi7(a02, gw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = k97Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ni2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (gw1Var.getParentActivity() != null) {
                        gw1Var.i6();
                        UndoView undoView = gw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new nf(k5Var, (byte) 0));
                return;
            default:
                c78 c78Var = (c78) obj6;
                r78 r78Var = c78Var.a;
                r78Var.Z[0].setText((String) obj5);
                r78Var.Z[1].setText((String) obj4);
                r78Var.Z[2].setText((String) obj3);
                r78Var.Q1(true, true);
                c78Var.c((k58) obj2, (et4) obj);
                return;
        }
    }

    public yh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public yh(TLRPC.User user, k5 k5Var, gw1 gw1Var, TLRPC.Chat chat, k97 k97Var, ni2[] ni2VarArr, nvb nvbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = gw1Var;
        this.e = chat;
        this.f = k97Var;
        this.h = ni2VarArr;
    }
}
