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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class xy8 extends FrameLayout implements kr7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final qh2 G;
    public final FrameLayout H;
    public int I;
    public hx5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public j15 O;
    public boolean P;
    public int Q;
    public final yx8 R;
    public final qm0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final a2b d;
    public final z1b e;
    public final atb f;
    public final fr0 h;
    public final aoc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final o51 x;
    public byte y;

    public xy8(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.atb r36, defpackage.wl0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, atb, wl0):void");
    }

    public static void j(a8 a8Var, final a2b a2bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                a2b a2bVar2 = a2b.this;
                a2bVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = a2bVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = a2bVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    a2bVar2.g = i5;
                    a2bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                a2b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        a2b a2bVar;
        ty8 currentPage = getCurrentPage();
        if (currentPage != null && (a2bVar = currentPage.e) != null && currentPage.d) {
            int i = a2bVar.d;
            new d7a(this.a, this.c, i, new u61(this, i, currentPage, (byte) 4)).show();
        }
    }

    public final boolean b() {
        z1b z1bVar = this.e;
        if (z1bVar.h() && z1bVar.d().size() < fg7.s1(this.b).l4.z.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != dgc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return ae2.w(5, fg7.s1(i2).M0(Long.valueOf(-j)));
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
        int i5 = or7.H3;
        LinearLayout linearLayout = this.E;
        o51 o51Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                o51Var.setVisibility(i4);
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
        } else if (i == or7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                o();
            }
        } else if (i == 2) {
            if (d()) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            o51Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.y = (byte) 60;
            setVisibleHeight(this.U);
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
        fr0 fr0Var = this.h;
        if (fr0Var != null && this.n != null) {
            fr0Var.l(z);
            e();
        }
    }

    public final boolean g() {
        if (this.P) {
            return true;
        }
        ty8 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - rw6.y(this.y, Math.max(gl.M(240.0f), this.U) + (-frameLayout.getTop()), 1);
        if (this.U < gl.M(240.0f)) {
            translationY += Math.min(gl.M(240.0f) - this.U, gl.M(this.y));
        }
        return (int) (gl.M(this.y) - translationY);
    }

    public a2b getCurrentList() {
        ty8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public ub9 getCurrentListView() {
        ty8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public ty8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (ty8) currentView;
    }

    public int getGiftsCount() {
        int i;
        a2b a2bVar;
        int i2;
        ty8 currentPage = getCurrentPage();
        a2b a2bVar2 = this.d;
        if (currentPage != null && (a2bVar = currentPage.e) != a2bVar2) {
            if (a2bVar != null && (i2 = a2bVar.n) > 0) {
                return i2;
            }
        } else if (a2bVar2 != null && (i = a2bVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Y1 = fg7.s1(i4).Y1(j);
            if (Y1 == null) {
                return 0;
            }
            return Y1.stargifts_count;
        }
        TLRPC.ChatFull N0 = fg7.s1(i4).N0(-j);
        if (N0 == null) {
            return 0;
        }
        return N0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        a2b a2bVar = this.d;
        if (a2bVar != null && !a2bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < a2bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) a2bVar.l.get(i2)).gift.getDocument();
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
        fr0 fr0Var = this.h;
        float f = 0.0f;
        if (fr0Var.getViewPages() != null) {
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof ty8) {
                    f = (((ty8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        aoc aocVar = this.n;
        if (aocVar != null) {
            return aocVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(vhc vhcVar, String str) {
        View view;
        int i;
        bx5 bx5Var;
        Context context = getContext();
        Activity X = gl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        hd[] hdVarArr = new hd[1];
        atb atbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        hd hdVar = alertDialog$Builder.a;
        if (str != null) {
            hdVar.S = ue6.M0(2131750166, null);
        } else {
            hdVar.S = ue6.M0(2131750046, null);
            hdVar.U = ue6.M0(2131750047, null);
        }
        iy8 iy8Var = new iy8(this, context, atbVar);
        iy8Var.s0 = true;
        iy8Var.setOnEditorActionListener(new tv0(iy8Var, vhcVar, hdVarArr, view, (byte) 1));
        nv6.d0(this.b).O(gl.G0(), true);
        iy8Var.setTextSize(1, 18.0f);
        cub.X(iy8Var, etb.j5, atbVar);
        cub.l(iy8Var, 34, etb.Oi, atbVar);
        iy8Var.setHintText(ue6.M0(2131750048, null));
        iy8Var.setFocusable(true);
        iy8Var.setInputType(147457);
        cub.F(iy8Var, etb.k6, etb.l6, etb.p7, atbVar);
        iy8Var.setImeOptions(6);
        iy8Var.setBackgroundDrawable(null);
        iy8Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        iy8Var.addTextChangedListener(new ly1(iy8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        iy8Var.setText(str);
        linearLayout.addView(iy8Var, vxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        if (str != null) {
            i = 2131751292;
        } else {
            i = 2131751710;
        }
        alertDialog$Builder.j(ue6.M0(i, null), new wc8(iy8Var, vhcVar, (byte) 14));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new af8((byte) 8));
        hdVarArr[0] = hdVar;
        hx5 hx5Var = this.J;
        if (hx5Var != null && (bx5Var = hx5Var.m) != null) {
            bx5Var.setSoftInputMode(48);
        }
        gl.V2(X, this.a.getClassGuid());
        hdVarArr[0].setOnDismissListener(new bf(this, iy8Var, X, (byte) 7));
        hdVarArr[0].setOnShowListener(new hg(iy8Var, (byte) 5));
        hdVarArr[0].show();
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.c(-1);
        iy8Var.setSelection(iy8Var.getText().length());
    }

    public final void i() {
        ty8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.e();
        }
        setReorderingCollections(false);
    }

    public final boolean k(int i) {
        a2b a2bVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            z1b z1bVar = this.e;
            if (i2 < z1bVar.d().size()) {
                if (i2 >= 0 && i2 < z1bVar.d().size()) {
                    a2bVar = z1bVar.e(((TL_stars.TL_starGiftCollection) z1bVar.d().get(i2)).collection_id);
                } else {
                    a2bVar = null;
                }
                if (a2bVar != null) {
                    return a2bVar.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void l() {
        float f;
        float f2;
        float nextPositionAlpha;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        l21 l21Var;
        fr0 fr0Var = this.h;
        if (fr0Var != null) {
            if (fr0Var.getCurrentPosition() == fr0Var.getNextPosition()) {
                if (k(fr0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (k(fr0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = fr0Var.getCurrentPositionAlpha() * f;
                if (k(fr0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (fr0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float y = rw6.y(this.y, (-frameLayout.getTop()) + this.U, 1);
            float M = ((gl.M(68.0f) + 2) * nextPositionAlpha) + y;
            int i = 0;
            if (this.U > gl.M(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            qm0 qm0Var = this.S;
            qm0Var.a(z, true);
            float f3 = qm0Var.e;
            float S1 = gl.S1(gl.M(60.0f) + y, (gl.M(16.0f) * nextPositionAlpha) + y, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.H.setTranslationY(gl.S1(gl.M(60.0f) + M, M, f3) - gl.M(200.0f));
            frameLayout.setTranslationY(S1 - this.T);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && fr0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            h31 h31Var = h31.x;
            if (h31Var != null && (l21Var = h31Var.e) != null) {
                l21Var.updatePosition();
            }
        }
    }

    public final void m() {
        o51 o51Var = this.x;
        o51Var.updateColors();
        int i = etb.Fi;
        atb atbVar = this.f;
        int c1 = ((cla) this).W.c1(etb.v0(i, atbVar));
        if (o51Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) o51Var.getBackground()).getPaint().getColor() != c1) {
                etb.A1(c1, o51Var.getBackground());
                o51Var.invalidate();
            }
        } else {
            o51Var.setBackground(etb.b0(gl.M(19.0f), c1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    ty8 ty8Var = (ty8) view;
                    atb atbVar2 = ty8Var.c;
                    if (ty8Var.r != null) {
                        ty8Var.w.setTextColor(etb.v0(etb.G6, atbVar2));
                        ty8Var.x.setTextColor(etb.v0(etb.Fi, atbVar2));
                    } else {
                        ty8Var.F.setTextColor(etb.v0(etb.G6, atbVar2));
                        ty8Var.G.setTextColor(etb.v0(etb.y6, atbVar2));
                        ty8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(etb.v0(etb.j5, atbVar));
    }

    public final void n() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof ty8) {
                ty8 ty8Var = (ty8) view;
                va vaVar = ty8Var.f;
                int paddingTop = vaVar.getPaddingTop();
                ty8Var.g();
                int paddingTop2 = paddingTop - vaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(vaVar, new ey8(ty8Var, paddingTop2, (byte) 0));
                }
            }
        }
    }

    public final void o() {
        boolean z;
        View[] viewPages;
        if (this.e.d().isEmpty() && !b()) {
            z = false;
        } else {
            z = true;
        }
        fr0 fr0Var = this.h;
        if (fr0Var.getViewPages() != null) {
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof ty8) {
                    ((ty8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        or7.f(i).b(this, or7.H3);
        or7.f(i).b(this, or7.I3);
        or7.f(i).b(this, 2);
        ty8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        a2b a2bVar = this.d;
        if (a2bVar != null) {
            a2bVar.o = true;
            a2bVar.a();
        }
        z1b z1bVar = this.e;
        if (z1bVar != null) {
            z1bVar.j = true;
            z1bVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ty8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        or7.f(i).n(this, or7.H3);
        or7.f(i).n(this, or7.I3);
        or7.f(i).n(this, 2);
        a2b a2bVar = this.d;
        if (a2bVar != null) {
            a2bVar.o = false;
        }
        z1b z1bVar = this.e;
        if (z1bVar != null) {
            z1bVar.j = false;
        }
    }

    public final void p() {
        float f;
        View[] viewPages;
        float f2;
        aoc aocVar = this.n;
        if (aocVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - gl.M(42.0f));
        float l = Utilities.l(gl.y1(min - this.L, -gl.M(42.0f), 0.0f));
        float S1 = gl.S1(0.9f, 1.0f, l);
        aocVar.setTranslationY(min);
        aocVar.setScaleX(S1);
        aocVar.setScaleY(S1);
        fr0 fr0Var = this.h;
        if (fr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof ty8) {
                    if (((ty8) view).I) {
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
        aocVar.setAlpha(bze.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(j15 j15Var) {
        View[] viewPages;
        this.O = j15Var;
        fr0 fr0Var = this.h;
        j15Var.c(fr0Var);
        for (View view : fr0Var.getViewPages()) {
            if (view instanceof ty8) {
                j15Var.b(((ty8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            n();
            p();
            l();
        }
    }

    public void setReordering(boolean z) {
        ty8 currentPage = getCurrentPage();
        if (currentPage != null) {
            ty8.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        if (this.P != z) {
            this.P = z;
            q(g());
            this.n.setReordering(z);
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    gl.d3(new b96(profileActivity, (byte) 28));
                }
            }
            if (!z) {
                yx8 yx8Var = this.R;
                gl.r(yx8Var);
                gl.d3(yx8Var);
            }
        }
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.U = i;
        l();
        fr0 fr0Var = this.h;
        if (fr0Var != null) {
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof ty8) {
                    ((ty8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
