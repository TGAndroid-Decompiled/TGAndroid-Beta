package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class yz5 extends FrameLayout implements xxb {
    public final mf0 a;
    public final wva b;
    public final wva c;
    public final ad0 d;
    public final yi2 e;
    public yx2 f;
    public CharSequence h;
    public int n;

    public yz5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(mf0Var, j3f.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ii6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, j3f.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, j3f.l(1.0f, 0, 58));
        wva wvaVar = new wva(context);
        this.b = wvaVar;
        gzb.W(wvaVar, eyb.A6, null);
        wvaVar.setTypeface(bm.o());
        wvaVar.setTextSize(15);
        if (ii6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        wvaVar.setGravity(i3 | 48);
        if (ii6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(wvaVar, j3f.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        wva wvaVar2 = new wva(context);
        this.c = wvaVar2;
        wvaVar2.setTextSize(13);
        if (ii6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        wvaVar2.setGravity(i5 | 48);
        if (ii6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(wvaVar2, j3f.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            yi2 yi2Var = new yi2(21, null, context);
            this.e = yi2Var;
            yi2Var.b(-1, eyb.X5, eyb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ii6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(yi2Var, j3f.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        a59 a59Var = new a59(context);
        a59Var.setText(ii6.M0(2131748895, null));
        a59Var.setTextSize(1, 14.0f);
        gzb.X(a59Var, eyb.Bi, null);
        a59Var.setProgressColor(eyb.v0(null, eyb.wi, false));
        int i8 = eyb.Ql;
        xv9 e = wxb.e(eyb.v0(null, i8, false), 16.0f);
        czb M = gzb.M(i8);
        czb e2 = gzb.e(i8);
        a59Var.setBackground(e);
        gzb.j(a59Var, e, M, e2, null);
        a59Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        linearLayout.addView(a59Var, j3f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        a59Var.setOnClickListener(new rg5(this, (byte) 14));
    }

    public final void a(yx2 yx2Var, CharSequence charSequence) {
        this.f = yx2Var;
        this.h = charSequence;
        if (yx2Var == null) {
            return;
        }
        String str = yx2Var.i;
        String str2 = yx2Var.j;
        ad0 ad0Var = this.d;
        ad0Var.j(yx2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        wva wvaVar = this.b;
        if (charSequence2 != null) {
            wvaVar.l(charSequence2, true);
        } else {
            yx2 yx2Var2 = this.f;
            wvaVar.l(by2.m(0, yx2Var2.i, yx2Var2.j), false);
        }
        int i = eyb.s6;
        Integer valueOf = Integer.valueOf(i);
        wva wvaVar2 = this.c;
        wvaVar2.setTag(valueOf);
        gzb.W(wvaVar2, i, null);
        yx2 yx2Var3 = this.f;
        int i2 = yx2Var3.l;
        if (i2 > 0) {
            wvaVar2.l(ii6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            wvaVar2.l((CharSequence) yx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(ad0Var);
    }

    public yx2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((eyb.v0(null, eyb.D7, false) * 31) + eyb.v0(null, eyb.I7, false)) * 31) + eyb.v0(null, eyb.J7, false)) * 31) + eyb.v0(null, eyb.K7, false)) * 31) + eyb.v0(null, eyb.L7, false)) * 31) + eyb.v0(null, eyb.M7, false)) * 31) + eyb.v0(null, eyb.N7, false)) * 31) + eyb.v0(null, eyb.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                mf0 mf0Var = this.a;
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
