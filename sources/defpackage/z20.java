package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class z20 extends t06 {
    public final byte e;
    public final Object f;

    public z20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, bh9 bh9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, bh9Var);
                View view = bh9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, bh9Var);
                bh9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, bh9Var);
                View view2 = bh9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, bh9Var);
                View view3 = bh9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, bh9Var);
                bh9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, bh9Var);
                bh9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, bh9Var);
                bh9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, bh9Var);
                bh9Var.a.setPressed(false);
                return;
            case 8:
                pjc pjcVar = (pjc) this.f;
                super.a(recyclerView, bh9Var);
                View view4 = bh9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof mp9) {
                    mp9 mp9Var = (mp9) view4.getBackground();
                    if (mp9Var.c) {
                        mp9Var.c = false;
                        mp9Var.invalidateSelf();
                    }
                }
                if (pjcVar.K1()) {
                    pjcVar.P1(bh9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(f73.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, bh9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, bh9 bh9Var) {
        g2a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (bh9Var.f != 0) {
                    return 0;
                }
                return t06.m(3, 0);
            case 1:
                ps0 ps0Var = (ps0) obj;
                if (ps0Var.a0.H.F1 && ps0Var.w.L(bh9Var.b())) {
                    ps0Var.f.setItemAnimator(ps0Var.n);
                    return t06.m(15, 0);
                }
                return t06.m(0, 0);
            case 2:
                if (bh9Var.f == 4 && ((eg1) bh9Var.a).H) {
                    return t06.m(3, 0);
                }
                return t06.m(0, 0);
            case 3:
                if (bh9Var.f != 5) {
                    return t06.m(0, 0);
                }
                return t06.m(3, 0);
            case 4:
                if (bh9Var.f == 1 && ((eg1) bh9Var.a).H) {
                    return t06.m(3, 0);
                }
                return t06.m(0, 0);
            case 5:
                if (bh9Var.f == 5 && u(bh9Var.b())) {
                    return t06.m(3, 0);
                }
                return t06.m(0, 0);
            case 6:
                u4a u4aVar = (u4a) obj;
                if (bh9Var.b() >= u4aVar.w && bh9Var.b() < u4aVar.x) {
                    return t06.m(3, 0);
                }
                return t06.m(0, 0);
            case 7:
                int m = t06.m(0, 0);
                nsa nsaVar = ((yra) obj).y;
                if (nsaVar.F1 && recyclerView.getAdapter() != nsaVar.V && (v = v(bh9Var)) != null && v.b) {
                    return t06.m(3, 0);
                }
                return m;
            case 8:
                pjc pjcVar = (pjc) obj;
                if (pjcVar.l3 && pjcVar.h3.H(bh9Var.b()) >= 0) {
                    boolean z = pjcVar.g3.o;
                    boolean z2 = pjcVar.k3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return t06.m(i, 0);
                }
                return t06.m(0, 0);
            default:
                if (((usc) obj).E.s(bh9Var.b())) {
                    return t06.m(12, 0);
                }
                return t06.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((ps0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((u4a) obj).J.u();
            case 8:
                pjc pjcVar = (pjc) obj;
                if (pjcVar.l3 && pjcVar.n3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, bh9 bh9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                pjc pjcVar = (pjc) obj;
                if (i != 2 || z || !pjcVar.K1()) {
                    super.n(canvas, recyclerView, bh9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        pjcVar.O1(bh9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, bh9Var, f, f2, i, z);
                ((usc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, bh9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = bh9Var.b();
                int b3 = bh9Var2.b();
                p30 p30Var = (p30) obj;
                if (p30Var.k2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    p30Var.l2.c(b2 - 1, b3 - 1);
                } else {
                    p30Var.l2.c(b2, b3);
                }
                p30Var.m2.clear();
                p30Var.m2.addAll(p30Var.l2.c);
                p30Var.p1.j(b2, b3);
                return true;
            case 1:
                ks0 ks0Var = ((ps0) obj).w;
                if (!ks0Var.L(bh9Var.b()) || !ks0Var.L(bh9Var2.b())) {
                    return false;
                }
                int b4 = bh9Var.b();
                int b5 = bh9Var2.b();
                ArrayList arrayList2 = ks0Var.n;
                lfb lfbVar = ks0Var.e;
                if (lfbVar == null || b4 < 0 || b4 >= lfbVar.i.size() || b5 < 0 || b5 >= ks0Var.e.i.size()) {
                    return true;
                }
                if (zs8.B(ks0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < ks0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((xa7) ks0Var.e.i.get(i5)).f1()));
                    }
                } else {
                    arrayList = new ArrayList(ks0Var.e.g);
                }
                if (!ks0Var.r) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    ks0Var.r = true;
                }
                xa7 xa7Var = (xa7) ks0Var.e.i.get(b4);
                xa7 xa7Var2 = (xa7) ks0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(xa7Var.f1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(xa7Var.f1()));
                ks0Var.e.C(arrayList, false);
                ks0Var.j(b4, b5);
                return true;
            case 2:
                if (bh9Var.f == bh9Var2.f) {
                    View view = bh9Var2.a;
                    if (!(view instanceof eg1) || ((eg1) view).H) {
                        bg1 bg1Var = ((ig1) obj).c;
                        int b6 = bh9Var.b();
                        int b7 = bh9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        ig1 ig1Var = bg1Var.c;
                        ArrayList arrayList3 = ig1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            ig1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        bg1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        bg1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        bg1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (bh9Var.f != bh9Var2.f) {
                    return false;
                }
                t82 t82Var = ((v82) obj).K;
                int b8 = bh9Var.b();
                int b9 = bh9Var2.b();
                v82 v82Var = (v82) t82Var.e;
                int i9 = v82Var.F0;
                zp8 zp8Var = v82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = v82Var.b0) || i11 >= i) {
                    return true;
                }
                qp8 b10 = zp8Var.b(i10);
                SparseArray sparseArray = zp8Var.a;
                sparseArray.put(i10, zp8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = v82Var.W;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = v82Var.a0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                t82Var.j(b8, b9);
                return true;
            case 4:
                if (bh9Var.f == bh9Var2.f) {
                    View view2 = bh9Var2.a;
                    if (!(view2 instanceof eg1) || ((eg1) view2).H) {
                        sb2 sb2Var = ((tb2) obj).g3;
                        int b11 = bh9Var.b();
                        int b12 = bh9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        tb2 tb2Var = sb2Var.c;
                        ub2 ub2Var = tb2Var.j3;
                        ArrayList arrayList4 = ub2Var.O;
                        if (i12 >= ub2Var.O.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            tb2Var.h3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        sb2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        sb2Var.h(b11, 3);
                        sb2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (bh9Var.f != bh9Var2.f || !u(bh9Var.b()) || !u(bh9Var2.b())) {
                    return false;
                }
                lq8 lq8Var = ((nq8) obj).b;
                int b13 = bh9Var.b();
                int b14 = bh9Var2.b();
                nq8 nq8Var = lq8Var.d;
                int i14 = nq8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = nq8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = nq8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = nq8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = nq8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                lq8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = bh9Var2.b();
                u4a u4aVar = (u4a) obj;
                ArrayList arrayList5 = u4aVar.e;
                if (b15 >= u4aVar.w && bh9Var2.b() < u4aVar.x) {
                    int b16 = bh9Var.b();
                    int b17 = bh9Var2.b();
                    int i18 = u4aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - u4aVar.w);
                    xa7 xa7Var3 = (xa7) arrayList5.get(i19);
                    xa7 xa7Var4 = (xa7) arrayList5.get(i20);
                    arrayList5.set(i19, xa7Var4);
                    arrayList5.set(i20, xa7Var3);
                    it3 q = it3.q(u4aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(xa7Var3);
                    int indexOf2 = arrayList6.indexOf(xa7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, xa7Var4);
                        arrayList6.set(indexOf2, xa7Var3);
                    }
                    q.y();
                    u4aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                yra yraVar = (yra) obj;
                ArrayList arrayList7 = yraVar.f;
                nsa nsaVar = yraVar.y;
                if (nsaVar.F1 && recyclerView.getAdapter() != nsaVar.V) {
                    g2a v = v(bh9Var);
                    g2a v2 = v(bh9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = bh9Var.b();
                        int b19 = bh9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        yraVar.j(b18, b19);
                        yraVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                pjc pjcVar = (pjc) obj;
                kjc kjcVar = pjcVar.h3;
                if (kjcVar.H(bh9Var.b()) < 0 || kjcVar.H(bh9Var.b()) != kjcVar.H(bh9Var2.b())) {
                    return false;
                }
                int b20 = bh9Var.b();
                int b21 = bh9Var2.b();
                ArrayList arrayList8 = kjcVar.E;
                if (kjcVar.N != null) {
                    int H = kjcVar.H(b20);
                    int H2 = kjcVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = kjcVar.J(b20);
                        boolean J2 = kjcVar.J(b21);
                        arrayList8.add(b21, (zhc) arrayList8.remove(b20));
                        kjcVar.j(b20, b21);
                        if (kjcVar.J(b21) != J) {
                            kjcVar.h(b21, 3);
                        }
                        if (kjcVar.J(b20) != J2) {
                            kjcVar.h(b20, 3);
                        }
                        if (kjcVar.M && (i3 = kjcVar.L) != H) {
                            kjcVar.F(i3);
                        }
                        kjcVar.M = true;
                        kjcVar.L = H;
                    }
                }
                pjcVar.R1();
                return true;
            default:
                int b22 = bh9Var.b();
                int b23 = bh9Var2.b();
                usc uscVar = (usc) obj;
                ArrayList arrayList9 = uscVar.h;
                if (!uscVar.E.s(b22) || !uscVar.E.s(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                uscVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((rsc) obj3).a));
                }
                uscVar.E.z(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, bh9Var, bh9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(bh9 bh9Var, int i) {
        boolean z;
        qpa qpaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                x20 x20Var = ((p30) obj).n1;
                if (bh9Var != null) {
                    x20Var.i1(false);
                }
                if (i != 0) {
                    x20Var.O0(false);
                    if (bh9Var != null) {
                        bh9Var.a.setPressed(true);
                    }
                }
                if (bh9Var != null) {
                    View view = bh9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                ps0 ps0Var = (ps0) obj;
                hs0 hs0Var = ps0Var.f;
                if (bh9Var != null) {
                    hs0Var.i1(false);
                }
                if (i == 0) {
                    ks0 ks0Var = ps0Var.w;
                    ArrayList arrayList = ks0Var.n;
                    if (ks0Var.e != null && ks0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < ks0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((xa7) ks0Var.e.i.get(i2)).f1()));
                        }
                        if (arrayList.size() != arrayList2.size()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList.size()) {
                                    if (arrayList.get(i3) != arrayList2.get(i3)) {
                                        z = true;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                        if (z) {
                            ks0Var.e.C(arrayList2, true);
                        }
                        ks0Var.r = false;
                    }
                    hs0Var.setItemAnimator(null);
                    return;
                }
                hs0Var.O0(false);
                if (bh9Var != null) {
                    bh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                ig1 ig1Var = (ig1) obj;
                if (i == 0) {
                    ig1Var.m0();
                } else {
                    ig1Var.b.O0(false);
                    bh9Var.a.setPressed(true);
                }
                if (bh9Var != null) {
                    View view2 = bh9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                v82 v82Var = (v82) obj;
                lyb lybVar = v82Var.L;
                if (i != 0) {
                    lybVar.setItemAnimator(v82Var.M);
                    lybVar.O0(false);
                    bh9Var.a.setPressed(true);
                    xyb.h(vxb.b5, v82Var.c, bh9Var.a);
                    return;
                }
                return;
            case 4:
                tb2 tb2Var = (tb2) obj;
                ub2 ub2Var = tb2Var.j3;
                if (i == 0) {
                    ub2Var.M = false;
                    if (tb2Var.h3) {
                        TLRPC.Chat chat = ub2Var.Y;
                        ArrayList arrayList3 = ub2Var.O;
                        ArrayList arrayList4 = ub2Var.N;
                        if (chat != null) {
                            tb2Var.h3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = ub2Var.Y;
                            tL_inputChannel.channel_id = chat2.id;
                            tL_inputChannel.access_hash = chat2.access_hash;
                            tL_channels_reorderUsernames.channel = tL_inputChannel;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((TLRPC.TL_username) arrayList4.get(i4)).active) {
                                    arrayList5.add(((TLRPC.TL_username) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((TLRPC.TL_username) arrayList3.get(i5)).active) {
                                    arrayList5.add(((TLRPC.TL_username) arrayList3.get(i5)).username);
                                }
                            }
                            tL_channels_reorderUsernames.order = arrayList5;
                            ub2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new eh2((byte) 0));
                            ub2Var.Y.usernames.clear();
                            ub2Var.Y.usernames.addAll(arrayList4);
                            ub2Var.Y.usernames.addAll(arrayList3);
                            ub2Var.getMessagesController().b4(ub2Var.Y, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ub2Var.M = true;
                tb2Var.O0(false);
                bh9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((nq8) obj).c.O0(false);
                    bh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((u4a) obj).b.O0(false);
                    bh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                yra yraVar = (yra) obj;
                wea weaVar = yraVar.n;
                if (bh9Var != null && (qpaVar = yraVar.s) != null) {
                    qpaVar.i1(false);
                }
                if (i == 0) {
                    bm.r(weaVar);
                    bm.g3(weaVar, 300L);
                    return;
                }
                return;
            case 8:
                pjc pjcVar = (pjc) obj;
                if (bh9Var != null) {
                    pjcVar.i1(false);
                }
                if (i == 0) {
                    kjc kjcVar = pjcVar.h3;
                    if (kjcVar.M) {
                        kjcVar.F(kjcVar.L);
                    }
                    if (pjcVar.m3 != null) {
                        pjcVar.N1();
                        pjcVar.m3 = null;
                        return;
                    }
                    return;
                }
                pjcVar.O0(false);
                if (bh9Var != null) {
                    View view3 = bh9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof mp9) {
                        mp9 mp9Var = (mp9) view3.getBackground();
                        if (!mp9Var.c) {
                            mp9Var.c = true;
                            mp9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        pjcVar.m3 = bh9Var;
                        pjcVar.Q1(bh9Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void r(bh9 bh9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        nq8 nq8Var = (nq8) this.f;
        if (!nq8Var.J || i - nq8Var.o0 >= nq8Var.y) {
            return true;
        }
        return false;
    }

    public final g2a v(bh9 bh9Var) {
        int b;
        ArrayList arrayList = ((yra) this.f).f;
        if (bh9Var != null && (b = bh9Var.b()) >= 0 && b < arrayList.size()) {
            return (g2a) arrayList.get(b);
        }
        return null;
    }

    private final void A(bh9 bh9Var) {
    }

    private final void B(bh9 bh9Var) {
    }

    private final void C(bh9 bh9Var) {
    }

    private final void D(bh9 bh9Var) {
    }

    private final void E(bh9 bh9Var) {
    }

    private final void F(bh9 bh9Var) {
    }

    private final void G(bh9 bh9Var) {
    }

    private final void H(bh9 bh9Var) {
    }

    private final void y(bh9 bh9Var) {
    }

    private final void z(bh9 bh9Var) {
    }

    private final void w(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2, int i, int i2, int i3) {
    }
}
