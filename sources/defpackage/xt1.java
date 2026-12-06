package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class xt1 implements v22 {
    public final gw1 a;

    public xt1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j51 j51Var;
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
        if (gw1Var.getParentActivity() != null && (j51Var = gw1Var.Y1) != null) {
            boolean z10 = j51Var.H0;
            k97 k97Var = j51Var.L2;
            gw1Var.H5 = k97Var;
            if (k97Var != null && (message = k97Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || j51Var.p1.getSelectedPhotos().isEmpty())) {
                j51 j51Var2 = gw1Var.Y1;
                if (j51Var2 != null) {
                    j51Var2.Y(i);
                }
                gw1Var.Sa(i);
                return;
            }
            j51 j51Var3 = gw1Var.Y1;
            if (j51Var3 != null && i != 8) {
                j51Var3.W(true);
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
                            ct6 ct6Var = (ct6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = ct6Var.h;
                            boolean d = ct6Var.d();
                            obj.p = d;
                            boolean z11 = ct6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = ct6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && ct6Var.c()) {
                                    obj.y = ct6Var.clone();
                                }
                            } else {
                                String str3 = ct6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = ct6Var.c;
                            obj.f = ct6Var.g;
                            obj.g = ct6Var.e;
                            obj.o = z11;
                            obj.q = ct6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = ct6Var.m;
                            obj.A = ct6Var.P;
                            CharSequence charSequence = ct6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = ct6Var.n;
                            obj.j = ct6Var.r;
                            obj.h = ct6Var.x;
                            obj.k = ct6Var.s;
                            obj.r = ct6Var.L;
                            obj.t = vea.h(ct6Var.a);
                            obj.u = ct6Var.M;
                            obj.w = ct6Var.N;
                            if (!z8 && ct6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            ct6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        gw1Var.F6(((uea) arrayList2.get(0)).d, ((uea) arrayList2.get(0)).i);
                        z5 = ((uea) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    k97 k97Var2 = gw1Var.H5;
                    if (k97Var2 != null && k97Var2.q5()) {
                        wb7 wb7Var = gw1Var.y5;
                        if (wb7Var == null) {
                            wb7Var = wb7.b(gw1Var.H5.k.suggested_post);
                        }
                        wb7 wb7Var2 = wb7Var;
                        k5 accountInstance = gw1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = gw1Var.l6;
                        k97 k97Var3 = gw1Var.H5;
                        int i12 = i7;
                        k97 k97Var4 = gw1Var.m4;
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
                        vea.W(accountInstance, arrayList, j3, k97Var3, k97Var4, null, vv1Var, z7, z, null, null, z2, i2, i3, z5, null, gw1Var.X6(), j, z3, j2, gw1Var.j7(), wb7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = gw1Var.getAccountInstance();
                        long j4 = gw1Var.l6;
                        k97 k97Var5 = gw1Var.F5;
                        k97 k97Var6 = gw1Var.m4;
                        vv1 vv1Var2 = gw1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        vea.W(accountInstance2, arrayList2, j4, k97Var5, k97Var6, null, vv1Var2, z6, z, gw1Var.H5, null, z2, i2, i3, z5, null, gw1Var.X6(), j, z3, j2, gw1Var.j7(), gw1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                gw1Var.E4();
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
                gw1Var.od(true);
            }
        }
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void e0() {
        this.a.a0.V();
    }

    @Override
    public final void n(p1 p1Var) {
        this.a.z6(p1Var);
    }

    @Override
    public final boolean x() {
        return this.a.ea();
    }

    @Override
    public final void y0(TLRPC.User user) {
        String p = ijc.p(user);
        gw1 gw1Var = this.a;
        if (gw1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            ts1 ts1Var = gw1Var.a0;
            ts1Var.setFieldText("@" + p + " ");
            gw1Var.a0.n1();
        }
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
