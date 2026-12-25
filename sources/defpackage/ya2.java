package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class ya2 extends m42 implements w6c, r28, fg4 {
    public final ep0 M;
    public final FrameLayout N;
    public final ew O;
    public final a62 P;
    public final HashSet Q;
    public final va2 R;
    public final wa2 S;
    public final aa4 T;
    public final q42 U;
    public final w42 V;

    public ya2(y42 y42Var, z6c z6cVar, Context context) {
        super(y42Var, z6cVar, context);
        this.M = new ep0(0, this, k93.h, 380L, false);
        this.Q = new HashSet();
        this.S = new wa2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        q42 q42Var = new q42(this.d, z6cVar, context);
        this.U = q42Var;
        w42 w42Var = new w42(context, this.d, new ye1(q42Var, (byte) 21));
        this.V = w42Var;
        q42Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        d7 d7Var = new d7(this, (byte) 9);
        n7 n7Var = q42Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(uo6.M0(2131752599, null));
        frameLayout.addView(w42Var, eff.g());
        FrameLayout.LayoutParams d = eff.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(q42Var, d);
        aa4 aa4Var = new aa4(context, z6cVar);
        this.T = aa4Var;
        aa4Var.c();
        addView(aa4Var, eff.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ew ewVar = new ew(this, context, z6cVar, (byte) 11);
        this.O = ewVar;
        ewVar.z1();
        setBlur3Capture(ewVar);
        this.r = true;
        this.n = true;
        v28.e().h(ewVar, v28.r4, new fj2(this, (byte) 19));
        ewVar.setClipToPadding(false);
        getContext();
        a62 a62Var = new a62(this, cn.M(9.0f), ewVar, (byte) 4);
        this.P = a62Var;
        ewVar.setLayoutManager(a62Var);
        a62Var.P = false;
        ewVar.setHorizontalScrollBarEnabled(false);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.setClipToPadding(false);
        addView(ewVar, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        va2 va2Var = new va2(this, context);
        this.R = va2Var;
        ewVar.setAdapter(va2Var);
        f8c.l(ewVar, 21, d7c.u5, z6cVar);
        ewVar.setOnItemClickListener(new t(this, (byte) 10));
        ewVar.setOnScrollListener(new x(this, (byte) 24));
        FrameLayout.LayoutParams e = eff.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(ya2 ya2Var) {
        return ya2Var.getCurrentTop();
    }

    public int getCurrentTop() {
        ew ewVar = this.O;
        if (ewVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ewVar.getChildAt(0);
            en9 en9Var = (en9) ewVar.J(childAt);
            if (en9Var != null) {
                int paddingTop = ewVar.getPaddingTop();
                if (en9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        y42 y42Var = this.d;
        if (y42Var.B2.J() > cn.M(20.0f)) {
            i3 = cn.M(8.0f);
            y42Var.M = false;
        } else {
            if (y42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            y42Var.M = true;
        }
        this.O.y1(0, i3 + y42Var.W.c, 0, this.f);
    }

    @Override
    public final void T(m42 m42Var) {
        this.P.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.k5));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
    }

    public final void d0() {
        boolean z;
        int i = 0;
        if (this.O.getAdapter().b() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.T.setVisibility(i);
        e0();
    }

    public final void e0() {
        View childAt;
        aa4 aa4Var = this.T;
        if (aa4Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        aa4Var.setTranslationY((childAt.getTop() + (aa4Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        ew ewVar = this.O;
        if (ewVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = ewVar.getChildAt(0);
        en9 en9Var = (en9) ewVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - cn.M(8.0f);
        if (top > 0 && en9Var != null && en9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        ep0 ep0Var = this.M;
        if (top >= 0 && en9Var != null && en9Var.b() == 0) {
            ep0Var.a(false, true);
        } else {
            ep0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return cn.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override
    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        arrayList.add(new h8c(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        int i = d7c.k5;
        arrayList.add(new h8c(this.O, 0, new Class[]{xa2.class}, new String[]{"nameTextView"}, (Drawable[]) null, (g8c) null, i));
        return arrayList;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.T);
        super.j(arrayList);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e0();
    }

    @Override
    public final boolean s() {
        if (this.U.h()) {
            return true;
        }
        return false;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(jo0 jo0Var) {
        q42 q42Var = this.U;
        if (q42Var != null) {
            q42Var.setupBlurredBackground(jo0Var.c(q42Var, che.a(this.c), false));
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void u0(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
