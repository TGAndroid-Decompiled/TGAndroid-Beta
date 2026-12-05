package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public abstract class w09 extends FrameLayout implements nt7 {
    public static final HashMap W = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final di2 G;
    public final FrameLayout H;
    public int I;
    public ny5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public n25 O;
    public boolean P;
    public int Q;
    public final xz8 R;
    public ArrayList S;
    public final dn0 T;
    public int U;
    public int V;
    public final e a;
    public final int b;
    public final long c;
    public final f4b d;
    public final e4b e;
    public final hvb f;
    public final sr0 h;
    public final lqc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final b61 x;
    public byte y;

    public w09(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.hvb r36, defpackage.jm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w09.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, hvb, jm0):void");
    }

    private ArrayList<Integer> getCollectionIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList d = this.e.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            arrayList.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
        }
        return arrayList;
    }

    public static void k(b8 b8Var, final f4b f4bVar, final Runnable runnable, final int i) {
        b8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                f4b f4bVar2 = f4b.this;
                f4bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = f4bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = f4bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    f4bVar2.g = i5;
                    f4bVar2.k(true);
                }
                runnable.run();
            }
        });
        b8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                f4b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        f4b f4bVar;
        s09 currentPage = getCurrentPage();
        if (currentPage != null && (f4bVar = currentPage.e) != null && currentPage.d) {
            int i = f4bVar.d;
            new z8a(this.a, this.c, i, new h71(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        e4b e4bVar = this.e;
        if (e4bVar.h() && e4bVar.d().size() < kh7.s1(this.b).n4.B.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != nic.h(i2).e()) {
                return false;
            }
            return true;
        }
        return ne2.w(5, kh7.s1(i2).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        if (this.c >= 0 || this.d.h == null) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int i5 = rt7.J3;
        LinearLayout linearLayout = this.E;
        b61 b61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                b61Var.setVisibility(i4);
                if (d()) {
                    i6 = 0;
                }
                linearLayout.setVisibility(i6);
                this.y = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.G.a(bool.booleanValue(), true);
                }
            }
        } else if (i == rt7.K3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                q();
            }
        } else if (i == 2) {
            if (d()) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            b61Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.y = (byte) 60;
            setVisibleHeight(this.V);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.Q > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i < d.size()) {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.Q) {
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                }
            }
            if (i >= 0 && tL_starGiftCollection != null) {
                this.Q = 0;
                this.n.e(tL_starGiftCollection.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        sr0 sr0Var = this.h;
        if (sr0Var != null && this.n != null) {
            sr0Var.l(z);
            e();
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        f4b f4bVar;
        s09 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (f4bVar = currentPage.e) == null || !f4bVar.l(currentPage.I)) {
            if (this.P && (arrayList = this.S) != null && !arrayList.equals(getCollectionIds())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - wx6.y(this.y, Math.max(pl.M(240.0f), this.V) + (-frameLayout.getTop()), 1);
        if (this.V < pl.M(240.0f)) {
            translationY += Math.min(pl.M(240.0f) - this.V, pl.M(this.y));
        }
        return (int) (pl.M(this.y) - translationY);
    }

    public f4b getCurrentList() {
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public td9 getCurrentListView() {
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public s09 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (s09) currentView;
    }

    public int getGiftsCount() {
        int i;
        f4b f4bVar;
        int i2;
        s09 currentPage = getCurrentPage();
        f4b f4bVar2 = this.d;
        if (currentPage != null && (f4bVar = currentPage.e) != f4bVar2) {
            if (f4bVar != null && (i2 = f4bVar.n) > 0) {
                return i2;
            }
        } else if (f4bVar2 != null && (i = f4bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = kh7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = kh7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        f4b f4bVar = this.d;
        if (f4bVar != null && !f4bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < f4bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) f4bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        View[] viewPages;
        sr0 sr0Var = this.h;
        float f = 0.0f;
        if (sr0Var.getViewPages() != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof s09) {
                    f = (((s09) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        lqc lqcVar = this.n;
        if (lqcVar != null) {
            return lqcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.P) {
            return true;
        }
        s09 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public final void i(fkc fkcVar, String str) {
        View view;
        int i;
        gy5 gy5Var;
        Context context = getContext();
        Activity X = pl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        qd[] qdVarArr = new qd[1];
        hvb hvbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        qd qdVar = alertDialog$Builder.a;
        if (str != null) {
            qdVar.S = ag6.M0(2131750166, null);
        } else {
            qdVar.S = ag6.M0(2131750046, null);
            qdVar.U = ag6.M0(2131750047, null);
        }
        h09 h09Var = new h09(this, context, hvbVar);
        h09Var.s0 = true;
        h09Var.setOnEditorActionListener(new gw0(h09Var, fkcVar, qdVarArr, view, (byte) 1));
        sw6.d0(this.b).O(pl.G0(), true);
        h09Var.setTextSize(1, 18.0f);
        jwb.X(h09Var, lvb.j5, hvbVar);
        jwb.l(h09Var, 34, lvb.Oi, hvbVar);
        h09Var.setHintText(ag6.M0(2131750048, null));
        h09Var.setFocusable(true);
        h09Var.setInputType(147457);
        jwb.F(h09Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        h09Var.setImeOptions(6);
        h09Var.setBackgroundDrawable(null);
        h09Var.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        h09Var.addTextChangedListener(new yy1(h09Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        h09Var.setText(str);
        linearLayout.addView(h09Var, j0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        qdVar.a = pl.M(292.0f);
        if (str != null) {
            i = 2131751292;
        } else {
            i = 2131751710;
        }
        alertDialog$Builder.j(ag6.M0(i, null), new ue8(h09Var, fkcVar, (byte) 14));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new ab8((byte) 12));
        qdVarArr[0] = qdVar;
        ny5 ny5Var = this.J;
        if (ny5Var != null && (gy5Var = ny5Var.m) != null) {
            gy5Var.setSoftInputMode(48);
        }
        pl.W2(X, this.a.getClassGuid());
        qdVarArr[0].setOnDismissListener(new lf(this, h09Var, X, (byte) 7));
        qdVarArr[0].setOnShowListener(new qg(h09Var, (byte) 5));
        qdVarArr[0].show();
        qd qdVar2 = qdVarArr[0];
        qdVar2.k0 = false;
        qdVar2.c(-1);
        h09Var.setSelection(h09Var.getText().length());
    }

    public final void j() {
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void l(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.P != z) {
            lqc lqcVar = this.n;
            if (z) {
                this.S = getCollectionIds();
            } else if (!z2 && (arrayList = this.S) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.S;
                e4b e4bVar = this.e;
                e4bVar.l(arrayList3);
                int i = 0;
                f(false);
                s09 currentPage = getCurrentPage();
                if (currentPage != null) {
                    if (currentPage.d) {
                        i = e4bVar.f(currentPage.e.d) + 1;
                    }
                    lqcVar.f(0.0f, i, i);
                }
            }
            this.P = z;
            boolean h = h();
            bqa bqaVar = ((ana) this).a0;
            bqaVar.setReorderSaveShown(h);
            bqaVar.L1(true);
            bqaVar.U0();
            lqcVar.setReordering(z);
            if (!z) {
                xz8 xz8Var = this.R;
                pl.r(xz8Var);
                if (z2 && ((arrayList2 = this.S) == null || !arrayList2.equals(getCollectionIds()))) {
                    pl.e3(xz8Var);
                }
                this.S = null;
            }
        }
    }

    public final boolean m(int i) {
        f4b f4bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            e4b e4bVar = this.e;
            if (i2 < e4bVar.d().size()) {
                if (i2 >= 0 && i2 < e4bVar.d().size()) {
                    f4bVar = e4bVar.e(((TL_stars.TL_starGiftCollection) e4bVar.d().get(i2)).collection_id);
                } else {
                    f4bVar = null;
                }
                if (f4bVar != null) {
                    return f4bVar.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void n() {
        float f;
        float f2;
        float nextPositionAlpha;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        y21 y21Var;
        sr0 sr0Var = this.h;
        if (sr0Var != null) {
            if (sr0Var.getCurrentPosition() == sr0Var.getNextPosition()) {
                if (m(sr0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (m(sr0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = sr0Var.getCurrentPositionAlpha() * f;
                if (m(sr0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (sr0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float y = wx6.y(this.y, (-frameLayout.getTop()) + this.V, 1);
            float M = ((pl.M(68.0f) + 2) * nextPositionAlpha) + y;
            int i = 0;
            if (this.V > pl.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            dn0 dn0Var = this.T;
            dn0Var.a(z, true);
            float f3 = dn0Var.e;
            float T1 = pl.T1(pl.M(60.0f) + y, (pl.M(16.0f) * nextPositionAlpha) + y, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.H.setTranslationY(pl.T1(pl.M(60.0f) + M, M, f3) - pl.M(200.0f));
            frameLayout.setTranslationY(T1 - this.U);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && sr0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            u31 u31Var = u31.x;
            if (u31Var != null && (y21Var = u31Var.e) != null) {
                y21Var.updatePosition();
            }
        }
    }

    public final void o() {
        b61 b61Var = this.x;
        b61Var.updateColors();
        int i = lvb.Fi;
        hvb hvbVar = this.f;
        int g1 = ((ana) this).a0.g1(lvb.v0(i, hvbVar));
        if (b61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) b61Var.getBackground()).getPaint().getColor() != g1) {
                lvb.A1(g1, b61Var.getBackground());
                b61Var.invalidate();
            }
        } else {
            b61Var.setBackground(lvb.b0(pl.M(19.0f), g1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    s09 s09Var = (s09) view;
                    hvb hvbVar2 = s09Var.c;
                    if (s09Var.r != null) {
                        s09Var.w.setTextColor(lvb.v0(lvb.G6, hvbVar2));
                        s09Var.x.setTextColor(lvb.v0(lvb.Fi, hvbVar2));
                    } else {
                        s09Var.F.setTextColor(lvb.v0(lvb.G6, hvbVar2));
                        s09Var.G.setTextColor(lvb.v0(lvb.y6, hvbVar2));
                        s09Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(lvb.v0(lvb.j5, hvbVar));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        rt7.f(i).b(this, rt7.J3);
        rt7.f(i).b(this, rt7.K3);
        rt7.f(i).b(this, 2);
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        q();
        f4b f4bVar = this.d;
        if (f4bVar != null) {
            f4bVar.o = true;
            f4bVar.a();
        }
        e4b e4bVar = this.e;
        if (e4bVar != null) {
            e4bVar.j = true;
            e4bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        s09 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        rt7.f(i).n(this, rt7.J3);
        rt7.f(i).n(this, rt7.K3);
        rt7.f(i).n(this, 2);
        f4b f4bVar = this.d;
        if (f4bVar != null) {
            f4bVar.o = false;
        }
        e4b e4bVar = this.e;
        if (e4bVar != null) {
            e4bVar.j = false;
        }
    }

    public final void p() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof s09) {
                s09 s09Var = (s09) view;
                wa waVar = s09Var.f;
                int paddingTop = waVar.getPaddingTop();
                s09Var.h();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    pl.K(waVar, new d09(s09Var, paddingTop2, (byte) 0));
                }
            }
        }
    }

    public final void q() {
        boolean z;
        View[] viewPages;
        if (this.e.d().isEmpty() && !b()) {
            z = false;
        } else {
            z = true;
        }
        sr0 sr0Var = this.h;
        if (sr0Var.getViewPages() != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof s09) {
                    ((s09) view).setHasTabs(z);
                }
            }
        }
    }

    public final void r() {
        float f;
        View[] viewPages;
        float f2;
        lqc lqcVar = this.n;
        if (lqcVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - pl.M(42.0f));
        float l = Utilities.l(pl.z1(min - this.L, -pl.M(42.0f), 0.0f));
        float T1 = pl.T1(0.9f, 1.0f, l);
        lqcVar.setTranslationY(min);
        lqcVar.setScaleX(T1);
        lqcVar.setScaleY(T1);
        sr0 sr0Var = this.h;
        if (sr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof s09) {
                    if (((s09) view).J) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    f += f2;
                }
            }
        } else {
            f = 0.0f;
        }
        lqcVar.setAlpha(p1f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.U != i) {
            this.U = i;
            n();
        }
    }

    public void setGlassEngine(n25 n25Var) {
        View[] viewPages;
        this.O = n25Var;
        sr0 sr0Var = this.h;
        n25Var.c(sr0Var);
        for (View view : sr0Var.getViewPages()) {
            if (view instanceof s09) {
                n25Var.b(((s09) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            p();
            r();
            n();
        }
    }

    public void setReordering(boolean z) {
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            s09.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        l(z, true);
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.V = i;
        n();
        sr0 sr0Var = this.h;
        if (sr0Var != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof s09) {
                    ((s09) view).setVisibleHeight(this.V);
                }
            }
        }
    }
}
