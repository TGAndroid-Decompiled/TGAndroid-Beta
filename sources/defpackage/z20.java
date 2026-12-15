package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class z20 extends y06 {
    public final byte e;
    public final Object f;

    public z20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, hh9 hh9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, hh9Var);
                View view = hh9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, hh9Var);
                hh9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, hh9Var);
                View view2 = hh9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, hh9Var);
                View view3 = hh9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, hh9Var);
                hh9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, hh9Var);
                hh9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, hh9Var);
                hh9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, hh9Var);
                hh9Var.a.setPressed(false);
                return;
            case 8:
                akc akcVar = (akc) this.f;
                super.a(recyclerView, hh9Var);
                View view4 = hh9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof tp9) {
                    tp9 tp9Var = (tp9) view4.getBackground();
                    if (tp9Var.c) {
                        tp9Var.c = false;
                        tp9Var.invalidateSelf();
                    }
                }
                if (akcVar.K1()) {
                    akcVar.P1(hh9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(f73.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, hh9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, hh9 hh9Var) {
        m2a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (hh9Var.f != 0) {
                    return 0;
                }
                return y06.m(3, 0);
            case 1:
                ps0 ps0Var = (ps0) obj;
                if (ps0Var.a0.H.F1 && ps0Var.w.L(hh9Var.b())) {
                    ps0Var.f.setItemAnimator(ps0Var.n);
                    return y06.m(15, 0);
                }
                return y06.m(0, 0);
            case 2:
                if (hh9Var.f == 4 && ((eg1) hh9Var.a).H) {
                    return y06.m(3, 0);
                }
                return y06.m(0, 0);
            case 3:
                if (hh9Var.f != 5) {
                    return y06.m(0, 0);
                }
                return y06.m(3, 0);
            case 4:
                if (hh9Var.f == 1 && ((eg1) hh9Var.a).H) {
                    return y06.m(3, 0);
                }
                return y06.m(0, 0);
            case 5:
                if (hh9Var.f == 5 && u(hh9Var.b())) {
                    return y06.m(3, 0);
                }
                return y06.m(0, 0);
            case 6:
                a5a a5aVar = (a5a) obj;
                if (hh9Var.b() >= a5aVar.w && hh9Var.b() < a5aVar.x) {
                    return y06.m(3, 0);
                }
                return y06.m(0, 0);
            case 7:
                int m = y06.m(0, 0);
                tsa tsaVar = ((esa) obj).y;
                if (tsaVar.F1 && recyclerView.getAdapter() != tsaVar.V && (v = v(hh9Var)) != null && v.b) {
                    return y06.m(3, 0);
                }
                return m;
            case 8:
                akc akcVar = (akc) obj;
                if (akcVar.l3 && akcVar.h3.H(hh9Var.b()) >= 0) {
                    boolean z = akcVar.g3.o;
                    boolean z2 = akcVar.k3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return y06.m(i, 0);
                }
                return y06.m(0, 0);
            default:
                if (((gtc) obj).E.s(hh9Var.b())) {
                    return y06.m(12, 0);
                }
                return y06.m(0, 0);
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
                return ((a5a) obj).J.u();
            case 8:
                akc akcVar = (akc) obj;
                if (akcVar.l3 && akcVar.n3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, hh9 hh9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                akc akcVar = (akc) obj;
                if (i != 2 || z || !akcVar.K1()) {
                    super.n(canvas, recyclerView, hh9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        akcVar.O1(hh9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, hh9Var, f, f2, i, z);
                ((gtc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, hh9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = hh9Var.b();
                int b3 = hh9Var2.b();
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
                if (!ks0Var.L(hh9Var.b()) || !ks0Var.L(hh9Var2.b())) {
                    return false;
                }
                int b4 = hh9Var.b();
                int b5 = hh9Var2.b();
                ArrayList arrayList2 = ks0Var.n;
                rfb rfbVar = ks0Var.e;
                if (rfbVar == null || b4 < 0 || b4 >= rfbVar.i.size() || b5 < 0 || b5 >= ks0Var.e.i.size()) {
                    return true;
                }
                if (ft8.B(ks0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < ks0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((db7) ks0Var.e.i.get(i5)).f1()));
                    }
                } else {
                    arrayList = new ArrayList(ks0Var.e.g);
                }
                if (!ks0Var.r) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    ks0Var.r = true;
                }
                db7 db7Var = (db7) ks0Var.e.i.get(b4);
                db7 db7Var2 = (db7) ks0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(db7Var.f1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(db7Var.f1()));
                ks0Var.e.C(arrayList, false);
                ks0Var.j(b4, b5);
                return true;
            case 2:
                if (hh9Var.f == hh9Var2.f) {
                    View view = hh9Var2.a;
                    if (!(view instanceof eg1) || ((eg1) view).H) {
                        bg1 bg1Var = ((ig1) obj).c;
                        int b6 = hh9Var.b();
                        int b7 = hh9Var2.b();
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
                if (hh9Var.f != hh9Var2.f) {
                    return false;
                }
                t82 t82Var = ((v82) obj).K;
                int b8 = hh9Var.b();
                int b9 = hh9Var2.b();
                v82 v82Var = (v82) t82Var.e;
                int i9 = v82Var.F0;
                fq8 fq8Var = v82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = v82Var.b0) || i11 >= i) {
                    return true;
                }
                wp8 b10 = fq8Var.b(i10);
                SparseArray sparseArray = fq8Var.a;
                sparseArray.put(i10, fq8Var.b(i11));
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
                if (hh9Var.f == hh9Var2.f) {
                    View view2 = hh9Var2.a;
                    if (!(view2 instanceof eg1) || ((eg1) view2).H) {
                        sb2 sb2Var = ((tb2) obj).g3;
                        int b11 = hh9Var.b();
                        int b12 = hh9Var2.b();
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
                if (hh9Var.f != hh9Var2.f || !u(hh9Var.b()) || !u(hh9Var2.b())) {
                    return false;
                }
                rq8 rq8Var = ((tq8) obj).b;
                int b13 = hh9Var.b();
                int b14 = hh9Var2.b();
                tq8 tq8Var = rq8Var.d;
                int i14 = tq8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = tq8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = tq8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = tq8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = tq8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                rq8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = hh9Var2.b();
                a5a a5aVar = (a5a) obj;
                ArrayList arrayList5 = a5aVar.e;
                if (b15 >= a5aVar.w && hh9Var2.b() < a5aVar.x) {
                    int b16 = hh9Var.b();
                    int b17 = hh9Var2.b();
                    int i18 = a5aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - a5aVar.w);
                    db7 db7Var3 = (db7) arrayList5.get(i19);
                    db7 db7Var4 = (db7) arrayList5.get(i20);
                    arrayList5.set(i19, db7Var4);
                    arrayList5.set(i20, db7Var3);
                    lt3 q = lt3.q(a5aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(db7Var3);
                    int indexOf2 = arrayList6.indexOf(db7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, db7Var4);
                        arrayList6.set(indexOf2, db7Var3);
                    }
                    q.y();
                    a5aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                esa esaVar = (esa) obj;
                ArrayList arrayList7 = esaVar.f;
                tsa tsaVar = esaVar.y;
                if (tsaVar.F1 && recyclerView.getAdapter() != tsaVar.V) {
                    m2a v = v(hh9Var);
                    m2a v2 = v(hh9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = hh9Var.b();
                        int b19 = hh9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        esaVar.j(b18, b19);
                        esaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                akc akcVar = (akc) obj;
                vjc vjcVar = akcVar.h3;
                if (vjcVar.H(hh9Var.b()) < 0 || vjcVar.H(hh9Var.b()) != vjcVar.H(hh9Var2.b())) {
                    return false;
                }
                int b20 = hh9Var.b();
                int b21 = hh9Var2.b();
                ArrayList arrayList8 = vjcVar.E;
                if (vjcVar.N != null) {
                    int H = vjcVar.H(b20);
                    int H2 = vjcVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = vjcVar.J(b20);
                        boolean J2 = vjcVar.J(b21);
                        arrayList8.add(b21, (kic) arrayList8.remove(b20));
                        vjcVar.j(b20, b21);
                        if (vjcVar.J(b21) != J) {
                            vjcVar.h(b21, 3);
                        }
                        if (vjcVar.J(b20) != J2) {
                            vjcVar.h(b20, 3);
                        }
                        if (vjcVar.M && (i3 = vjcVar.L) != H) {
                            vjcVar.F(i3);
                        }
                        vjcVar.M = true;
                        vjcVar.L = H;
                    }
                }
                akcVar.R1();
                return true;
            default:
                int b22 = hh9Var.b();
                int b23 = hh9Var2.b();
                gtc gtcVar = (gtc) obj;
                ArrayList arrayList9 = gtcVar.h;
                if (!gtcVar.E.s(b22) || !gtcVar.E.s(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                gtcVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((dtc) obj3).a));
                }
                gtcVar.E.z(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, hh9Var, hh9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(hh9 hh9Var, int i) {
        boolean z;
        wpa wpaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                x20 x20Var = ((p30) obj).n1;
                if (hh9Var != null) {
                    x20Var.i1(false);
                }
                if (i != 0) {
                    x20Var.O0(false);
                    if (hh9Var != null) {
                        hh9Var.a.setPressed(true);
                    }
                }
                if (hh9Var != null) {
                    View view = hh9Var.a;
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
                if (hh9Var != null) {
                    hs0Var.i1(false);
                }
                if (i == 0) {
                    ks0 ks0Var = ps0Var.w;
                    ArrayList arrayList = ks0Var.n;
                    if (ks0Var.e != null && ks0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < ks0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((db7) ks0Var.e.i.get(i2)).f1()));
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
                if (hh9Var != null) {
                    hh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                ig1 ig1Var = (ig1) obj;
                if (i == 0) {
                    ig1Var.m0();
                } else {
                    ig1Var.b.O0(false);
                    hh9Var.a.setPressed(true);
                }
                if (hh9Var != null) {
                    View view2 = hh9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                v82 v82Var = (v82) obj;
                wyb wybVar = v82Var.L;
                if (i != 0) {
                    wybVar.setItemAnimator(v82Var.M);
                    wybVar.O0(false);
                    hh9Var.a.setPressed(true);
                    izb.h(gyb.b5, v82Var.c, hh9Var.a);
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
                hh9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((tq8) obj).c.O0(false);
                    hh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((a5a) obj).b.O0(false);
                    hh9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                esa esaVar = (esa) obj;
                bfa bfaVar = esaVar.n;
                if (hh9Var != null && (wpaVar = esaVar.s) != null) {
                    wpaVar.i1(false);
                }
                if (i == 0) {
                    bm.r(bfaVar);
                    bm.g3(bfaVar, 300L);
                    return;
                }
                return;
            case 8:
                akc akcVar = (akc) obj;
                if (hh9Var != null) {
                    akcVar.i1(false);
                }
                if (i == 0) {
                    vjc vjcVar = akcVar.h3;
                    if (vjcVar.M) {
                        vjcVar.F(vjcVar.L);
                    }
                    if (akcVar.m3 != null) {
                        akcVar.N1();
                        akcVar.m3 = null;
                        return;
                    }
                    return;
                }
                akcVar.O0(false);
                if (hh9Var != null) {
                    View view3 = hh9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof tp9) {
                        tp9 tp9Var = (tp9) view3.getBackground();
                        if (!tp9Var.c) {
                            tp9Var.c = true;
                            tp9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        akcVar.m3 = hh9Var;
                        akcVar.Q1(hh9Var);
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
    public final void r(hh9 hh9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        tq8 tq8Var = (tq8) this.f;
        if (!tq8Var.J || i - tq8Var.o0 >= tq8Var.y) {
            return true;
        }
        return false;
    }

    public final m2a v(hh9 hh9Var) {
        int b;
        ArrayList arrayList = ((esa) this.f).f;
        if (hh9Var != null && (b = hh9Var.b()) >= 0 && b < arrayList.size()) {
            return (m2a) arrayList.get(b);
        }
        return null;
    }

    private final void A(hh9 hh9Var) {
    }

    private final void B(hh9 hh9Var) {
    }

    private final void C(hh9 hh9Var) {
    }

    private final void D(hh9 hh9Var) {
    }

    private final void E(hh9 hh9Var) {
    }

    private final void F(hh9 hh9Var) {
    }

    private final void G(hh9 hh9Var) {
    }

    private final void H(hh9 hh9Var) {
    }

    private final void y(hh9 hh9Var) {
    }

    private final void z(hh9 hh9Var) {
    }

    private final void w(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2, int i, int i2, int i3) {
    }
}
