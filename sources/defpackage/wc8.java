package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class wc8 implements v22 {
    public final zd8 a;

    public wc8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        zd8 zd8Var = this.a;
        if (zd8Var.j0.n0 && (storyItem = zd8Var.o1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || zd8Var.i2.p1.getSelectedPhotos().isEmpty())) {
                o51 o51Var = zd8Var.i2;
                if (o51Var != null) {
                    o51Var.Y(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                zd8Var.i2.W(true);
            }
            HashMap<Object, Object> selectedPhotos = zd8Var.i2.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = zd8Var.i2.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                int i5 = 0;
                int i6 = 0;
                while (i6 < Math.ceil(selectedPhotos.size() / 10.0f)) {
                    int i7 = i6 * 10;
                    int min = Math.min(10, selectedPhotos.size() - i7);
                    ArrayList arrayList = new ArrayList();
                    for (int i8 = i5; i8 < min; i8++) {
                        int i9 = i7 + i8;
                        if (i9 < selectedPhotosOrder.size()) {
                            vt6 vt6Var = (vt6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = vt6Var.b;
                            if (!z8 && (str2 = vt6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = vt6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = vt6Var.c;
                            obj.f = vt6Var.g;
                            obj.o = z8;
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
                            arrayList.add(obj);
                            vt6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((hfa) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = zd8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = zd8Var.b1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    ifa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, zd8Var.B1.getSendMonoForumPeerId(), zd8Var.B1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                zd8Var.B1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                zd8Var.U(z5);
            }
        }
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void h0() {
        this.a.B1.V();
    }

    @Override
    public final void m(p1 p1Var) {
        ru7.f(this.a.c2).d(p1Var);
    }

    @Override
    public final boolean w() {
        return this.a.A0();
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        zd8 zd8Var = this.a;
        TL_stories.StoryItem storyItem = zd8Var.o1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = zd8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = zd8Var.b1;
            cr3 cr3Var = ifa.J;
            new Thread(new fda(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            zd8Var.U(z3);
        }
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }
}
