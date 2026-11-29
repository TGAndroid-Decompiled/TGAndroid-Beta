package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yma extends my0 implements kp7 {
    public final az9 l1;
    public final s30 m1;
    public final Drawable n1;
    public TextView o1;
    public int p1;
    public boolean q1;
    public final xma r1;
    public int s1;

    public yma(Context context, xma xmaVar, wqb wqbVar) {
        super(1, wqbVar, context, false);
        op7.e().b(this, op7.G4);
        this.r1 = xmaVar;
        J();
        Drawable mutate = context.getResources().getDrawable(2131232745).mutate();
        this.n1 = mutate;
        int i = brb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(brb.v0(i, this.J0), PorterDuff.Mode.MULTIPLY));
        a46 a46Var = new a46((byte) 24, context, this);
        this.b = a46Var;
        a46Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        az9 az9Var = new az9((byte) 3, context, this);
        this.l1 = az9Var;
        getContext();
        az9Var.setLayoutManager(new v66(1, false));
        s30 s30Var = new s30(this, context, (byte) 15);
        this.m1 = s30Var;
        az9Var.setAdapter(s30Var);
        az9Var.setVerticalScrollBarEnabled(false);
        az9Var.setClipToPadding(false);
        az9Var.setEnabled(true);
        asb.l(az9Var, 21, brb.A5, wqbVar);
        az9Var.setOnScrollListener(new ur7(this, (byte) 22));
        az9Var.setOnItemClickListener(new u59(this, (byte) 10));
        this.b.addView(az9Var, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231242);
        this.b.addView(view, dve.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        asb.h(brb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = brb.Zi;
        asb.X(textView, i3, null);
        textView.setGravity(17);
        hg0 f0 = brb.f0(brb.w0(null, i3, false) & 268435455, 0, -1);
        wrb g = asb.g(i3, 15);
        textView.setBackground(f0);
        asb.j(textView, f0, null, g, null);
        textView.setPadding(hm.L(33.0f), 0, hm.L(33.0f), 0);
        textView.setText(nd6.M0(2131752538, null).toUpperCase());
        textView.setTypeface(hm.o());
        b6Var.addView(textView, dve.e(-2, -1, 51));
        LinearLayout j = mk9.j(context, 0);
        hg0 f02 = brb.f0(brb.w0(null, i3, false) & 268435455, 0, -1);
        wrb g2 = asb.g(i3, 15);
        j.setBackground(f02);
        asb.j(j, f02, null, g2, null);
        j.setPadding(hm.L(33.0f), 0, hm.L(33.0f), 0);
        b6Var.addView(j, dve.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        um8.v(textView2, 1, 13.0f);
        asb.X(textView2, brb.cj, null);
        textView2.setGravity(17);
        int L = hm.L(11.0f);
        int i4 = brb.bj;
        ShapeDrawable b0 = brb.b0(L, brb.w0(null, i4, false));
        wrb M = asb.M(i4);
        textView2.setBackground(b0);
        asb.j(textView2, b0, M, null, null);
        textView2.setMinWidth(hm.L(23.0f));
        textView2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), hm.L(1.0f));
        TextView m = um8.m(j, textView2, dve.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        asb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(hm.L(8.0f));
        m.setText(nd6.M0(2131745336, null).toUpperCase());
        m.setTypeface(hm.o());
        j.addView(m, dve.r(-2, -2, 16));
        asb.h(i, wqbVar, b6Var);
        this.b.addView(b6Var, dve.e(-1, 48, 83));
        textView.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        asb.X(textView, brb.q7, wqbVar);
        textView.setText(nd6.M0(2131744465, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final yma b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yma ymaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.c(new ye6(hf6.f(i5), (byte) 5));
                        }
                        ymaVar.dismiss();
                        return;
                    default:
                        ymaVar.dismiss();
                        return;
                }
            }
        });
        asb.X(m, brb.n5, wqbVar);
        m.setText(nd6.M0(2131751974, null).toUpperCase());
        j.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final yma b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yma ymaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.c(new ye6(hf6.f(i5), (byte) 5));
                        }
                        ymaVar.dismiss();
                        return;
                    default:
                        ymaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        s30Var.f();
    }

    public static gf6 E0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = hf6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (gf6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void F0() {
        az9 az9Var = this.l1;
        if (az9Var.getChildCount() <= 0) {
            int paddingTop = az9Var.getPaddingTop();
            this.p1 = paddingTop;
            az9Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = az9Var.getChildAt(0);
        e99 e99Var = (e99) az9Var.H(childAt);
        int top = childAt.getTop() - hm.L(8.0f);
        if (top > 0 && e99Var != null && e99Var.b() == 0) {
            i = top;
        }
        if (this.p1 != i) {
            this.p1 = i;
            az9Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.G4) {
            if (hf6.g() == 0) {
                dismiss();
            } else {
                this.m1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        op7.e().n(this, op7.G4);
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            int v0 = brb.v0(brb.h5, this.J0);
            Drawable drawable = this.n1;
            if (drawable != null && v0 != this.s1) {
                this.s1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
