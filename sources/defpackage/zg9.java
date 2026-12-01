package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class zg9 implements nhc {
    public final byte a;
    public final fi9 b;
    public final qec[] c;

    public zg9(fi9 fi9Var, qec[] qecVarArr, byte b) {
        this.a = b;
        this.b = fi9Var;
        this.c = qecVarArr;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        qec[] qecVarArr = this.c;
        fi9 fi9Var = this.b;
        cdc cdcVar = (cdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                fi9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                wh9 wh9Var = fi9Var.e;
                boolean contains = wh9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = wh9Var.l;
                if (!contains) {
                    if (hashSet.isEmpty()) {
                        ArrayList arrayList = wh9Var.h;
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
                wh9Var.p();
                qec qecVar = qecVarArr[0];
                if (qecVar != null) {
                    qecVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                fi9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                wh9 wh9Var2 = fi9Var.e;
                boolean contains2 = wh9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = wh9Var2.k;
                if (!contains2) {
                    if (hashSet2.isEmpty()) {
                        ArrayList arrayList2 = wh9Var2.g;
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
                wh9Var2.p();
                qec qecVar2 = qecVarArr[0];
                if (qecVar2 != null) {
                    qecVar2.g3.O(true);
                    return;
                }
                return;
            case 2:
                fi9Var.k0(qecVarArr, cdcVar, view);
                return;
            default:
                fi9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                wh9 wh9Var3 = fi9Var.e;
                boolean contains3 = wh9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = wh9Var3.m;
                if (!contains3) {
                    if (hashSet3.isEmpty()) {
                        ArrayList arrayList3 = wh9Var3.i;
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
                wh9Var3.p();
                qec qecVar3 = qecVarArr[0];
                if (qecVar3 != null) {
                    qecVar3.g3.O(true);
                    return;
                }
                return;
        }
    }
}
