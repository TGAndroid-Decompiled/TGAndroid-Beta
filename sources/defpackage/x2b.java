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
public final class x2b extends i01 implements f38 {
    public final bea k1;
    public final ta2 l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final w2b q1;
    public int r1;

    public x2b(Context context, w2b w2bVar, h8c h8cVar) {
        super(1, h8cVar, context, false);
        j38.e().b(this, j38.M4);
        this.q1 = w2bVar;
        E();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        int i = l8c.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(l8c.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        if6 if6Var = new if6((byte) 24, context, this);
        this.b = if6Var;
        if6Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        bea beaVar = new bea((byte) 4, context, this);
        this.k1 = beaVar;
        getContext();
        beaVar.setLayoutManager(new di6(1, false));
        ta2 ta2Var = new ta2(this, context, (byte) 14);
        this.l1 = ta2Var;
        beaVar.setAdapter(ta2Var);
        beaVar.setVerticalScrollBarEnabled(false);
        beaVar.setClipToPadding(false);
        beaVar.setEnabled(true);
        n9c.l(beaVar, 21, l8c.u5, h8cVar);
        beaVar.setOnScrollListener(new lk7(this, (byte) 26));
        beaVar.setOnItemClickListener(new ng9(this, (byte) 11));
        this.b.addView(beaVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231247);
        this.b.addView(view, mgf.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        n9c.h(l8c.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = l8c.Ri;
        n9c.X(textView, i3, null);
        textView.setGravity(17);
        l4a d0 = l8c.d0(l8c.v0(null, i3, false) & 268435455, 0, -1);
        j9c g = n9c.g(i3, 15);
        textView.setBackground(d0);
        n9c.j(textView, d0, null, g, null);
        textView.setPadding(cn.M(33.0f), 0, cn.M(33.0f), 0);
        textView.setText(xo6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(cn.o());
        b6Var.addView(textView, mgf.e(-2, -1, 51));
        LinearLayout j = dg9.j(context, 0);
        l4a d02 = l8c.d0(l8c.v0(null, i3, false) & 268435455, 0, -1);
        j9c g2 = n9c.g(i3, 15);
        j.setBackground(d02);
        n9c.j(j, d02, null, g2, null);
        j.setPadding(cn.M(33.0f), 0, cn.M(33.0f), 0);
        b6Var.addView(j, mgf.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        j19.w(textView2, 1, 13.0f);
        n9c.X(textView2, l8c.Ui, null);
        textView2.setGravity(17);
        int M = cn.M(11.0f);
        int i4 = l8c.Ti;
        ShapeDrawable Z = l8c.Z(M, l8c.v0(null, i4, false));
        j9c M2 = n9c.M(i4);
        textView2.setBackground(Z);
        n9c.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(cn.M(23.0f));
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), cn.M(1.0f));
        TextView l = dg9.l(j, textView2, mgf.t(-2, 23, 16, 0, 0, 10, 0), context);
        l.setTextSize(1, 14.0f);
        n9c.X(l, i3, null);
        l.setGravity(17);
        l.setCompoundDrawablePadding(cn.M(8.0f));
        l.setText(xo6.M0(2131745193, null).toUpperCase());
        l.setTypeface(cn.o());
        j.addView(l, mgf.r(-2, -2, 16));
        n9c.h(i, h8cVar, b6Var);
        this.b.addView(b6Var, mgf.e(-1, 48, 83));
        textView.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        n9c.X(textView, l8c.k7, h8cVar);
        textView.setText(xo6.M0(2131744290, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final x2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                x2b x2bVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new jq6(sq6.f(i5), (byte) 5));
                        }
                        x2bVar.dismiss();
                        return;
                    default:
                        x2bVar.dismiss();
                        return;
                }
            }
        });
        n9c.X(l, l8c.h5, h8cVar);
        l.setText(xo6.M0(2131751964, null).toUpperCase());
        j.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final x2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                x2b x2bVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new jq6(sq6.f(i5), (byte) 5));
                        }
                        x2bVar.dismiss();
                        return;
                    default:
                        x2bVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        ta2Var.f();
    }

    public static rq6 z0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = sq6.f(i2).M;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (rq6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        bea beaVar = this.k1;
        if (beaVar.getChildCount() <= 0) {
            int paddingTop = beaVar.getPaddingTop();
            this.o1 = paddingTop;
            beaVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = beaVar.getChildAt(0);
        eo9 eo9Var = (eo9) beaVar.J(childAt);
        int top = childAt.getTop() - cn.M(8.0f);
        if (top > 0 && eo9Var != null && eo9Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            beaVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.M4) {
            if (sq6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        j38.e().n(this, j38.M4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = l8c.u0(l8c.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable != null && u0 != this.r1) {
                this.r1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
