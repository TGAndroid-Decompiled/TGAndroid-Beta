package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class wx5 extends FrameLayout implements kvb {
    public final gf0 a;
    public final tta b;
    public final tta c;
    public final uc0 d;
    public final ii2 e;
    public kx2 f;
    public CharSequence h;
    public int n;

    public wx5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(23.0f));
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(gf0Var, n0f.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = fg6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, n0f.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, n0f.l(1.0f, 0, 58));
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        qwb.W(ttaVar, svb.G6, null);
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(15);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ttaVar.setGravity(i3 | 48);
        if (fg6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(ttaVar, n0f.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        tta ttaVar2 = new tta(context);
        this.c = ttaVar2;
        ttaVar2.setTextSize(13);
        if (fg6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        ttaVar2.setGravity(i5 | 48);
        if (fg6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(ttaVar2, n0f.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            ii2 ii2Var = new ii2(21, null, context);
            this.e = ii2Var;
            ii2Var.b(-1, svb.d6, svb.k7);
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(3);
            boolean z3 = fg6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(ii2Var, n0f.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        u29 u29Var = new u29(context);
        u29Var.setText(fg6.M0(2131748921, null));
        u29Var.setTextSize(1, 14.0f);
        qwb.X(u29Var, svb.Hi, null);
        u29Var.setProgressColor(svb.x0(null, svb.Ci, false));
        int i8 = svb.Wl;
        kg0 e = jvb.e(svb.x0(null, i8, false), 16.0f);
        mwb M = qwb.M(i8);
        mwb e2 = qwb.e(i8);
        u29Var.setBackground(e);
        qwb.j(u29Var, e, M, e2, null);
        u29Var.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        linearLayout.addView(u29Var, n0f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        u29Var.setOnClickListener(new bf5(this, (byte) 11));
    }

    public final void a(kx2 kx2Var, CharSequence charSequence) {
        this.f = kx2Var;
        this.h = charSequence;
        if (kx2Var == null) {
            return;
        }
        String str = kx2Var.i;
        String str2 = kx2Var.j;
        uc0 uc0Var = this.d;
        uc0Var.j(kx2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        tta ttaVar = this.b;
        if (charSequence2 != null) {
            ttaVar.l(charSequence2, true);
        } else {
            kx2 kx2Var2 = this.f;
            ttaVar.l(nx2.m(0, kx2Var2.i, kx2Var2.j), false);
        }
        int i = svb.y6;
        Integer valueOf = Integer.valueOf(i);
        tta ttaVar2 = this.c;
        ttaVar2.setTag(valueOf);
        qwb.W(ttaVar2, i, null);
        kx2 kx2Var3 = this.f;
        int i2 = kx2Var3.l;
        if (i2 > 0) {
            ttaVar2.l(fg6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            ttaVar2.l((CharSequence) kx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(uc0Var);
    }

    public kx2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = (((((((((((((svb.x0(null, svb.J7, false) * 31) + svb.x0(null, svb.O7, false)) * 31) + svb.x0(null, svb.P7, false)) * 31) + svb.x0(null, svb.Q7, false)) * 31) + svb.x0(null, svb.R7, false)) * 31) + svb.x0(null, svb.S7, false)) * 31) + svb.x0(null, svb.T7, false)) * 31) + svb.x0(null, svb.U7, false);
            if (x0 != this.n) {
                this.n = x0;
                gf0 gf0Var = this.a;
                if (gf0Var != null) {
                    gf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
