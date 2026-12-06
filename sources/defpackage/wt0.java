package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wt0 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public wt0(eu0 eu0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = eu0Var;
        this.e = tL_error;
        this.f = twoStepVerificationActivity;
        this.h = activity;
        this.b = z;
        this.c = j;
        this.n = tLObject;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        ArrayList arrayList5;
        switch (this.a) {
            case 0:
                ((eu0) this.d).t0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                yw6 yw6Var = (yw6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                qm6 qm6Var = (qm6) this.n;
                long j = this.c;
                yw6Var.getMessagesController().k4((ArrayList) this.e, z2);
                yw6Var.getMessagesController().d4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    k97 k97Var = (k97) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) qm6Var.f(k97.B0(k97Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(k97Var.f1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            k97 k97Var2 = (k97) arrayList.get(i2);
                            k97Var2.C = k97Var;
                            k97Var2.m();
                            TLRPC.MessageAction messageAction = k97Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                k97Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                k97Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                k97Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                k97Var2.p0(null, z);
                            }
                            i2++;
                            z = true;
                        }
                        z3 = true;
                    }
                    i++;
                    z = true;
                }
                if (z3) {
                    yw6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, qm6Var);
                    return;
                }
                return;
            case 2:
                j57 j57Var = (j57) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                l57 l57Var = (l57) this.h;
                j57Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        j57Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                l57Var.run(tLObject, tL_error);
                return;
            case 3:
                x4b x4bVar = (x4b) this.d;
                fkc fkcVar = (fkc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!x4bVar.e) {
                    x4b.c("NO_BALANCE");
                    fkcVar.a(Boolean.FALSE, null);
                    return;
                }
                x4bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, fkcVar);
                return;
            default:
                tcc tccVar = (tcc) this.d;
                pcc pccVar = (pcc) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (tccVar) {
                    arrayList2 = pccVar.b;
                    arrayList3 = pccVar.d;
                    arrayList4 = pccVar.c;
                    str = pccVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((jkc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), jbc.H0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                jkc jkcVar = (jkc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                jbc.y0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new fcc(tccVar, jkcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                tccVar.L(j4, false);
                                yt7.e().k(298, 1, fg6.M0(2131743543, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                yt7.e().k(298, 1, fg6.M0(2131743544, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((jkc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, pccVar.e);
                    }
                }
                synchronized (tccVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public wt0(yw6 yw6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, qm6 qm6Var, long j) {
        this.d = yw6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = qm6Var;
        this.c = j;
    }

    public wt0(j57 j57Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, l57 l57Var) {
        this.d = j57Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = l57Var;
    }

    public wt0(x4b x4bVar, fkc fkcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = x4bVar;
        this.e = fkcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public wt0(tcc tccVar, pcc pccVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = tccVar;
        this.f = pccVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
