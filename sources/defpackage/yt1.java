package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class yt1 implements v22 {
    public final hw1 a;

    public yt1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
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
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() != null && (o51Var = hw1Var.Y1) != null) {
            boolean z10 = o51Var.H0;
            ca7 ca7Var = o51Var.L2;
            hw1Var.H5 = ca7Var;
            if (ca7Var != null && (message = ca7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || o51Var.p1.getSelectedPhotos().isEmpty())) {
                o51 o51Var2 = hw1Var.Y1;
                if (o51Var2 != null) {
                    o51Var2.Y(i);
                }
                hw1Var.Ta(i);
                return;
            }
            o51 o51Var3 = hw1Var.Y1;
            if (o51Var3 != null && i != 8) {
                o51Var3.W(true);
            }
            HashMap<Object, Object> selectedPhotos = hw1Var.Y1.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = hw1Var.Y1.p1.getSelectedPhotosOrder();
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
                            vt6 vt6Var = (vt6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = vt6Var.h;
                            boolean d = vt6Var.d();
                            obj.p = d;
                            boolean z11 = vt6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = vt6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && vt6Var.c()) {
                                    obj.y = vt6Var.clone();
                                }
                            } else {
                                String str3 = vt6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = vt6Var.c;
                            obj.f = vt6Var.g;
                            obj.g = vt6Var.e;
                            obj.o = z11;
                            obj.q = vt6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = vt6Var.m;
                            obj.A = vt6Var.P;
                            CharSequence charSequence = vt6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = vt6Var.n;
                            obj.j = vt6Var.r;
                            obj.h = vt6Var.x;
                            obj.k = vt6Var.s;
                            obj.r = vt6Var.L;
                            obj.t = ifa.h(vt6Var.a);
                            obj.u = vt6Var.M;
                            obj.w = vt6Var.N;
                            if (!z8 && vt6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            vt6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        hw1Var.G6(((hfa) arrayList2.get(0)).d, ((hfa) arrayList2.get(0)).i);
                        z5 = ((hfa) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    ca7 ca7Var2 = hw1Var.H5;
                    if (ca7Var2 != null && ca7Var2.r5()) {
                        pc7 pc7Var = hw1Var.y5;
                        if (pc7Var == null) {
                            pc7Var = pc7.b(hw1Var.H5.k.suggested_post);
                        }
                        pc7 pc7Var2 = pc7Var;
                        k5 accountInstance = hw1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = hw1Var.l6;
                        ca7 ca7Var3 = hw1Var.H5;
                        int i12 = i7;
                        ca7 ca7Var4 = hw1Var.m4;
                        wv1 wv1Var = hw1Var.D5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        ifa.W(accountInstance, arrayList, j3, ca7Var3, ca7Var4, null, wv1Var, z7, z, null, null, z2, i2, i3, z5, null, hw1Var.Y6(), j, z3, j2, hw1Var.k7(), pc7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = hw1Var.getAccountInstance();
                        long j4 = hw1Var.l6;
                        ca7 ca7Var5 = hw1Var.F5;
                        ca7 ca7Var6 = hw1Var.m4;
                        wv1 wv1Var2 = hw1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        ifa.W(accountInstance2, arrayList2, j4, ca7Var5, ca7Var6, null, wv1Var2, z6, z, hw1Var.H5, null, z2, i2, i3, z5, null, hw1Var.Y6(), j, z3, j2, hw1Var.k7(), hw1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                hw1Var.F4();
                hw1Var.a0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = hw1Var.h4;
                if (i13 == -1) {
                    hw1Var.h4 = i4;
                    i13 = i4;
                }
                hw1Var.h4 = hashMap.size() + i13;
                hw1Var.pd(true);
            }
        }
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void h0() {
        this.a.a0.V();
    }

    @Override
    public final void m(p1 p1Var) {
        this.a.A6(p1Var);
    }

    @Override
    public final boolean w() {
        return this.a.fa();
    }

    @Override
    public final void z0(TLRPC.User user) {
        String p = rjc.p(user);
        hw1 hw1Var = this.a;
        if (hw1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            ws1 ws1Var = hw1Var.a0;
            ws1Var.setFieldText("@" + p + " ");
            hw1Var.a0.n1();
        }
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
