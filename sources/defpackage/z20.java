package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class z20 extends xz5 {
    public final byte e;
    public final Object f;

    public z20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, zf9 zf9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, zf9Var);
                View view = zf9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, zf9Var);
                zf9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, zf9Var);
                View view2 = zf9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, zf9Var);
                View view3 = zf9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, zf9Var);
                zf9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, zf9Var);
                zf9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, zf9Var);
                zf9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, zf9Var);
                zf9Var.a.setPressed(false);
                return;
            case 8:
                whc whcVar = (whc) this.f;
                super.a(recyclerView, zf9Var);
                View view4 = zf9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof ho9) {
                    ho9 ho9Var = (ho9) view4.getBackground();
                    if (ho9Var.c) {
                        ho9Var.c = false;
                        ho9Var.invalidateSelf();
                    }
                }
                if (whcVar.K1()) {
                    whcVar.P1(zf9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(r63.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, zf9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, zf9 zf9Var) {
        a1a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (zf9Var.f != 0) {
                    return 0;
                }
                return xz5.m(3, 0);
            case 1:
                ps0 ps0Var = (ps0) obj;
                if (ps0Var.a0.H.F1 && ps0Var.w.L(zf9Var.b())) {
                    ps0Var.f.setItemAnimator(ps0Var.n);
                    return xz5.m(15, 0);
                }
                return xz5.m(0, 0);
            case 2:
                if (zf9Var.f == 4 && ((ag1) zf9Var.a).H) {
                    return xz5.m(3, 0);
                }
                return xz5.m(0, 0);
            case 3:
                if (zf9Var.f != 5) {
                    return xz5.m(0, 0);
                }
                return xz5.m(3, 0);
            case 4:
                if (zf9Var.f == 1 && ((ag1) zf9Var.a).H) {
                    return xz5.m(3, 0);
                }
                return xz5.m(0, 0);
            case 5:
                if (zf9Var.f == 5 && u(zf9Var.b())) {
                    return xz5.m(3, 0);
                }
                return xz5.m(0, 0);
            case 6:
                p3a p3aVar = (p3a) obj;
                if (zf9Var.b() >= p3aVar.w && zf9Var.b() < p3aVar.x) {
                    return xz5.m(3, 0);
                }
                return xz5.m(0, 0);
            case 7:
                int m = xz5.m(0, 0);
                era eraVar = ((pqa) obj).y;
                if (eraVar.F1 && recyclerView.getAdapter() != eraVar.V && (v = v(zf9Var)) != null && v.b) {
                    return xz5.m(3, 0);
                }
                return m;
            case 8:
                whc whcVar = (whc) obj;
                if (whcVar.l3 && whcVar.h3.H(zf9Var.b()) >= 0) {
                    boolean z = whcVar.g3.o;
                    boolean z2 = whcVar.k3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return xz5.m(i, 0);
                }
                return xz5.m(0, 0);
            default:
                if (((brc) obj).E.t(zf9Var.b())) {
                    return xz5.m(12, 0);
                }
                return xz5.m(0, 0);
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
                return ((p3a) obj).J.U();
            case 8:
                whc whcVar = (whc) obj;
                if (whcVar.l3 && whcVar.n3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, zf9 zf9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                whc whcVar = (whc) obj;
                if (i != 2 || z || !whcVar.K1()) {
                    super.n(canvas, recyclerView, zf9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        whcVar.O1(zf9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, zf9Var, f, f2, i, z);
                ((brc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, zf9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = zf9Var.b();
                int b3 = zf9Var2.b();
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
                if (!ks0Var.L(zf9Var.b()) || !ks0Var.L(zf9Var2.b())) {
                    return false;
                }
                int b4 = zf9Var.b();
                int b5 = zf9Var2.b();
                ArrayList arrayList2 = ks0Var.n;
                zdb zdbVar = ks0Var.e;
                if (zdbVar == null || b4 < 0 || b4 >= zdbVar.i.size() || b5 < 0 || b5 >= ks0Var.e.i.size()) {
                    return true;
                }
                if (zr8.A(ks0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < ks0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((ca7) ks0Var.e.i.get(i5)).f1()));
                    }
                } else {
                    arrayList = new ArrayList(ks0Var.e.g);
                }
                if (!ks0Var.r) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    ks0Var.r = true;
                }
                ca7 ca7Var = (ca7) ks0Var.e.i.get(b4);
                ca7 ca7Var2 = (ca7) ks0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(ca7Var.f1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(ca7Var.f1()));
                ks0Var.e.C(arrayList, false);
                ks0Var.j(b4, b5);
                return true;
            case 2:
                if (zf9Var.f == zf9Var2.f) {
                    View view = zf9Var2.a;
                    if (!(view instanceof ag1) || ((ag1) view).H) {
                        xf1 xf1Var = ((eg1) obj).c;
                        int b6 = zf9Var.b();
                        int b7 = zf9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        eg1 eg1Var = xf1Var.c;
                        ArrayList arrayList3 = eg1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            eg1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        xf1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        xf1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        xf1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (zf9Var.f != zf9Var2.f) {
                    return false;
                }
                t82 t82Var = ((v82) obj).K;
                int b8 = zf9Var.b();
                int b9 = zf9Var2.b();
                v82 v82Var = (v82) t82Var.e;
                int i9 = v82Var.F0;
                zo8 zo8Var = v82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = v82Var.b0) || i11 >= i) {
                    return true;
                }
                qo8 b10 = zo8Var.b(i10);
                SparseArray sparseArray = zo8Var.a;
                sparseArray.put(i10, zo8Var.b(i11));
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
                if (zf9Var.f == zf9Var2.f) {
                    View view2 = zf9Var2.a;
                    if (!(view2 instanceof ag1) || ((ag1) view2).H) {
                        pb2 pb2Var = ((qb2) obj).g3;
                        int b11 = zf9Var.b();
                        int b12 = zf9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        qb2 qb2Var = pb2Var.c;
                        rb2 rb2Var = qb2Var.j3;
                        ArrayList arrayList4 = rb2Var.O;
                        if (i12 >= rb2Var.O.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            qb2Var.h3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        pb2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        pb2Var.h(b11, 3);
                        pb2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (zf9Var.f != zf9Var2.f || !u(zf9Var.b()) || !u(zf9Var2.b())) {
                    return false;
                }
                lp8 lp8Var = ((np8) obj).b;
                int b13 = zf9Var.b();
                int b14 = zf9Var2.b();
                np8 np8Var = lp8Var.d;
                int i14 = np8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = np8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = np8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = np8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = np8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                lp8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = zf9Var2.b();
                p3a p3aVar = (p3a) obj;
                ArrayList arrayList5 = p3aVar.e;
                if (b15 >= p3aVar.w && zf9Var2.b() < p3aVar.x) {
                    int b16 = zf9Var.b();
                    int b17 = zf9Var2.b();
                    int i18 = p3aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - p3aVar.w);
                    ca7 ca7Var3 = (ca7) arrayList5.get(i19);
                    ca7 ca7Var4 = (ca7) arrayList5.get(i20);
                    arrayList5.set(i19, ca7Var4);
                    arrayList5.set(i20, ca7Var3);
                    us3 q = us3.q(p3aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(ca7Var3);
                    int indexOf2 = arrayList6.indexOf(ca7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, ca7Var4);
                        arrayList6.set(indexOf2, ca7Var3);
                    }
                    q.y();
                    p3aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                pqa pqaVar = (pqa) obj;
                ArrayList arrayList7 = pqaVar.f;
                era eraVar = pqaVar.y;
                if (eraVar.F1 && recyclerView.getAdapter() != eraVar.V) {
                    a1a v = v(zf9Var);
                    a1a v2 = v(zf9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = zf9Var.b();
                        int b19 = zf9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        pqaVar.j(b18, b19);
                        pqaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                whc whcVar = (whc) obj;
                rhc rhcVar = whcVar.h3;
                if (rhcVar.H(zf9Var.b()) < 0 || rhcVar.H(zf9Var.b()) != rhcVar.H(zf9Var2.b())) {
                    return false;
                }
                int b20 = zf9Var.b();
                int b21 = zf9Var2.b();
                ArrayList arrayList8 = rhcVar.E;
                if (rhcVar.N != null) {
                    int H = rhcVar.H(b20);
                    int H2 = rhcVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = rhcVar.J(b20);
                        boolean J2 = rhcVar.J(b21);
                        arrayList8.add(b21, (ggc) arrayList8.remove(b20));
                        rhcVar.j(b20, b21);
                        if (rhcVar.J(b21) != J) {
                            rhcVar.h(b21, 3);
                        }
                        if (rhcVar.J(b20) != J2) {
                            rhcVar.h(b20, 3);
                        }
                        if (rhcVar.M && (i3 = rhcVar.L) != H) {
                            rhcVar.F(i3);
                        }
                        rhcVar.M = true;
                        rhcVar.L = H;
                    }
                }
                whcVar.R1();
                return true;
            default:
                int b22 = zf9Var.b();
                int b23 = zf9Var2.b();
                brc brcVar = (brc) obj;
                ArrayList arrayList9 = brcVar.h;
                if (!brcVar.E.t(b22) || !brcVar.E.t(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                brcVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((yqc) obj3).a));
                }
                brcVar.E.L(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, zf9Var, zf9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(zf9 zf9Var, int i) {
        boolean z;
        hoa hoaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                x20 x20Var = ((p30) obj).n1;
                if (zf9Var != null) {
                    x20Var.i1(false);
                }
                if (i != 0) {
                    x20Var.N0(false);
                    if (zf9Var != null) {
                        zf9Var.a.setPressed(true);
                    }
                }
                if (zf9Var != null) {
                    View view = zf9Var.a;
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
                if (zf9Var != null) {
                    hs0Var.i1(false);
                }
                if (i == 0) {
                    ks0 ks0Var = ps0Var.w;
                    ArrayList arrayList = ks0Var.n;
                    if (ks0Var.e != null && ks0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < ks0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((ca7) ks0Var.e.i.get(i2)).f1()));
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
                hs0Var.N0(false);
                if (zf9Var != null) {
                    zf9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                eg1 eg1Var = (eg1) obj;
                if (i == 0) {
                    eg1Var.m0();
                } else {
                    eg1Var.b.N0(false);
                    zf9Var.a.setPressed(true);
                }
                if (zf9Var != null) {
                    View view2 = zf9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                v82 v82Var = (v82) obj;
                zwb zwbVar = v82Var.L;
                if (i != 0) {
                    zwbVar.setItemAnimator(v82Var.M);
                    zwbVar.N0(false);
                    zf9Var.a.setPressed(true);
                    hxb.h(jwb.h5, v82Var.c, zf9Var.a);
                    return;
                }
                return;
            case 4:
                qb2 qb2Var = (qb2) obj;
                rb2 rb2Var = qb2Var.j3;
                if (i == 0) {
                    rb2Var.M = false;
                    if (qb2Var.h3) {
                        TLRPC.Chat chat = rb2Var.Y;
                        ArrayList arrayList3 = rb2Var.O;
                        ArrayList arrayList4 = rb2Var.N;
                        if (chat != null) {
                            qb2Var.h3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = rb2Var.Y;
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
                            rb2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new vg2((byte) 0));
                            rb2Var.Y.usernames.clear();
                            rb2Var.Y.usernames.addAll(arrayList4);
                            rb2Var.Y.usernames.addAll(arrayList3);
                            rb2Var.getMessagesController().b4(rb2Var.Y, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                rb2Var.M = true;
                qb2Var.N0(false);
                zf9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((np8) obj).c.N0(false);
                    zf9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((p3a) obj).b.N0(false);
                    zf9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                pqa pqaVar = (pqa) obj;
                jia jiaVar = pqaVar.n;
                if (zf9Var != null && (hoaVar = pqaVar.s) != null) {
                    hoaVar.i1(false);
                }
                if (i == 0) {
                    am.r(jiaVar);
                    am.g3(jiaVar, 300L);
                    return;
                }
                return;
            case 8:
                whc whcVar = (whc) obj;
                if (zf9Var != null) {
                    whcVar.i1(false);
                }
                if (i == 0) {
                    rhc rhcVar = whcVar.h3;
                    if (rhcVar.M) {
                        rhcVar.F(rhcVar.L);
                    }
                    if (whcVar.m3 != null) {
                        whcVar.N1();
                        whcVar.m3 = null;
                        return;
                    }
                    return;
                }
                whcVar.N0(false);
                if (zf9Var != null) {
                    View view3 = zf9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof ho9) {
                        ho9 ho9Var = (ho9) view3.getBackground();
                        if (!ho9Var.c) {
                            ho9Var.c = true;
                            ho9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        whcVar.m3 = zf9Var;
                        whcVar.Q1(zf9Var);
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
    public final void r(zf9 zf9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        np8 np8Var = (np8) this.f;
        if (!np8Var.J || i - np8Var.o0 >= np8Var.y) {
            return true;
        }
        return false;
    }

    public final a1a v(zf9 zf9Var) {
        int b;
        ArrayList arrayList = ((pqa) this.f).f;
        if (zf9Var != null && (b = zf9Var.b()) >= 0 && b < arrayList.size()) {
            return (a1a) arrayList.get(b);
        }
        return null;
    }

    private final void A(zf9 zf9Var) {
    }

    private final void B(zf9 zf9Var) {
    }

    private final void C(zf9 zf9Var) {
    }

    private final void D(zf9 zf9Var) {
    }

    private final void E(zf9 zf9Var) {
    }

    private final void F(zf9 zf9Var) {
    }

    private final void G(zf9 zf9Var) {
    }

    private final void H(zf9 zf9Var) {
    }

    private final void y(zf9 zf9Var) {
    }

    private final void z(zf9 zf9Var) {
    }

    private final void w(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2, int i, int i2, int i3) {
    }
}
