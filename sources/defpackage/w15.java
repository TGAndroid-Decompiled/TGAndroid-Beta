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
public final class w15 extends rz0 implements ut7 {
    public boolean A2;
    public final int O1;
    public hhc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final v94 Y1;
    public final i15 Z1;
    public final f31 a2;
    public final f31 b2;
    public final ArrayList c2;
    public final o4b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public h6b l2;
    public final db6 m2;
    public final TextView n2;
    public final TextView o2;
    public boolean p2;
    public final ata q2;
    public final in0 r2;
    public final View s2;
    public final View t2;
    public final ku u2;
    public final sqc v2;
    public final ArrayList w2;
    public boolean x2;
    public int y2;
    public c35 z2;

    public w15(final android.content.Context r34, final int r35, final long r36, java.util.List r38, final defpackage.mkc r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w15.<init>(android.content.Context, int, long, java.util.List, mkc):void");
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.O1, 0, true, new ox4(this, (byte) 3), this.H0);
        this.P1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        if (this.T1) {
            return fg6.M0(2131749878, null);
        }
        return yx3.m(fg6.a0(null, null, 2131749787, this.U1), null, false, null, 0);
    }

    @Override
    public final void H0(android.graphics.Canvas r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w15.H0(android.graphics.Canvas, int):void");
    }

    @Override
    public final void R0() {
        super.R0();
        ata ataVar = this.q2;
        if (ataVar != null) {
            ataVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, hhc hhcVar) {
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        o4b o4bVar;
        TL_stars.StarGift starGift;
        boolean z4;
        boolean z5;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        boolean z6;
        boolean z7;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        sqc sqcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        o4b o4bVar2;
        o4b o4bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.x2 = false;
        this.p2 = false;
        if (!this.T1 && this.S1 >= 0 && ((disallowedGiftsSettings4 = this.R1) == null || !disallowedGiftsSettings4.disallow_premium_gifts)) {
            arrayList.add(yfc.k(this.V1));
            this.p2 = true;
            arrayList.add(yfc.k(this.W1));
            ArrayList arrayList3 = this.c2;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList4 = this.c2;
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    int i2 = p15.b;
                    yfc L = yfc.L(p15.class);
                    L.v = 1;
                    L.H = (n05) obj;
                    arrayList.add(L);
                }
            } else {
                yfc q = yfc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                yfc q2 = yfc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                yfc q3 = yfc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            }
            z = true;
        } else {
            z = false;
        }
        x4b v = x4b.v(this.O1, false);
        if (this.i2) {
            arrayList2 = v.J;
        } else {
            arrayList2 = v.I;
        }
        if (this.R1 != null) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new fn1(this, (byte) 3)).collect(Collectors.toCollection(new gn1((byte) 0)));
        }
        if (this.S1 < 0) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new sh((byte) 5)).collect(Collectors.toCollection(new gn1((byte) 0)));
        }
        if (this.S1 != uic.h(this.O1).e() && (o4bVar3 = this.d2) != null) {
            ArrayList arrayList5 = o4bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !wz7.o(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        float f5 = 300.0f;
        if (!qh7.s1(this.O1).n4.I2.f && (!arrayList2.isEmpty() || ((disallowedGiftsSettings3 = this.R1) != null && !disallowedGiftsSettings3.disallow_unique_stargifts && (o4bVar2 = this.d2) != null && !o4bVar2.l.isEmpty()))) {
            if (!z) {
                arrayList.add(yfc.k(this.V1));
            } else {
                arrayList.add(yfc.E(ul.M(16.0f)));
            }
            arrayList.add(yfc.k(this.X1));
            TreeSet treeSet = new TreeSet();
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || !disallowedGiftsSettings5.disallow_unique_stargifts) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList2.get(i4)).stars));
                }
            }
            ArrayList arrayList6 = new ArrayList();
            this.f2 = -1;
            this.e2 = -1;
            if (!arrayList2.isEmpty()) {
                this.e2 = arrayList6.size();
                arrayList6.add(fg6.M0(2131749889, null));
            }
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.R1;
            if ((disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) && z2) {
                this.f2 = arrayList6.size();
                arrayList6.add(fg6.M0(2131749885, null));
            }
            this.g2 = arrayList6.size();
            arrayList6.add(fg6.M0(2131749888, null));
            if (this.j2 && !this.k2) {
                this.k2 = true;
                this.h2 = this.g2;
            }
            arrayList.add(yfc.n(this.t2, 52));
            this.x2 = true;
            ArrayList arrayList7 = this.w2;
            float f6 = 1.0f;
            if (this.v2 != null) {
                if (!arrayList7.equals(arrayList6)) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    this.v2.c();
                    int i5 = 0;
                    while (true) {
                        int size3 = arrayList6.size();
                        sqcVar = this.v2;
                        if (i5 >= size3) {
                            break;
                        }
                        sqcVar.a(i5, (CharSequence) arrayList6.get(i5));
                        i5++;
                    }
                    sqcVar.y.f();
                    this.u2.requestLayout();
                }
                int currentTabId = this.v2.getCurrentTabId();
                int i6 = this.h2;
                if (currentTabId != i6) {
                    this.v2.g(1.0f, i6);
                }
            }
            if (this.h2 == this.g2 && !this.T1 && this.S1 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 == this.A2) {
                j = 0;
            } else {
                this.A2 = z3;
                ViewPropertyAnimator animate = this.a2.animate();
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
                n63 n63Var = n63.h;
                duration.setInterpolator(n63Var).start();
                ViewPropertyAnimator animate2 = this.b2.animate();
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
                scaleX2.scaleY(f6).setDuration(380L).setInterpolator(n63Var).start();
            }
            if (this.d2 != null && this.h2 == this.f2) {
                arrayList2 = new ArrayList();
                ArrayList arrayList8 = this.d2.l;
                int size4 = arrayList8.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj3 = arrayList8.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                    TL_stars.StarGift starGift3 = savedStarGift.gift;
                    if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !wz7.o(starGift3)) {
                        arrayList2.add(savedStarGift.gift);
                    }
                }
            }
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList2.get(i9);
                int i10 = this.h2;
                if (i10 == this.e2 || i10 == this.f2 || (i10 == this.g2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                    if (!starGift4.sold_out && starGift4.availability_resale > j && i10 != this.g2) {
                        if (i10 == this.f2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        yfc i11 = p15.i(i10, starGift4, z6, z7, false, false, false);
                        starGift = starGift4;
                        arrayList.add(i11);
                        i8++;
                    } else {
                        starGift = starGift4;
                    }
                    int i12 = this.h2;
                    if (i12 == this.f2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    arrayList.add(p15.i(i12, starGift, z4, z5, true, false, false));
                    i8++;
                }
            }
            int i13 = this.h2;
            int i14 = this.f2;
            if (i13 == i14 && (o4bVar = this.d2) != null && !o4bVar.j) {
                o4bVar.a();
                yfc q4 = yfc.q(4, 34);
                q4.v = 1;
                arrayList.add(q4);
                yfc q5 = yfc.q(5, 34);
                q5.v = 1;
                arrayList.add(q5);
                yfc q6 = yfc.q(6, 34);
                q6.v = 1;
                arrayList.add(q6);
            } else if (i13 != i14 && v.C) {
                yfc q7 = yfc.q(4, 34);
                q7.v = 1;
                arrayList.add(q7);
                yfc q8 = yfc.q(5, 34);
                q8.v = 1;
                arrayList.add(q8);
                yfc q9 = yfc.q(6, 34);
                q9.v = 1;
                arrayList.add(q9);
            }
            if (i8 >= 9) {
                f5 = 40.0f;
            }
            arrayList.add(yfc.E(ul.M(f5)));
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if (disallowedGiftsSettings7 != null && !disallowedGiftsSettings7.disallow_unique_stargifts && arrayList2.isEmpty()) {
            arrayList.add(yfc.E(ul.M(300.0f)));
        }
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i < ce9Var.getChildCount()) {
                View childAt = ce9Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return ce9Var.getY() + childAt.getY();
                }
                if (S > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else if (f == Float.MAX_VALUE) {
                return ce9Var.getHeight();
            } else {
                return f;
            }
        }
    }

    public final void V0(boolean z) {
        this.i2 = z;
        this.P1.O(false);
    }

    public final void W0() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.c2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.Q1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.Q1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.Q1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.Q1.iterator();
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
                    n05 n05Var = new n05(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(n05Var);
                    if (j21.b()) {
                        if (n05Var.f() > j) {
                            j = n05Var.f();
                        }
                    } else if (n05Var.h() != null && gj0.h().j()) {
                        ?? obj = new Object();
                        obj.b = "inapp";
                        obj.a = n05Var.h();
                        arrayList2.add(obj.a());
                    }
                }
            }
            if (j21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((n05) obj2).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                gj0.h().o(arrayList2, new a15(this));
            }
        }
        if (arrayList.isEmpty()) {
            ro0.l(this.O1, null, new b15(this, (byte) 1));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        if (i == yt7.o5) {
            W0();
        } else if (i == yt7.I3) {
            hhc hhcVar2 = this.P1;
            if (hhcVar2 != null) {
                hhcVar2.O(true);
            }
        } else if (i == yt7.G0) {
            if (!this.I) {
                long longValue = ((Long) objArr[0]).longValue();
                long j = this.S1;
                if (longValue == j && j > 0) {
                    int i3 = this.O1;
                    TLRPC.UserFull Y1 = qh7.s1(i3).Y1(j);
                    if (j != uic.h(i3).e() && Y1 != null) {
                        disallowedGiftsSettings = Y1.disallowed_stargifts;
                    } else {
                        disallowedGiftsSettings = null;
                    }
                    this.R1 = disallowedGiftsSettings;
                    if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                        dismiss();
                        e S = LaunchActivity.S();
                        if (S != null) {
                            f10.v(fg6.a0(null, null, 2131743339, ai3.s(j)), h41.b0(S), 2131624012, 36);
                            return;
                        }
                        return;
                    }
                    hhc hhcVar3 = this.P1;
                    if (hhcVar3 != null) {
                        hhcVar3.O(true);
                    }
                }
                ArrayList arrayList = this.c2;
                if (arrayList == null || arrayList.isEmpty()) {
                    W0();
                    hhc hhcVar4 = this.P1;
                    if (hhcVar4 != null) {
                        hhcVar4.O(true);
                    }
                }
            }
        } else if (i == yt7.L3) {
            if (!this.I) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
                new h41(this.c, this.H0).s(starGift.sticker, fg6.M0(2131749906, null), ul.U2(fg6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
                hhc hhcVar5 = this.P1;
                if (hhcVar5 != null) {
                    hhcVar5.O(true);
                }
            }
        } else if (i == yt7.J3 && objArr[1] == this.d2 && (hhcVar = this.P1) != null) {
            hhcVar.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        yt7.f(i).n(this, yt7.o5);
        yt7.f(i).n(this, yt7.I3);
        yt7.f(i).n(this, yt7.G0);
        yt7.f(i).n(this, yt7.L3);
        yt7.f(i).n(this, yt7.J3);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int i = this.O1;
        if (qh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.R1;
        if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
            e S = LaunchActivity.S();
            if (S != null) {
                f10.v(fg6.a0(null, null, 2131743339, ai3.s(this.S1)), h41.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        super.show();
    }

    public w15(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
