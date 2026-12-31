package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zt0 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public zt0(gu0 gu0Var, jxb jxbVar, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = gu0Var;
        this.e = jxbVar;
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
                ((gu0) this.d).A0((jxb) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                cw6 cw6Var = (cw6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                bm6 bm6Var = (bm6) this.n;
                long j = this.c;
                cw6Var.getMessagesController().o4((ArrayList) this.e, z2);
                cw6Var.getMessagesController().h4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    z77 z77Var = (z77) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) bm6Var.f(z77.E0(z77Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(z77Var.j1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            z77 z77Var2 = (z77) arrayList.get(i2);
                            z77Var2.C = z77Var;
                            z77Var2.m();
                            gac gacVar = z77Var2.k.action;
                            if (gacVar instanceof scc) {
                                z77Var2.r0(null, null);
                            } else if (gacVar instanceof kbc) {
                                z77Var2.n0(null);
                            } else if (gacVar instanceof ncc) {
                                z77Var2.q0(null, false);
                            } else if (gacVar instanceof occ) {
                                z77Var2.q0(null, z);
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
                    cw6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, bm6Var);
                    return;
                }
                return;
            case 2:
                j47 j47Var = (j47) this.d;
                jxb jxbVar = (jxb) this.e;
                TLObject tLObject = (TLObject) this.n;
                csb csbVar = (csb) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                l47 l47Var = (l47) this.h;
                j47Var.getClass();
                if (jxbVar == null) {
                    rld rldVar = (rld) tLObject;
                    if (csbVar == null && z4) {
                        j47Var.a.put(j2, rldVar);
                    }
                }
                l47Var.run(tLObject, jxbVar);
                return;
            case 3:
                l0b l0bVar = (l0b) this.d;
                rjf rjfVar = (rjf) this.e;
                jqd jqdVar = (jqd) this.f;
                fwc fwcVar = (fwc) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!l0bVar.e) {
                    l0b.c("NO_BALANCE");
                    rjfVar.a(Boolean.FALSE, null);
                    return;
                }
                l0bVar.f(jqdVar, fwcVar, j3, tL_textWithEntities, z5, rjfVar);
                return;
            default:
                ecf ecfVar = (ecf) this.d;
                bcf bcfVar = (bcf) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                jxb jxbVar2 = (jxb) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (ecfVar) {
                    arrayList2 = bcfVar.b;
                    arrayList3 = bcfVar.d;
                    arrayList4 = bcfVar.c;
                    str = bcfVar.e;
                }
                if (tLObject2 instanceof qpd) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((qpd) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((vjf) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), paf.L0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (jxbVar2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(jxbVar2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                vjf vjfVar = (vjf) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                paf.y0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new kbf(ecfVar, vjfVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(jxbVar2.text)) {
                                ecfVar.U(j4, false);
                                ws7.e().k(302, 1, rf6.M0(2131743359, null));
                            } else if ("QUOTA_EXCEEDED".equals(jxbVar2.text)) {
                                ws7.e().k(302, 1, rf6.M0(2131743360, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((vjf) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, bcfVar.e);
                    }
                }
                synchronized (ecfVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public zt0(cw6 cw6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, bm6 bm6Var, long j) {
        this.d = cw6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = bm6Var;
        this.c = j;
    }

    public zt0(j47 j47Var, jxb jxbVar, TLObject tLObject, csb csbVar, boolean z, long j, l47 l47Var) {
        this.d = j47Var;
        this.e = jxbVar;
        this.n = tLObject;
        this.f = csbVar;
        this.b = z;
        this.c = j;
        this.h = l47Var;
    }

    public zt0(l0b l0bVar, rjf rjfVar, jqd jqdVar, fwc fwcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = l0bVar;
        this.e = rjfVar;
        this.f = jqdVar;
        this.h = fwcVar;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public zt0(ecf ecfVar, bcf bcfVar, TLObject tLObject, boolean z, jxb jxbVar, long j, HashSet hashSet) {
        this.d = ecfVar;
        this.f = bcfVar;
        this.n = tLObject;
        this.b = z;
        this.e = jxbVar;
        this.c = j;
        this.h = hashSet;
    }
}
