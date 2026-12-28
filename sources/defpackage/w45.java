package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w45 extends d01 implements uv7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public l65 D2;
    public boolean E2;
    public final int R1;
    public o4f S1;
    public List T1;
    public lyb U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final a6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final hb4 b2;
    public final h45 c2;
    public final ik d2;
    public final ik e2;
    public final ArrayList f2;
    public final f5b g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public y6b p2;
    public final kd6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final mta u2;
    public final fo0 v2;
    public final View w2;
    public final View x2;
    public final u6a y2;
    public final sff z2;

    public w45(final android.content.Context r34, final int r35, final long r36, java.util.List r38, final defpackage.d8f r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w45.<init>(android.content.Context, int, long, java.util.List, d8f):void");
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.R1, 0, true, new iz4(this, (byte) 3), this.K0);
        this.S1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        if (this.W1) {
            return ki6.M0(2131749805, null);
        }
        return nz3.m(ki6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    @Override
    public final void I0(android.graphics.Canvas r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w45.I0(android.graphics.Canvas, int):void");
    }

    @Override
    public final void S0() {
        super.S0();
        mta mtaVar = this.u2;
        if (mtaVar != null) {
            mtaVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, o4f o4fVar) {
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        f5b f5bVar;
        TL_stars.StarGift starGift;
        boolean z4;
        boolean z5;
        lyb lybVar;
        boolean z6;
        boolean z7;
        lyb lybVar2;
        sff sffVar;
        lyb lybVar3;
        f5b f5bVar2;
        f5b f5bVar3;
        lyb lybVar4;
        this.B2 = false;
        this.t2 = false;
        if (!this.W1 && this.V1 >= 0 && ((lybVar4 = this.U1) == null || !lybVar4.disallow_premium_gifts)) {
            arrayList.add(d3f.k(this.Y1));
            this.t2 = true;
            arrayList.add(d3f.k(this.Z1));
            ArrayList arrayList3 = this.f2;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList4 = this.f2;
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    int i2 = o45.b;
                    d3f M = d3f.M(o45.class);
                    M.v = 1;
                    M.H = (o35) obj;
                    arrayList.add(M);
                }
            } else {
                d3f q = d3f.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                d3f q2 = d3f.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                d3f q3 = d3f.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            }
            z = true;
        } else {
            z = false;
        }
        o5b v = o5b.v(this.R1, false);
        if (this.l2) {
            arrayList2 = v.J;
        } else {
            arrayList2 = v.I;
        }
        if (this.U1 != null) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new jn1(this, (byte) 3)).collect(Collectors.toCollection(new kn1((byte) 0)));
        }
        if (this.V1 < 0) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new nf((byte) 5)).collect(Collectors.toCollection(new kn1((byte) 0)));
        }
        if (this.V1 != b6f.h(this.R1).e() && (f5bVar3 = this.g2) != null) {
            ArrayList arrayList5 = f5bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((dmc) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !d28.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        float f5 = 300.0f;
        if (!gj7.w1(this.R1).r4.N2.f && (!arrayList2.isEmpty() || ((lybVar3 = this.U1) != null && !lybVar3.disallow_unique_stargifts && (f5bVar2 = this.g2) != null && !f5bVar2.l.isEmpty()))) {
            if (!z) {
                arrayList.add(d3f.k(this.Y1));
            } else {
                arrayList.add(d3f.F(nm.M(16.0f)));
            }
            arrayList.add(d3f.k(this.a2));
            TreeSet treeSet = new TreeSet();
            lyb lybVar5 = this.U1;
            if (lybVar5 == null || !lybVar5.disallow_unique_stargifts) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList2.get(i4)).stars));
                }
            }
            ArrayList arrayList6 = new ArrayList();
            this.i2 = -1;
            this.h2 = -1;
            if (!arrayList2.isEmpty()) {
                this.h2 = arrayList6.size();
                arrayList6.add(ki6.M0(2131749816, null));
            }
            lyb lybVar6 = this.U1;
            if ((lybVar6 == null || !lybVar6.disallow_unique_stargifts) && z2) {
                this.i2 = arrayList6.size();
                arrayList6.add(ki6.M0(2131749812, null));
            }
            this.j2 = arrayList6.size();
            arrayList6.add(ki6.M0(2131749815, null));
            if ((this.m2 || this.o2) && !this.n2) {
                this.k2 = this.j2;
            }
            arrayList.add(d3f.n(this.x2, 52));
            this.B2 = true;
            ArrayList arrayList7 = this.A2;
            float f6 = 1.0f;
            if (this.z2 != null) {
                if (!arrayList7.equals(arrayList6)) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    this.z2.d();
                    int i5 = 0;
                    while (true) {
                        int size3 = arrayList6.size();
                        sffVar = this.z2;
                        if (i5 >= size3) {
                            break;
                        }
                        sffVar.a(i5, (CharSequence) arrayList6.get(i5));
                        i5++;
                    }
                    sffVar.b();
                    this.y2.requestLayout();
                }
                int currentTabId = this.z2.getCurrentTabId();
                int i6 = this.k2;
                if (currentTabId != i6) {
                    this.z2.h(1.0f, i6);
                }
            }
            if (this.k2 == this.j2 && !this.W1 && this.V1 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 == this.E2) {
                j = 0;
            } else {
                this.E2 = z3;
                ViewPropertyAnimator animate = this.d2.animate();
                float f7 = 0.0f;
                if (!z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f);
                if (!z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.85f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (!z3) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.85f;
                }
                j = 0;
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(380L);
                h63 h63Var = h63.h;
                duration.setInterpolator(h63Var).start();
                ViewPropertyAnimator animate2 = this.e2.animate();
                if (z3) {
                    f7 = 1.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f7);
                if (z3) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.85f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
                if (!z3) {
                    f6 = 0.85f;
                }
                scaleX2.scaleY(f6).setDuration(380L).setInterpolator(h63Var).start();
            }
            if (this.g2 != null && this.k2 == this.i2) {
                arrayList2 = new ArrayList();
                ArrayList arrayList8 = this.g2.l;
                int size4 = arrayList8.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj3 = arrayList8.get(i7);
                    i7++;
                    dmc dmcVar = (dmc) obj3;
                    TL_stars.StarGift starGift3 = dmcVar.gift;
                    if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !d28.p(starGift3)) {
                        arrayList2.add(dmcVar.gift);
                    }
                }
            }
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList2.get(i9);
                int i10 = this.k2;
                if (i10 == this.h2 || i10 == this.i2 || (i10 == this.j2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                    if (!starGift4.sold_out && starGift4.availability_resale > j && i10 != this.j2) {
                        if (i10 == this.i2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (starGift4.limited && (lybVar2 = this.U1) != null && lybVar2.disallow_limited_stargifts) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        d3f i11 = o45.i(i10, starGift4, z6, z7, false, false, false);
                        starGift = starGift4;
                        arrayList.add(i11);
                        i8++;
                    } else {
                        starGift = starGift4;
                    }
                    int i12 = this.k2;
                    if (i12 == this.i2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (starGift.limited && (lybVar = this.U1) != null && lybVar.disallow_limited_stargifts) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    arrayList.add(o45.i(i12, starGift, z4, z5, true, false, false));
                    i8++;
                }
            }
            int i13 = this.k2;
            int i14 = this.i2;
            if (i13 == i14 && (f5bVar = this.g2) != null && !f5bVar.j) {
                f5bVar.a();
                d3f q4 = d3f.q(4, 34);
                q4.v = 1;
                arrayList.add(q4);
                d3f q5 = d3f.q(5, 34);
                q5.v = 1;
                arrayList.add(q5);
                d3f q6 = d3f.q(6, 34);
                q6.v = 1;
                arrayList.add(q6);
            } else if (i13 != i14 && v.C) {
                d3f q7 = d3f.q(4, 34);
                q7.v = 1;
                arrayList.add(q7);
                d3f q8 = d3f.q(5, 34);
                q8.v = 1;
                arrayList.add(q8);
                d3f q9 = d3f.q(6, 34);
                q9.v = 1;
                arrayList.add(q9);
            }
            if (i8 >= 9) {
                f5 = 40.0f;
            }
            arrayList.add(d3f.F(nm.M(f5)));
            return;
        }
        lyb lybVar7 = this.U1;
        if (lybVar7 != null && !lybVar7.disallow_unique_stargifts && arrayList2.isEmpty()) {
            arrayList.add(d3f.F(nm.M(300.0f)));
        }
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i < kf9Var.getChildCount()) {
                View childAt = kf9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return kf9Var.getY() + childAt.getY();
                }
                if (U > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else if (f == Float.MAX_VALUE) {
                return kf9Var.getHeight();
            } else {
                return f;
            }
        }
    }

    public final void W0(boolean z) {
        this.l2 = z;
        this.S1.O(false);
    }

    public final void X0() {
        List list;
        ckc ckcVar;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                ckc ckcVar2 = (ckc) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(ckcVar2.currency)) {
                    Iterator it = this.T1.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ckcVar = (ckc) it.next();
                            if (ckcVar != ckcVar2 && "XTR".equalsIgnoreCase(ckcVar.currency) && ckcVar.months == ckcVar2.months) {
                                break;
                            }
                        } else {
                            ckcVar = null;
                            break;
                        }
                    }
                    o35 o35Var = new o35(ckcVar2, ckcVar);
                    arrayList.add(o35Var);
                    if (y21.b()) {
                        if (o35Var.f() > j) {
                            j = o35Var.f();
                        }
                    } else if (o35Var.h() != null && ck0.h().j()) {
                        ?? obj = new Object();
                        obj.b = "inapp";
                        obj.a = o35Var.h();
                        arrayList2.add(obj.a());
                    }
                }
            }
            if (y21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((o35) obj2).f = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                ck0.h().o(arrayList2, new a45(this));
            }
        }
        if (arrayList.isEmpty()) {
            mp0.l(this.R1, null, new en3(this, (byte) 12));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        lyb lybVar;
        if (i == yv7.s5) {
            X0();
        } else if (i == yv7.L3) {
            o4f o4fVar2 = this.S1;
            if (o4fVar2 != null) {
                o4fVar2.O(true);
            }
        } else if (i == yv7.G0) {
            if (!this.L) {
                long longValue = ((Long) objArr[0]).longValue();
                long j = this.V1;
                if (longValue == j && j > 0) {
                    int i3 = this.R1;
                    rzc c2 = gj7.w1(i3).c2(j);
                    if (j != b6f.h(i3).e() && c2 != null) {
                        lybVar = c2.disallowed_stargifts;
                    } else {
                        lybVar = null;
                    }
                    this.U1 = lybVar;
                    if (lybVar != null && lybVar.disallow_premium_gifts && lybVar.disallow_unique_stargifts && lybVar.disallow_limited_stargifts && lybVar.disallow_unlimited_stargifts) {
                        dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            h50.w(ki6.a0(null, null, 2131743191, fj3.s(j)), u41.b0(T), 2131624012, 36);
                            return;
                        }
                        return;
                    }
                    o4f o4fVar3 = this.S1;
                    if (o4fVar3 != null) {
                        o4fVar3.O(true);
                    }
                }
                ArrayList arrayList = this.f2;
                if (arrayList == null || arrayList.isEmpty()) {
                    X0();
                    o4f o4fVar4 = this.S1;
                    if (o4fVar4 != null) {
                        o4fVar4.O(true);
                    }
                }
            }
        } else if (i == yv7.O3) {
            if (!this.L) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
                new u41(this.c, this.K0).s(starGift.sticker, ki6.M0(2131749833, null), nm.X2(ki6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
                o4f o4fVar5 = this.S1;
                if (o4fVar5 != null) {
                    o4fVar5.O(true);
                }
            }
        } else if (i == yv7.M3 && objArr[1] == this.g2 && (o4fVar = this.S1) != null) {
            o4fVar.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        yv7.f(i).n(this, yv7.s5);
        yv7.f(i).n(this, yv7.L3);
        yv7.f(i).n(this, yv7.G0);
        yv7.f(i).n(this, yv7.O3);
        yv7.f(i).n(this, yv7.M3);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int i = this.R1;
        if (gj7.w1(i).B2()) {
            jog.b(i);
            return;
        }
        lyb lybVar = this.U1;
        if (lybVar != null && lybVar.disallow_premium_gifts && lybVar.disallow_unique_stargifts && lybVar.disallow_limited_stargifts && lybVar.disallow_unlimited_stargifts) {
            e T = LaunchActivity.T();
            if (T != null) {
                h50.w(ki6.a0(null, null, 2131743191, fj3.s(this.V1)), u41.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        super.show();
    }

    public w45(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
