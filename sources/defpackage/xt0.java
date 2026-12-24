package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xt0 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public xt0(fu0 fu0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = fu0Var;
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
                ((fu0) this.d).u0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                uz6 uz6Var = (uz6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                kp6 kp6Var = (kp6) this.n;
                long j = this.c;
                uz6Var.getMessagesController().m4((ArrayList) this.e, z2);
                uz6Var.getMessagesController().f4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    fc7 fc7Var = (fc7) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) kp6Var.f(fc7.E0(fc7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(fc7Var.i1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            fc7 fc7Var2 = (fc7) arrayList.get(i2);
                            fc7Var2.C = fc7Var;
                            fc7Var2.m();
                            TLRPC.MessageAction messageAction = fc7Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                fc7Var2.r0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                fc7Var2.n0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                fc7Var2.q0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                fc7Var2.q0(null, z);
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
                    uz6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, kp6Var);
                    return;
                }
                return;
            case 2:
                f87 f87Var = (f87) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                h87 h87Var = (h87) this.h;
                f87Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        f87Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                h87Var.run(tLObject, tL_error);
                return;
            case 3:
                a9b a9bVar = (a9b) this.d;
                vpc vpcVar = (vpc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!a9bVar.e) {
                    a9b.c("NO_BALANCE");
                    vpcVar.a(Boolean.FALSE, null);
                    return;
                }
                a9bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, vpcVar);
                return;
            default:
                bic bicVar = (bic) this.d;
                whc whcVar = (whc) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (bicVar) {
                    arrayList2 = whcVar.b;
                    arrayList3 = whcVar.d;
                    arrayList4 = whcVar.c;
                    str = whcVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((zpc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), qgc.I0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                zpc zpcVar = (zpc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                qgc.z0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new mhc(bicVar, zpcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                bicVar.L(j4, false);
                                xw7.e().k(301, 1, wi6.M0(2131743423, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                xw7.e().k(301, 1, wi6.M0(2131743424, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((zpc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, whcVar.e);
                    }
                }
                synchronized (bicVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public xt0(uz6 uz6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, kp6 kp6Var, long j) {
        this.d = uz6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = kp6Var;
        this.c = j;
    }

    public xt0(f87 f87Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, h87 h87Var) {
        this.d = f87Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = h87Var;
    }

    public xt0(a9b a9bVar, vpc vpcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = a9bVar;
        this.e = vpcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public xt0(bic bicVar, whc whcVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = bicVar;
        this.f = whcVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
