package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class z20 extends v06 {
    public final byte e;
    public final Object f;

    public z20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, eh9 eh9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, eh9Var);
                View view = eh9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, eh9Var);
                eh9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, eh9Var);
                View view2 = eh9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, eh9Var);
                View view3 = eh9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, eh9Var);
                eh9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, eh9Var);
                eh9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, eh9Var);
                eh9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, eh9Var);
                eh9Var.a.setPressed(false);
                return;
            case 8:
                wjc wjcVar = (wjc) this.f;
                super.a(recyclerView, eh9Var);
                View view4 = eh9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof qp9) {
                    qp9 qp9Var = (qp9) view4.getBackground();
                    if (qp9Var.c) {
                        qp9Var.c = false;
                        qp9Var.invalidateSelf();
                    }
                }
                if (wjcVar.K1()) {
                    wjcVar.P1(eh9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(f73.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, eh9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, eh9 eh9Var) {
        j2a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (eh9Var.f != 0) {
                    return 0;
                }
                return v06.m(3, 0);
            case 1:
                ps0 ps0Var = (ps0) obj;
                if (ps0Var.a0.H.F1 && ps0Var.w.L(eh9Var.b())) {
                    ps0Var.f.setItemAnimator(ps0Var.n);
                    return v06.m(15, 0);
                }
                return v06.m(0, 0);
            case 2:
                if (eh9Var.f == 4 && ((eg1) eh9Var.a).H) {
                    return v06.m(3, 0);
                }
                return v06.m(0, 0);
            case 3:
                if (eh9Var.f != 5) {
                    return v06.m(0, 0);
                }
                return v06.m(3, 0);
            case 4:
                if (eh9Var.f == 1 && ((eg1) eh9Var.a).H) {
                    return v06.m(3, 0);
                }
                return v06.m(0, 0);
            case 5:
                if (eh9Var.f == 5 && u(eh9Var.b())) {
                    return v06.m(3, 0);
                }
                return v06.m(0, 0);
            case 6:
                x4a x4aVar = (x4a) obj;
                if (eh9Var.b() >= x4aVar.w && eh9Var.b() < x4aVar.x) {
                    return v06.m(3, 0);
                }
                return v06.m(0, 0);
            case 7:
                int m = v06.m(0, 0);
                qsa qsaVar = ((bsa) obj).y;
                if (qsaVar.F1 && recyclerView.getAdapter() != qsaVar.V && (v = v(eh9Var)) != null && v.b) {
                    return v06.m(3, 0);
                }
                return m;
            case 8:
                wjc wjcVar = (wjc) obj;
                if (wjcVar.l3 && wjcVar.h3.H(eh9Var.b()) >= 0) {
                    boolean z = wjcVar.g3.o;
                    boolean z2 = wjcVar.k3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return v06.m(i, 0);
                }
                return v06.m(0, 0);
            default:
                if (((ctc) obj).E.s(eh9Var.b())) {
                    return v06.m(12, 0);
                }
                return v06.m(0, 0);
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
                return ((x4a) obj).J.u();
            case 8:
                wjc wjcVar = (wjc) obj;
                if (wjcVar.l3 && wjcVar.n3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, eh9 eh9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                wjc wjcVar = (wjc) obj;
                if (i != 2 || z || !wjcVar.K1()) {
                    super.n(canvas, recyclerView, eh9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        wjcVar.O1(eh9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, eh9Var, f, f2, i, z);
                ((ctc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, eh9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = eh9Var.b();
                int b3 = eh9Var2.b();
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
                if (!ks0Var.L(eh9Var.b()) || !ks0Var.L(eh9Var2.b())) {
                    return false;
                }
                int b4 = eh9Var.b();
                int b5 = eh9Var2.b();
                ArrayList arrayList2 = ks0Var.n;
                ofb ofbVar = ks0Var.e;
                if (ofbVar == null || b4 < 0 || b4 >= ofbVar.i.size() || b5 < 0 || b5 >= ks0Var.e.i.size()) {
                    return true;
                }
                if (ct8.B(ks0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < ks0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((ab7) ks0Var.e.i.get(i5)).f1()));
                    }
                } else {
                    arrayList = new ArrayList(ks0Var.e.g);
                }
                if (!ks0Var.r) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    ks0Var.r = true;
                }
                ab7 ab7Var = (ab7) ks0Var.e.i.get(b4);
                ab7 ab7Var2 = (ab7) ks0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(ab7Var.f1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(ab7Var.f1()));
                ks0Var.e.C(arrayList, false);
                ks0Var.j(b4, b5);
                return true;
            case 2:
                if (eh9Var.f == eh9Var2.f) {
                    View view = eh9Var2.a;
                    if (!(view instanceof eg1) || ((eg1) view).H) {
                        bg1 bg1Var = ((ig1) obj).c;
                        int b6 = eh9Var.b();
                        int b7 = eh9Var2.b();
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
                if (eh9Var.f != eh9Var2.f) {
                    return false;
                }
                t82 t82Var = ((v82) obj).K;
                int b8 = eh9Var.b();
                int b9 = eh9Var2.b();
                v82 v82Var = (v82) t82Var.e;
                int i9 = v82Var.F0;
                cq8 cq8Var = v82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = v82Var.b0) || i11 >= i) {
                    return true;
                }
                tp8 b10 = cq8Var.b(i10);
                SparseArray sparseArray = cq8Var.a;
                sparseArray.put(i10, cq8Var.b(i11));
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
                if (eh9Var.f == eh9Var2.f) {
                    View view2 = eh9Var2.a;
                    if (!(view2 instanceof eg1) || ((eg1) view2).H) {
                        sb2 sb2Var = ((tb2) obj).g3;
                        int b11 = eh9Var.b();
                        int b12 = eh9Var2.b();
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
                if (eh9Var.f != eh9Var2.f || !u(eh9Var.b()) || !u(eh9Var2.b())) {
                    return false;
                }
                oq8 oq8Var = ((qq8) obj).b;
                int b13 = eh9Var.b();
                int b14 = eh9Var2.b();
                qq8 qq8Var = oq8Var.d;
                int i14 = qq8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = qq8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = qq8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = qq8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = qq8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                oq8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = eh9Var2.b();
                x4a x4aVar = (x4a) obj;
                ArrayList arrayList5 = x4aVar.e;
                if (b15 >= x4aVar.w && eh9Var2.b() < x4aVar.x) {
                    int b16 = eh9Var.b();
                    int b17 = eh9Var2.b();
                    int i18 = x4aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - x4aVar.w);
                    ab7 ab7Var3 = (ab7) arrayList5.get(i19);
                    ab7 ab7Var4 = (ab7) arrayList5.get(i20);
                    arrayList5.set(i19, ab7Var4);
                    arrayList5.set(i20, ab7Var3);
                    kt3 q = kt3.q(x4aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(ab7Var3);
                    int indexOf2 = arrayList6.indexOf(ab7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, ab7Var4);
                        arrayList6.set(indexOf2, ab7Var3);
                    }
                    q.y();
                    x4aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                bsa bsaVar = (bsa) obj;
                ArrayList arrayList7 = bsaVar.f;
                qsa qsaVar = bsaVar.y;
                if (qsaVar.F1 && recyclerView.getAdapter() != qsaVar.V) {
                    j2a v = v(eh9Var);
                    j2a v2 = v(eh9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = eh9Var.b();
                        int b19 = eh9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        bsaVar.j(b18, b19);
                        bsaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                wjc wjcVar = (wjc) obj;
                rjc rjcVar = wjcVar.h3;
                if (rjcVar.H(eh9Var.b()) < 0 || rjcVar.H(eh9Var.b()) != rjcVar.H(eh9Var2.b())) {
                    return false;
                }
                int b20 = eh9Var.b();
                int b21 = eh9Var2.b();
                ArrayList arrayList8 = rjcVar.E;
                if (rjcVar.N != null) {
                    int H = rjcVar.H(b20);
                    int H2 = rjcVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = rjcVar.J(b20);
                        boolean J2 = rjcVar.J(b21);
                        arrayList8.add(b21, (gic) arrayList8.remove(b20));
                        rjcVar.j(b20, b21);
                        if (rjcVar.J(b21) != J) {
                            rjcVar.h(b21, 3);
                        }
                        if (rjcVar.J(b20) != J2) {
                            rjcVar.h(b20, 3);
                        }
                        if (rjcVar.M && (i3 = rjcVar.L) != H) {
                            rjcVar.F(i3);
                        }
                        rjcVar.M = true;
                        rjcVar.L = H;
                    }
                }
                wjcVar.R1();
                return true;
            default:
                int b22 = eh9Var.b();
                int b23 = eh9Var2.b();
                ctc ctcVar = (ctc) obj;
                ArrayList arrayList9 = ctcVar.h;
                if (!ctcVar.E.s(b22) || !ctcVar.E.s(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                ctcVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((zsc) obj3).a));
                }
                ctcVar.E.z(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, eh9Var, eh9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(eh9 eh9Var, int i) {
        boolean z;
        tpa tpaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                x20 x20Var = ((p30) obj).n1;
                if (eh9Var != null) {
                    x20Var.i1(false);
                }
                if (i != 0) {
                    x20Var.O0(false);
                    if (eh9Var != null) {
                        eh9Var.a.setPressed(true);
                    }
                }
                if (eh9Var != null) {
                    View view = eh9Var.a;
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
                if (eh9Var != null) {
                    hs0Var.i1(false);
                }
                if (i == 0) {
                    ks0 ks0Var = ps0Var.w;
                    ArrayList arrayList = ks0Var.n;
                    if (ks0Var.e != null && ks0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < ks0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((ab7) ks0Var.e.i.get(i2)).f1()));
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
                if (eh9Var != null) {
                    eh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                ig1 ig1Var = (ig1) obj;
                if (i == 0) {
                    ig1Var.m0();
                } else {
                    ig1Var.b.O0(false);
                    eh9Var.a.setPressed(true);
                }
                if (eh9Var != null) {
                    View view2 = eh9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                v82 v82Var = (v82) obj;
                syb sybVar = v82Var.L;
                if (i != 0) {
                    sybVar.setItemAnimator(v82Var.M);
                    sybVar.O0(false);
                    eh9Var.a.setPressed(true);
                    ezb.h(cyb.b5, v82Var.c, eh9Var.a);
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
                eh9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((qq8) obj).c.O0(false);
                    eh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((x4a) obj).b.O0(false);
                    eh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                bsa bsaVar = (bsa) obj;
                zea zeaVar = bsaVar.n;
                if (eh9Var != null && (tpaVar = bsaVar.s) != null) {
                    tpaVar.i1(false);
                }
                if (i == 0) {
                    bm.r(zeaVar);
                    bm.g3(zeaVar, 300L);
                    return;
                }
                return;
            case 8:
                wjc wjcVar = (wjc) obj;
                if (eh9Var != null) {
                    wjcVar.i1(false);
                }
                if (i == 0) {
                    rjc rjcVar = wjcVar.h3;
                    if (rjcVar.M) {
                        rjcVar.F(rjcVar.L);
                    }
                    if (wjcVar.m3 != null) {
                        wjcVar.N1();
                        wjcVar.m3 = null;
                        return;
                    }
                    return;
                }
                wjcVar.O0(false);
                if (eh9Var != null) {
                    View view3 = eh9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof qp9) {
                        qp9 qp9Var = (qp9) view3.getBackground();
                        if (!qp9Var.c) {
                            qp9Var.c = true;
                            qp9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        wjcVar.m3 = eh9Var;
                        wjcVar.Q1(eh9Var);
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
    public final void r(eh9 eh9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        qq8 qq8Var = (qq8) this.f;
        if (!qq8Var.J || i - qq8Var.o0 >= qq8Var.y) {
            return true;
        }
        return false;
    }

    public final j2a v(eh9 eh9Var) {
        int b;
        ArrayList arrayList = ((bsa) this.f).f;
        if (eh9Var != null && (b = eh9Var.b()) >= 0 && b < arrayList.size()) {
            return (j2a) arrayList.get(b);
        }
        return null;
    }

    private final void A(eh9 eh9Var) {
    }

    private final void B(eh9 eh9Var) {
    }

    private final void C(eh9 eh9Var) {
    }

    private final void D(eh9 eh9Var) {
    }

    private final void E(eh9 eh9Var) {
    }

    private final void F(eh9 eh9Var) {
    }

    private final void G(eh9 eh9Var) {
    }

    private final void H(eh9 eh9Var) {
    }

    private final void y(eh9 eh9Var) {
    }

    private final void z(eh9 eh9Var) {
    }

    private final void w(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2, int i, int i2, int i3) {
    }
}
