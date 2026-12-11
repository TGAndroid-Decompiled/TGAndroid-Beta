package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class zy5 extends FrameLayout implements bwb {
    public final lf0 a;
    public final kua b;
    public final kua c;
    public final zc0 d;
    public final mi2 e;
    public mx2 f;
    public CharSequence h;
    public int n;

    public zy5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(23.0f));
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(lf0Var, b1f.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = jh6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, b1f.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, b1f.l(1.0f, 0, 58));
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        hxb.W(kuaVar, jwb.G6, null);
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(15);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kuaVar.setGravity(i3 | 48);
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(kuaVar, b1f.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        kua kuaVar2 = new kua(context);
        this.c = kuaVar2;
        kuaVar2.setTextSize(13);
        if (jh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        kuaVar2.setGravity(i5 | 48);
        if (jh6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(kuaVar2, b1f.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            mi2 mi2Var = new mi2(21, null, context);
            this.e = mi2Var;
            mi2Var.b(-1, jwb.d6, jwb.k7);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = jh6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(mi2Var, b1f.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        u39 u39Var = new u39(context);
        u39Var.setText(jh6.M0(2131748904, null));
        u39Var.setTextSize(1, 14.0f);
        hxb.X(u39Var, jwb.Hi, null);
        u39Var.setProgressColor(jwb.x0(null, jwb.Ci, false));
        int i8 = jwb.Wl;
        pg0 e = awb.e(jwb.x0(null, i8, false), 16.0f);
        dxb M = hxb.M(i8);
        dxb e2 = hxb.e(i8);
        u39Var.setBackground(e);
        hxb.j(u39Var, e, M, e2, null);
        u39Var.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        linearLayout.addView(u39Var, b1f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        u39Var.setOnClickListener(new tf5(this, (byte) 14));
    }

    public final void a(mx2 mx2Var, CharSequence charSequence) {
        this.f = mx2Var;
        this.h = charSequence;
        if (mx2Var == null) {
            return;
        }
        String str = mx2Var.i;
        String str2 = mx2Var.j;
        zc0 zc0Var = this.d;
        zc0Var.j(mx2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        kua kuaVar = this.b;
        if (charSequence2 != null) {
            kuaVar.l(charSequence2, true);
        } else {
            mx2 mx2Var2 = this.f;
            kuaVar.l(px2.m(0, mx2Var2.i, mx2Var2.j), false);
        }
        int i = jwb.y6;
        Integer valueOf = Integer.valueOf(i);
        kua kuaVar2 = this.c;
        kuaVar2.setTag(valueOf);
        hxb.W(kuaVar2, i, null);
        mx2 mx2Var3 = this.f;
        int i2 = mx2Var3.l;
        if (i2 > 0) {
            kuaVar2.l(jh6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            kuaVar2.l((CharSequence) mx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(zc0Var);
    }

    public mx2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = (((((((((((((jwb.x0(null, jwb.J7, false) * 31) + jwb.x0(null, jwb.O7, false)) * 31) + jwb.x0(null, jwb.P7, false)) * 31) + jwb.x0(null, jwb.Q7, false)) * 31) + jwb.x0(null, jwb.R7, false)) * 31) + jwb.x0(null, jwb.S7, false)) * 31) + jwb.x0(null, jwb.T7, false)) * 31) + jwb.x0(null, jwb.U7, false);
            if (x0 != this.n) {
                this.n = x0;
                lf0 lf0Var = this.a;
                if (lf0Var != null) {
                    lf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
