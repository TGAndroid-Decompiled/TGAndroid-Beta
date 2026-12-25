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
public final class x1b extends h01 implements r28 {
    public final bda k1;
    public final ra2 l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final w1b q1;
    public int r1;

    public x1b(Context context, w1b w1bVar, z6c z6cVar) {
        super(1, z6cVar, context, false);
        v28.e().b(this, v28.M4);
        this.q1 = w1bVar;
        E();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        int i = d7c.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        ff6 ff6Var = new ff6((byte) 24, context, this);
        this.b = ff6Var;
        ff6Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        bda bdaVar = new bda((byte) 4, context, this);
        this.k1 = bdaVar;
        getContext();
        bdaVar.setLayoutManager(new bi6(1, false));
        ra2 ra2Var = new ra2(this, context, (byte) 14);
        this.l1 = ra2Var;
        bdaVar.setAdapter(ra2Var);
        bdaVar.setVerticalScrollBarEnabled(false);
        bdaVar.setClipToPadding(false);
        bdaVar.setEnabled(true);
        f8c.l(bdaVar, 21, d7c.u5, z6cVar);
        bdaVar.setOnScrollListener(new wj7(this, (byte) 26));
        bdaVar.setOnItemClickListener(new nf9(this, (byte) 11));
        this.b.addView(bdaVar, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231247);
        this.b.addView(view, eff.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        f8c.h(d7c.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = d7c.Ri;
        f8c.X(textView, i3, null);
        textView.setGravity(17);
        k3a d0 = d7c.d0(d7c.v0(null, i3, false) & 268435455, 0, -1);
        b8c g = f8c.g(i3, 15);
        textView.setBackground(d0);
        f8c.j(textView, d0, null, g, null);
        textView.setPadding(cn.M(33.0f), 0, cn.M(33.0f), 0);
        textView.setText(uo6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(cn.o());
        b6Var.addView(textView, eff.e(-2, -1, 51));
        LinearLayout j = hd9.j(context, 0);
        k3a d02 = d7c.d0(d7c.v0(null, i3, false) & 268435455, 0, -1);
        b8c g2 = f8c.g(i3, 15);
        j.setBackground(d02);
        f8c.j(j, d02, null, g2, null);
        j.setPadding(cn.M(33.0f), 0, cn.M(33.0f), 0);
        b6Var.addView(j, eff.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        k09.w(textView2, 1, 13.0f);
        f8c.X(textView2, d7c.Ui, null);
        textView2.setGravity(17);
        int M = cn.M(11.0f);
        int i4 = d7c.Ti;
        ShapeDrawable Z = d7c.Z(M, d7c.v0(null, i4, false));
        b8c M2 = f8c.M(i4);
        textView2.setBackground(Z);
        f8c.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(cn.M(23.0f));
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), cn.M(1.0f));
        TextView l = hd9.l(j, textView2, eff.t(-2, 23, 16, 0, 0, 10, 0), context);
        l.setTextSize(1, 14.0f);
        f8c.X(l, i3, null);
        l.setGravity(17);
        l.setCompoundDrawablePadding(cn.M(8.0f));
        l.setText(uo6.M0(2131745196, null).toUpperCase());
        l.setTypeface(cn.o());
        j.addView(l, eff.r(-2, -2, 16));
        f8c.h(i, z6cVar, b6Var);
        this.b.addView(b6Var, eff.e(-1, 48, 83));
        textView.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        f8c.X(textView, d7c.k7, z6cVar);
        textView.setText(uo6.M0(2131744293, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final x1b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                x1b x1bVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new gq6(pq6.f(i5), (byte) 5));
                        }
                        x1bVar.dismiss();
                        return;
                    default:
                        x1bVar.dismiss();
                        return;
                }
            }
        });
        f8c.X(l, d7c.h5, z6cVar);
        l.setText(uo6.M0(2131751964, null).toUpperCase());
        j.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final x1b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                x1b x1bVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new gq6(pq6.f(i5), (byte) 5));
                        }
                        x1bVar.dismiss();
                        return;
                    default:
                        x1bVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        ra2Var.f();
    }

    public static oq6 z0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = pq6.f(i2).M;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (oq6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        bda bdaVar = this.k1;
        if (bdaVar.getChildCount() <= 0) {
            int paddingTop = bdaVar.getPaddingTop();
            this.o1 = paddingTop;
            bdaVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = bdaVar.getChildAt(0);
        en9 en9Var = (en9) bdaVar.J(childAt);
        int top = childAt.getTop() - cn.M(8.0f);
        if (top > 0 && en9Var != null && en9Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            bdaVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.M4) {
            if (pq6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v28.e().n(this, v28.M4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = d7c.u0(d7c.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable != null && u0 != this.r1) {
                this.r1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
