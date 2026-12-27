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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x85 extends e11 implements a38 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public na5 D2;
    public boolean E2;
    public final int R1;
    public wde S1;
    public List T1;
    public o2c U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final b6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final we4 b2;
    public final j85 c2;
    public final w41 d2;
    public final w41 e2;
    public final ArrayList f2;
    public final jgb g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public cib p2;
    public final pj6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final n4b u2;
    public final bp0 v2;
    public final View w2;
    public final View x2;
    public final pga y2;
    public final epe z2;

    public x85(final android.content.Context r32, final int r33, final long r34, java.util.List r36, final defpackage.qhe r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x85.<init>(android.content.Context, int, long, java.util.List, qhe):void");
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.R1, 0, true, new j35(this, (byte) 3), this.K0);
        this.S1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        if (this.W1) {
            return qo6.M0(2131749805, null);
        }
        return p24.m(qo6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    @Override
    public final void I0(android.graphics.Canvas r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x85.I0(android.graphics.Canvas, int):void");
    }

    @Override
    public final void S0() {
        super.S0();
        n4b n4bVar = this.u2;
        if (n4bVar != null) {
            n4bVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        jgb jgbVar;
        TL_stars.StarGift starGift;
        boolean z4;
        boolean z5;
        o2c o2cVar;
        boolean z6;
        boolean z7;
        o2c o2cVar2;
        epe epeVar;
        o2c o2cVar3;
        jgb jgbVar2;
        jgb jgbVar3;
        o2c o2cVar4;
        this.B2 = false;
        this.t2 = false;
        if (!this.W1 && this.V1 >= 0 && ((o2cVar4 = this.U1) == null || !o2cVar4.disallow_premium_gifts)) {
            arrayList.add(lce.k(this.Y1));
            this.t2 = true;
            arrayList.add(lce.k(this.Z1));
            ArrayList arrayList3 = this.f2;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList4 = this.f2;
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    int i2 = q85.b;
                    lce M = lce.M(q85.class);
                    M.v = 1;
                    M.H = (p75) obj;
                    arrayList.add(M);
                }
            } else {
                lce q = lce.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                lce q2 = lce.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                lce q3 = lce.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            }
            z = true;
        } else {
            z = false;
        }
        sgb v = sgb.v(this.R1, false);
        if (this.l2) {
            arrayList2 = v.J;
        } else {
            arrayList2 = v.I;
        }
        if (this.U1 != null) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new uo1(this, (byte) 3)).collect(Collectors.toCollection(new vo1((byte) 0)));
        }
        if (this.V1 < 0) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new yi((byte) 5)).collect(Collectors.toCollection(new vo1((byte) 0)));
        }
        if (this.V1 != mfe.h(this.R1).e() && (jgbVar3 = this.g2) != null) {
            ArrayList arrayList5 = jgbVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !u98.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        float f5 = 300.0f;
        if (!kq7.w1(this.R1).r4.O2.f && (!arrayList2.isEmpty() || ((o2cVar3 = this.U1) != null && !o2cVar3.disallow_unique_stargifts && (jgbVar2 = this.g2) != null && !jgbVar2.l.isEmpty()))) {
            if (!z) {
                arrayList.add(lce.k(this.Y1));
            } else {
                arrayList.add(lce.F(an.M(16.0f)));
            }
            arrayList.add(lce.k(this.a2));
            TreeSet treeSet = new TreeSet();
            o2c o2cVar5 = this.U1;
            if (o2cVar5 == null || !o2cVar5.disallow_unique_stargifts) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList2.get(i4)).stars));
                }
            }
            ArrayList arrayList6 = new ArrayList();
            this.i2 = -1;
            this.h2 = -1;
            if (!arrayList2.isEmpty()) {
                this.h2 = arrayList6.size();
                arrayList6.add(qo6.M0(2131749816, null));
            }
            o2c o2cVar6 = this.U1;
            if ((o2cVar6 == null || !o2cVar6.disallow_unique_stargifts) && z2) {
                this.i2 = arrayList6.size();
                arrayList6.add(qo6.M0(2131749812, null));
            }
            this.j2 = arrayList6.size();
            arrayList6.add(qo6.M0(2131749815, null));
            if ((this.m2 || this.o2) && !this.n2) {
                this.k2 = this.j2;
            }
            arrayList.add(lce.n(this.x2, 52));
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
                        epeVar = this.z2;
                        if (i5 >= size3) {
                            break;
                        }
                        epeVar.a(i5, (CharSequence) arrayList6.get(i5));
                        i5++;
                    }
                    epeVar.b();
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
                d93 d93Var = d93.h;
                duration.setInterpolator(d93Var).start();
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
                scaleX2.scaleY(f6).setDuration(380L).setInterpolator(d93Var).start();
            }
            if (this.g2 != null && this.k2 == this.i2) {
                arrayList2 = new ArrayList();
                ArrayList arrayList8 = this.g2.l;
                int size4 = arrayList8.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj3 = arrayList8.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                    TL_stars.StarGift starGift3 = savedStarGift.gift;
                    if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !u98.p(starGift3)) {
                        arrayList2.add(savedStarGift.gift);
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
                        if (starGift4.limited && (o2cVar2 = this.U1) != null && o2cVar2.disallow_limited_stargifts) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        lce i11 = q85.i(i10, starGift4, z6, z7, false, false, false);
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
                    if (starGift.limited && (o2cVar = this.U1) != null && o2cVar.disallow_limited_stargifts) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    arrayList.add(q85.i(i12, starGift, z4, z5, true, false, false));
                    i8++;
                }
            }
            int i13 = this.k2;
            int i14 = this.i2;
            if (i13 == i14 && (jgbVar = this.g2) != null && !jgbVar.j) {
                jgbVar.a();
                lce q4 = lce.q(4, 34);
                q4.v = 1;
                arrayList.add(q4);
                lce q5 = lce.q(5, 34);
                q5.v = 1;
                arrayList.add(q5);
                lce q6 = lce.q(6, 34);
                q6.v = 1;
                arrayList.add(q6);
            } else if (i13 != i14 && v.C) {
                lce q7 = lce.q(4, 34);
                q7.v = 1;
                arrayList.add(q7);
                lce q8 = lce.q(5, 34);
                q8.v = 1;
                arrayList.add(q8);
                lce q9 = lce.q(6, 34);
                q9.v = 1;
                arrayList.add(q9);
            }
            if (i8 >= 9) {
                f5 = 40.0f;
            }
            arrayList.add(lce.F(an.M(f5)));
            return;
        }
        o2c o2cVar7 = this.U1;
        if (o2cVar7 != null && !o2cVar7.disallow_unique_stargifts && arrayList2.isEmpty()) {
            arrayList.add(lce.F(an.M(300.0f)));
        }
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i < oo9Var.getChildCount()) {
                View childAt = oo9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return oo9Var.getY() + childAt.getY();
                }
                if (U > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else if (f == Float.MAX_VALUE) {
                return oo9Var.getHeight();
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
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.T1.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) it.next();
                            if (tL_premiumGiftCodeOption != tL_premiumGiftCodeOption2 && "XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency) && tL_premiumGiftCodeOption.months == tL_premiumGiftCodeOption2.months) {
                                break;
                            }
                        } else {
                            tL_premiumGiftCodeOption = null;
                            break;
                        }
                    }
                    p75 p75Var = new p75(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(p75Var);
                    if (a41.b()) {
                        if (p75Var.f() > j) {
                            j = p75Var.f();
                        }
                    } else if (p75Var.h() != null && vk0.h().j()) {
                        r53 r53Var = new r53();
                        r53Var.c = "inapp";
                        r53Var.b = p75Var.h();
                        arrayList2.add(r53Var.a());
                    }
                }
            }
            if (a41.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((p75) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                vk0.h().o(arrayList2, new c85(this));
            }
        }
        if (arrayList.isEmpty()) {
            jq0.l(this.R1, null, new eq3(this, (byte) 12));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        o2c o2cVar;
        if (i == e38.s5) {
            X0();
        } else if (i == e38.L3) {
            wde wdeVar2 = this.S1;
            if (wdeVar2 != null) {
                wdeVar2.O(true);
            }
        } else if (i == e38.G0) {
            if (!this.L) {
                long longValue = ((Long) objArr[0]).longValue();
                long j = this.V1;
                if (longValue == j && j > 0) {
                    int i3 = this.R1;
                    TLRPC.UserFull c2 = kq7.w1(i3).c2(j);
                    if (j != mfe.h(i3).e() && c2 != null) {
                        o2cVar = c2.disallowed_stargifts;
                    } else {
                        o2cVar = null;
                    }
                    this.U1 = o2cVar;
                    if (o2cVar != null && o2cVar.disallow_premium_gifts && o2cVar.disallow_unique_stargifts && o2cVar.disallow_limited_stargifts && o2cVar.disallow_unlimited_stargifts) {
                        dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            w50.w(qo6.a0(null, null, 2131743191, dm3.s(j)), x51.b0(T), 2131624012, 36);
                            return;
                        }
                        return;
                    }
                    wde wdeVar3 = this.S1;
                    if (wdeVar3 != null) {
                        wdeVar3.O(true);
                    }
                }
                ArrayList arrayList = this.f2;
                if (arrayList == null || arrayList.isEmpty()) {
                    X0();
                    wde wdeVar4 = this.S1;
                    if (wdeVar4 != null) {
                        wdeVar4.O(true);
                    }
                }
            }
        } else if (i == e38.O3) {
            if (!this.L) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
                new x51(this.c, this.K0).s(starGift.sticker, qo6.M0(2131749833, null), an.X2(qo6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
                wde wdeVar5 = this.S1;
                if (wdeVar5 != null) {
                    wdeVar5.O(true);
                }
            }
        } else if (i == e38.M3 && objArr[1] == this.g2 && (wdeVar = this.S1) != null) {
            wdeVar.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        e38.f(i).n(this, e38.s5);
        e38.f(i).n(this, e38.L3);
        e38.f(i).n(this, e38.G0);
        e38.f(i).n(this, e38.O3);
        e38.f(i).n(this, e38.M3);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int i = this.R1;
        if (kq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        o2c o2cVar = this.U1;
        if (o2cVar != null && o2cVar.disallow_premium_gifts && o2cVar.disallow_unique_stargifts && o2cVar.disallow_limited_stargifts && o2cVar.disallow_unlimited_stargifts) {
            e T = LaunchActivity.T();
            if (T != null) {
                w50.w(qo6.a0(null, null, 2131743191, dm3.s(this.V1)), x51.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        super.show();
    }

    public x85(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
