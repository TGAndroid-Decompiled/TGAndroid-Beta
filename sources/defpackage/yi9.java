package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class yi9 implements dkc {
    public final byte a;
    public final ek9 b;
    public final fhc[] c;

    public yi9(ek9 ek9Var, fhc[] fhcVarArr, byte b) {
        this.a = b;
        this.b = ek9Var;
        this.c = fhcVarArr;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        fhc[] fhcVarArr = this.c;
        ek9 ek9Var = this.b;
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                ek9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                vj9 vj9Var = ek9Var.e;
                boolean contains = vj9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = vj9Var.l;
                if (!contains) {
                    if (hashSet.isEmpty()) {
                        ArrayList arrayList = vj9Var.h;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj3 = arrayList.get(i2);
                            i2++;
                            int i3 = ((TL_stars.starGiftAttributeBackdrop) obj3).backdrop_id;
                            if (i3 != i) {
                                hashSet.add(Integer.valueOf(i3));
                            }
                        }
                    } else {
                        hashSet.add(Integer.valueOf(i));
                    }
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                vj9Var.p();
                fhc fhcVar = fhcVarArr[0];
                if (fhcVar != null) {
                    fhcVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                ek9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                vj9 vj9Var2 = ek9Var.e;
                boolean contains2 = vj9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = vj9Var2.k;
                if (!contains2) {
                    if (hashSet2.isEmpty()) {
                        ArrayList arrayList2 = vj9Var2.g;
                        int size2 = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj4 = arrayList2.get(i4);
                            i4++;
                            long j2 = ((TL_stars.starGiftAttributeModel) obj4).document.id;
                            if (j2 != j) {
                                hashSet2.add(Long.valueOf(j2));
                            }
                        }
                    } else {
                        hashSet2.add(Long.valueOf(j));
                    }
                } else {
                    hashSet2.remove(Long.valueOf(j));
                }
                vj9Var2.p();
                fhc fhcVar2 = fhcVarArr[0];
                if (fhcVar2 != null) {
                    fhcVar2.g3.O(true);
                    return;
                }
                return;
            case 2:
                ek9Var.l0(fhcVarArr, rfcVar, view);
                return;
            default:
                ek9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                vj9 vj9Var3 = ek9Var.e;
                boolean contains3 = vj9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = vj9Var3.m;
                if (!contains3) {
                    if (hashSet3.isEmpty()) {
                        ArrayList arrayList3 = vj9Var3.i;
                        int size3 = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj5 = arrayList3.get(i5);
                            i5++;
                            long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                            if (j4 != j3) {
                                hashSet3.add(Long.valueOf(j4));
                            }
                        }
                    } else {
                        hashSet3.add(Long.valueOf(j3));
                    }
                } else {
                    hashSet3.remove(Long.valueOf(j3));
                }
                vj9Var3.p();
                fhc fhcVar3 = fhcVarArr[0];
                if (fhcVar3 != null) {
                    fhcVar3.g3.O(true);
                    return;
                }
                return;
        }
    }
}
