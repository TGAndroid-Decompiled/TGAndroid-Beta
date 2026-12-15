package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class yt1 implements v22 {
    public final gw1 a;

    public yt1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void A(p1 p1Var) {
        this.a.y6(p1Var);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var;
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
        TLRPC.Message message;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null && (o51Var = gw1Var.Y1) != null) {
            boolean z10 = o51Var.H0;
            xa7 xa7Var = o51Var.L2;
            gw1Var.H5 = xa7Var;
            if (xa7Var != null && (message = xa7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || o51Var.p1.getSelectedPhotos().isEmpty())) {
                o51 o51Var2 = gw1Var.Y1;
                if (o51Var2 != null) {
                    o51Var2.Y(i);
                }
                gw1Var.Pa(i);
                return;
            }
            o51 o51Var3 = gw1Var.Y1;
            if (o51Var3 != null && i != 8) {
                o51Var3.W(true);
            }
            HashMap<Object, Object> selectedPhotos = gw1Var.Y1.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = gw1Var.Y1.p1.getSelectedPhotosOrder();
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
                            qu6 qu6Var = (qu6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = qu6Var.h;
                            boolean d = qu6Var.d();
                            obj.p = d;
                            boolean z11 = qu6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = qu6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && qu6Var.c()) {
                                    obj.y = qu6Var.clone();
                                }
                            } else {
                                String str3 = qu6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = qu6Var.c;
                            obj.f = qu6Var.g;
                            obj.g = qu6Var.e;
                            obj.o = z11;
                            obj.q = qu6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = qu6Var.m;
                            obj.A = qu6Var.P;
                            CharSequence charSequence = qu6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = qu6Var.n;
                            obj.j = qu6Var.r;
                            obj.h = qu6Var.x;
                            obj.k = qu6Var.s;
                            obj.r = qu6Var.L;
                            obj.t = nga.h(qu6Var.a);
                            obj.u = qu6Var.M;
                            obj.w = qu6Var.N;
                            if (!z8 && qu6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            qu6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        gw1Var.E6(((mga) arrayList2.get(0)).d, ((mga) arrayList2.get(0)).i);
                        z5 = ((mga) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    xa7 xa7Var2 = gw1Var.H5;
                    if (xa7Var2 != null && xa7Var2.t5()) {
                        md7 md7Var = gw1Var.y5;
                        if (md7Var == null) {
                            md7Var = md7.b(gw1Var.H5.k.suggested_post);
                        }
                        md7 md7Var2 = md7Var;
                        k5 accountInstance = gw1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = gw1Var.l6;
                        xa7 xa7Var3 = gw1Var.H5;
                        int i12 = i7;
                        xa7 xa7Var4 = gw1Var.m4;
                        vv1 vv1Var = gw1Var.D5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        nga.W(accountInstance, arrayList, j3, xa7Var3, xa7Var4, null, vv1Var, z7, z, null, null, z2, i2, i3, z5, null, gw1Var.W6(), j, z3, j2, gw1Var.i7(), md7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = gw1Var.getAccountInstance();
                        long j4 = gw1Var.l6;
                        xa7 xa7Var5 = gw1Var.F5;
                        xa7 xa7Var6 = gw1Var.m4;
                        vv1 vv1Var2 = gw1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        nga.W(accountInstance2, arrayList2, j4, xa7Var5, xa7Var6, null, vv1Var2, z6, z, gw1Var.H5, null, z2, i2, i3, z5, null, gw1Var.W6(), j, z3, j2, gw1Var.i7(), gw1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                gw1Var.D4();
                gw1Var.a0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = gw1Var.h4;
                if (i13 == -1) {
                    gw1Var.h4 = i4;
                    i13 = i4;
                }
                gw1Var.h4 = hashMap.size() + i13;
                gw1Var.nd(true);
            }
        }
    }

    @Override
    public final void M0() {
        this.a.a0.V();
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return this.a.ba();
    }

    @Override
    public final void i1(TLRPC.User user) {
        String p = klc.p(user);
        gw1 gw1Var = this.a;
        if (gw1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            ws1 ws1Var = gw1Var.a0;
            ws1Var.setFieldText("@" + p + " ");
            gw1Var.a0.n1();
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
