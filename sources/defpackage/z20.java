package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_reorderUsernames;
public final class z20 extends j16 {
    public final byte e;
    public final Object f;

    public z20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, cj9Var);
                View view = cj9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, cj9Var);
                cj9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, cj9Var);
                View view2 = cj9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, cj9Var);
                View view3 = cj9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, cj9Var);
                cj9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, cj9Var);
                cj9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, cj9Var);
                cj9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, cj9Var);
                cj9Var.a.setPressed(false);
                return;
            case 8:
                pmc pmcVar = (pmc) this.f;
                super.a(recyclerView, cj9Var);
                View view4 = cj9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof pr9) {
                    pr9 pr9Var = (pr9) view4.getBackground();
                    if (pr9Var.c) {
                        pr9Var.c = false;
                        pr9Var.invalidateSelf();
                    }
                }
                if (pmcVar.L1()) {
                    pmcVar.Q1(cj9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(a73.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, cj9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        g4a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (cj9Var.f != 0) {
                    return 0;
                }
                return j16.m(3, 0);
            case 1:
                ls0 ls0Var = (ls0) obj;
                if (ls0Var.G.I.o1 && ls0Var.n.L(cj9Var.b())) {
                    ls0Var.c.setItemAnimator(ls0Var.e);
                    return j16.m(15, 0);
                }
                return j16.m(0, 0);
            case 2:
                if (cj9Var.f == 4 && ((bg1) cj9Var.a).I) {
                    return j16.m(3, 0);
                }
                return j16.m(0, 0);
            case 3:
                if (cj9Var.f != 5) {
                    return j16.m(0, 0);
                }
                return j16.m(3, 0);
            case 4:
                if (cj9Var.f == 1 && ((bg1) cj9Var.a).I) {
                    return j16.m(3, 0);
                }
                return j16.m(0, 0);
            case 5:
                if (cj9Var.f == 5 && u(cj9Var.b())) {
                    return j16.m(3, 0);
                }
                return j16.m(0, 0);
            case 6:
                w6a w6aVar = (w6a) obj;
                if (cj9Var.b() >= w6aVar.w && cj9Var.b() < w6aVar.x) {
                    return j16.m(3, 0);
                }
                return j16.m(0, 0);
            case 7:
                int m = j16.m(0, 0);
                kua kuaVar = ((vta) obj).y;
                if (kuaVar.o1 && recyclerView.getAdapter() != kuaVar.I && (v = v(cj9Var)) != null && v.b) {
                    return j16.m(3, 0);
                }
                return m;
            case 8:
                pmc pmcVar = (pmc) obj;
                if (pmcVar.k3 && pmcVar.g3.H(cj9Var.b()) >= 0) {
                    boolean z = pmcVar.f3.o;
                    boolean z2 = pmcVar.j3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return j16.m(i, 0);
                }
                return j16.m(0, 0);
            default:
                if (((nwc) obj).E.t(cj9Var.b())) {
                    return j16.m(12, 0);
                }
                return j16.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((ls0) obj).G.I.o1;
            case 2:
            case 3:
            case 7:
            default:
                return super.l();
            case 4:
                return !((sb2) obj).i3.r0;
            case 5:
                return true;
            case 6:
                return ((w6a) obj).J.m();
            case 8:
                pmc pmcVar = (pmc) obj;
                if (pmcVar.k3 && pmcVar.m3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, cj9 cj9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                pmc pmcVar = (pmc) obj;
                if (i != 2 || z || !pmcVar.L1()) {
                    super.n(canvas, recyclerView, cj9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        pmcVar.P1(cj9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, cj9Var, f, f2, i, z);
                ((nwc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, cj9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = cj9Var.b();
                int b3 = cj9Var2.b();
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
                gs0 gs0Var = ((ls0) obj).n;
                if (!gs0Var.L(cj9Var.b()) || !gs0Var.L(cj9Var2.b())) {
                    return false;
                }
                int b4 = cj9Var.b();
                int b5 = cj9Var2.b();
                ArrayList arrayList2 = gs0Var.h;
                lhb lhbVar = gs0Var.e;
                if (lhbVar == null || b4 < 0 || b4 >= lhbVar.i.size() || b5 < 0 || b5 >= gs0Var.e.i.size()) {
                    return true;
                }
                if (vu8.B(gs0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < gs0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((fc7) gs0Var.e.i.get(i5)).i1()));
                    }
                } else {
                    arrayList = new ArrayList(gs0Var.e.g);
                }
                if (!gs0Var.n) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    gs0Var.n = true;
                }
                fc7 fc7Var = (fc7) gs0Var.e.i.get(b4);
                fc7 fc7Var2 = (fc7) gs0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(fc7Var.i1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(fc7Var.i1()));
                gs0Var.e.C(arrayList, false);
                gs0Var.j(b4, b5);
                return true;
            case 2:
                if (cj9Var.f == cj9Var2.f) {
                    View view = cj9Var2.a;
                    if (!(view instanceof bg1) || ((bg1) view).I) {
                        yf1 yf1Var = ((fg1) obj).c;
                        int b6 = cj9Var.b();
                        int b7 = cj9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        fg1 fg1Var = yf1Var.c;
                        ArrayList arrayList3 = fg1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            fg1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        yf1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        yf1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        yf1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (cj9Var.f != cj9Var2.f) {
                    return false;
                }
                o82 o82Var = ((q82) obj).K;
                int b8 = cj9Var.b();
                int b9 = cj9Var2.b();
                q82 q82Var = (q82) o82Var.e;
                int i9 = q82Var.F0;
                vr8 vr8Var = q82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = q82Var.b0) || i11 >= i) {
                    return true;
                }
                mr8 b10 = vr8Var.b(i10);
                SparseArray sparseArray = vr8Var.a;
                sparseArray.put(i10, vr8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = q82Var.W;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = q82Var.a0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                o82Var.j(b8, b9);
                return true;
            case 4:
                if (cj9Var.f == cj9Var2.f) {
                    View view2 = cj9Var2.a;
                    if (!(view2 instanceof bg1) || ((bg1) view2).I) {
                        rb2 rb2Var = ((sb2) obj).f3;
                        int b11 = cj9Var.b();
                        int b12 = cj9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        sb2 sb2Var = rb2Var.c;
                        tb2 tb2Var = sb2Var.i3;
                        ArrayList arrayList4 = tb2Var.O;
                        if (i12 >= tb2Var.O.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            sb2Var.g3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        rb2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        rb2Var.h(b11, 3);
                        rb2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (cj9Var.f != cj9Var2.f || !u(cj9Var.b()) || !u(cj9Var2.b())) {
                    return false;
                }
                hs8 hs8Var = ((js8) obj).b;
                int b13 = cj9Var.b();
                int b14 = cj9Var2.b();
                js8 js8Var = hs8Var.d;
                int i14 = js8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = js8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = js8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = js8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = js8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                hs8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = cj9Var2.b();
                w6a w6aVar = (w6a) obj;
                ArrayList arrayList5 = w6aVar.e;
                if (b15 >= w6aVar.w && cj9Var2.b() < w6aVar.x) {
                    int b16 = cj9Var.b();
                    int b17 = cj9Var2.b();
                    int i18 = w6aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - w6aVar.w);
                    fc7 fc7Var3 = (fc7) arrayList5.get(i19);
                    fc7 fc7Var4 = (fc7) arrayList5.get(i20);
                    arrayList5.set(i19, fc7Var4);
                    arrayList5.set(i20, fc7Var3);
                    ot3 q = ot3.q(w6aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(fc7Var3);
                    int indexOf2 = arrayList6.indexOf(fc7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, fc7Var4);
                        arrayList6.set(indexOf2, fc7Var3);
                    }
                    q.y();
                    w6aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                vta vtaVar = (vta) obj;
                ArrayList arrayList7 = vtaVar.f;
                kua kuaVar = vtaVar.y;
                if (kuaVar.o1 && recyclerView.getAdapter() != kuaVar.I) {
                    g4a v = v(cj9Var);
                    g4a v2 = v(cj9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = cj9Var.b();
                        int b19 = cj9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        vtaVar.j(b18, b19);
                        vtaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                pmc pmcVar = (pmc) obj;
                jmc jmcVar = pmcVar.g3;
                if (jmcVar.H(cj9Var.b()) < 0 || jmcVar.H(cj9Var.b()) != jmcVar.H(cj9Var2.b())) {
                    return false;
                }
                int b20 = cj9Var.b();
                int b21 = cj9Var2.b();
                ArrayList arrayList8 = jmcVar.E;
                if (jmcVar.N != null) {
                    int H = jmcVar.H(b20);
                    int H2 = jmcVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = jmcVar.J(b20);
                        boolean J2 = jmcVar.J(b21);
                        arrayList8.add(b21, (ykc) arrayList8.remove(b20));
                        jmcVar.j(b20, b21);
                        if (jmcVar.J(b21) != J) {
                            jmcVar.h(b21, 3);
                        }
                        if (jmcVar.J(b20) != J2) {
                            jmcVar.h(b20, 3);
                        }
                        if (jmcVar.M && (i3 = jmcVar.L) != H) {
                            jmcVar.F(i3);
                        }
                        jmcVar.M = true;
                        jmcVar.L = H;
                    }
                }
                pmcVar.S1();
                return true;
            default:
                int b22 = cj9Var.b();
                int b23 = cj9Var2.b();
                nwc nwcVar = (nwc) obj;
                ArrayList arrayList9 = nwcVar.h;
                if (!nwcVar.E.t(b22) || !nwcVar.E.t(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                nwcVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((kwc) obj3).a));
                }
                nwcVar.E.F(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, cj9Var, cj9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(cj9 cj9Var, int i) {
        boolean z;
        tra traVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                x20 x20Var = ((p30) obj).n1;
                if (cj9Var != null) {
                    x20Var.j1(false);
                }
                if (i != 0) {
                    x20Var.P0(false);
                    if (cj9Var != null) {
                        cj9Var.a.setPressed(true);
                    }
                }
                if (cj9Var != null) {
                    View view = cj9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                ls0 ls0Var = (ls0) obj;
                fs0 fs0Var = ls0Var.c;
                if (cj9Var != null) {
                    fs0Var.j1(false);
                }
                if (i == 0) {
                    gs0 gs0Var = ls0Var.n;
                    ArrayList arrayList = gs0Var.h;
                    if (gs0Var.e != null && gs0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < gs0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((fc7) gs0Var.e.i.get(i2)).i1()));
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
                            gs0Var.e.C(arrayList2, true);
                        }
                        gs0Var.n = false;
                    }
                    fs0Var.setItemAnimator(null);
                    return;
                }
                fs0Var.P0(false);
                if (cj9Var != null) {
                    cj9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                fg1 fg1Var = (fg1) obj;
                if (i == 0) {
                    fg1Var.l0();
                } else {
                    fg1Var.b.P0(false);
                    cj9Var.a.setPressed(true);
                }
                if (cj9Var != null) {
                    View view2 = cj9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                q82 q82Var = (q82) obj;
                f1c f1cVar = q82Var.L;
                if (i != 0) {
                    f1cVar.setItemAnimator(q82Var.M);
                    f1cVar.P0(false);
                    cj9Var.a.setPressed(true);
                    r1c.h(p0c.b5, q82Var.c, cj9Var.a);
                    return;
                }
                return;
            case 4:
                sb2 sb2Var = (sb2) obj;
                tb2 tb2Var = sb2Var.i3;
                if (i == 0) {
                    tb2Var.M = false;
                    if (sb2Var.g3) {
                        TLRPC.Chat chat = tb2Var.Y;
                        ArrayList arrayList3 = tb2Var.O;
                        ArrayList arrayList4 = tb2Var.N;
                        if (chat != null) {
                            sb2Var.g3 = false;
                            TLMethod_channels_reorderUsernames tLMethod_channels_reorderUsernames = new TLMethod_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = tb2Var.Y;
                            tL_inputChannel.channel_id = chat2.id;
                            tL_inputChannel.access_hash = chat2.access_hash;
                            tLMethod_channels_reorderUsernames.channel = tL_inputChannel;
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
                            tLMethod_channels_reorderUsernames.order = arrayList5;
                            tb2Var.getConnectionsManager().sendRequest(tLMethod_channels_reorderUsernames, new eh2((byte) 0));
                            tb2Var.Y.usernames.clear();
                            tb2Var.Y.usernames.addAll(arrayList4);
                            tb2Var.Y.usernames.addAll(arrayList3);
                            tb2Var.getMessagesController().d4(tb2Var.Y, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                tb2Var.M = true;
                sb2Var.P0(false);
                cj9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((js8) obj).c.P0(false);
                    cj9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((w6a) obj).b.P0(false);
                    cj9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                vta vtaVar = (vta) obj;
                jha jhaVar = vtaVar.n;
                if (cj9Var != null && (traVar = vtaVar.s) != null) {
                    traVar.j1(false);
                }
                if (i == 0) {
                    bm.r(jhaVar);
                    bm.h3(jhaVar, 300L);
                    return;
                }
                return;
            case 8:
                pmc pmcVar = (pmc) obj;
                if (cj9Var != null) {
                    pmcVar.j1(false);
                }
                if (i == 0) {
                    jmc jmcVar = pmcVar.g3;
                    if (jmcVar.M) {
                        jmcVar.F(jmcVar.L);
                    }
                    if (pmcVar.l3 != null) {
                        pmcVar.O1();
                        pmcVar.l3 = null;
                        return;
                    }
                    return;
                }
                pmcVar.P0(false);
                if (cj9Var != null) {
                    View view3 = cj9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof pr9) {
                        pr9 pr9Var = (pr9) view3.getBackground();
                        if (!pr9Var.c) {
                            pr9Var.c = true;
                            pr9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        pmcVar.l3 = cj9Var;
                        pmcVar.R1(cj9Var);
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
    public final void r(cj9 cj9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        js8 js8Var = (js8) this.f;
        if (!js8Var.J || i - js8Var.o0 >= js8Var.y) {
            return true;
        }
        return false;
    }

    public final g4a v(cj9 cj9Var) {
        int b;
        ArrayList arrayList = ((vta) this.f).f;
        if (cj9Var != null && (b = cj9Var.b()) >= 0 && b < arrayList.size()) {
            return (g4a) arrayList.get(b);
        }
        return null;
    }

    private final void A(cj9 cj9Var) {
    }

    private final void B(cj9 cj9Var) {
    }

    private final void C(cj9 cj9Var) {
    }

    private final void D(cj9 cj9Var) {
    }

    private final void E(cj9 cj9Var) {
    }

    private final void F(cj9 cj9Var) {
    }

    private final void G(cj9 cj9Var) {
    }

    private final void H(cj9 cj9Var) {
    }

    private final void y(cj9 cj9Var) {
    }

    private final void z(cj9 cj9Var) {
    }

    private final void w(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2, int i, int i2, int i3) {
    }
}
