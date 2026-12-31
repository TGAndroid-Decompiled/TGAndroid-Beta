package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
public final class ws1 implements m12 {
    public final wu1 a;

    public ws1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override
    public final void A0() {
        this.a.e0.W();
    }

    @Override
    public final boolean G1() {
        return false;
    }

    @Override
    public final void V(s8d s8dVar) {
        String p = iif.p(s8dVar);
        wu1 wu1Var = this.a;
        if (wu1Var.e0 != null && s8dVar != null && !TextUtils.isEmpty(p)) {
            xr1 xr1Var = wu1Var.e0;
            xr1Var.setFieldText("@" + p + " ");
            wu1Var.e0.v1();
        }
    }

    @Override
    public final boolean Z() {
        return this.a.pa();
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        l51 l51Var;
        HashMap<Object, Object> hashMap;
        int i4;
        boolean z5;
        int i5;
        int i6;
        boolean z6;
        ArrayList arrayList;
        boolean z7;
        HashMap<Object, Object> hashMap2;
        boolean z8;
        String str;
        boolean z9;
        String str2;
        fac facVar;
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() != null && (l51Var = wu1Var.c2) != null) {
            boolean z10 = l51Var.K0;
            z77 z77Var = l51Var.O2;
            wu1Var.M5 = z77Var;
            if (z77Var != null && (facVar = z77Var.k) != null) {
                facVar.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || l51Var.s1.getSelectedPhotos().isEmpty())) {
                l51 l51Var2 = wu1Var.c2;
                if (l51Var2 != null) {
                    l51Var2.X(i);
                }
                wu1Var.db(i);
                return;
            }
            l51 l51Var3 = wu1Var.c2;
            if (l51Var3 != null && i != 8) {
                l51Var3.V(true);
            }
            HashMap<Object, Object> selectedPhotos = wu1Var.c2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = wu1Var.c2.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                int ceil = (int) Math.ceil(selectedPhotos.size() / 10.0f);
                int i7 = 0;
                while (i7 < ceil) {
                    int i8 = i7 * 10;
                    int min = Math.min(10, selectedPhotos.size() - i8);
                    ArrayList arrayList2 = new ArrayList();
                    int i9 = 0;
                    while (i9 < min) {
                        int i10 = i8 + i9;
                        if (i10 >= selectedPhotosOrder.size()) {
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                        } else {
                            ds6 ds6Var = (ds6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = ds6Var.h;
                            boolean d = ds6Var.d();
                            obj.p = d;
                            boolean z11 = ds6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = ds6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && ds6Var.c()) {
                                    obj.y = ds6Var.clone();
                                }
                            } else {
                                String str3 = ds6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = ds6Var.c;
                            obj.f = ds6Var.g;
                            obj.g = ds6Var.e;
                            obj.o = z11;
                            obj.q = ds6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = ds6Var.m;
                            obj.A = ds6Var.P;
                            CharSequence charSequence = ds6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = ds6Var.n;
                            obj.j = ds6Var.r;
                            obj.h = ds6Var.x;
                            obj.k = ds6Var.s;
                            obj.r = ds6Var.L;
                            obj.t = hba.h(ds6Var.a);
                            obj.u = ds6Var.M;
                            obj.w = ds6Var.N;
                            if (!z8 && ds6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            ds6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        wu1Var.N6(((gba) arrayList2.get(0)).d, ((gba) arrayList2.get(0)).i);
                        z5 = ((gba) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    z77 z77Var2 = wu1Var.M5;
                    if (z77Var2 != null && z77Var2.F5()) {
                        ha7 ha7Var = wu1Var.D5;
                        if (ha7Var == null) {
                            ha7Var = ha7.b(wu1Var.M5.k.suggested_post);
                        }
                        ha7 ha7Var2 = ha7Var;
                        l5 accountInstance = wu1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = wu1Var.q6;
                        z77 z77Var3 = wu1Var.M5;
                        int i12 = i7;
                        z77 z77Var4 = wu1Var.q4;
                        nu1 nu1Var = wu1Var.I5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        hba.W(accountInstance, arrayList, j3, z77Var3, z77Var4, null, nu1Var, z7, z, null, null, z2, i2, i3, z5, null, wu1Var.h7(), j, z3, j2, wu1Var.t7(), ha7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        l5 accountInstance2 = wu1Var.getAccountInstance();
                        long j4 = wu1Var.q6;
                        z77 z77Var5 = wu1Var.K5;
                        z77 z77Var6 = wu1Var.q4;
                        nu1 nu1Var2 = wu1Var.I5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        hba.W(accountInstance2, arrayList2, j4, z77Var5, z77Var6, null, nu1Var2, z6, z, wu1Var.M5, null, z2, i2, i3, z5, null, wu1Var.h7(), j, z3, j2, wu1Var.t7(), wu1Var.D5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                wu1Var.K4();
                wu1Var.e0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = wu1Var.l4;
                if (i13 == -1) {
                    wu1Var.l4 = i4;
                    i13 = i4;
                }
                wu1Var.l4 = hashMap.size() + i13;
                wu1Var.Hd(true);
            }
        }
    }

    @Override
    public final void x(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void I0(Object obj) {
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
