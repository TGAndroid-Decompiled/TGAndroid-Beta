package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class y3f extends qb9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final a4f r;

    public y3f(a4f a4fVar) {
        this.r = a4fVar;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.b() >= this.f && rc9Var.b() < this.h) {
            return true;
        }
        return false;
    }

    public final void E() {
        this.e = -1;
        this.f = -1;
        this.h = -1;
        this.n = -1;
        this.c = 2;
        this.d = true;
        ArrayList arrayList = this.r.f;
        if (!arrayList.isEmpty()) {
            int i = this.c;
            int i2 = i + 1;
            this.e = i;
            int i3 = i + 2;
            this.c = i3;
            this.f = i2;
            int size = (arrayList.size() - 1) + i3;
            this.h = size;
            this.c = size + 1;
            this.n = size;
        }
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == this.d) {
            return 2;
        }
        if (i == this.e) {
            return 3;
        }
        if (i == this.n) {
            return 5;
        }
        return 4;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        View view = rc9Var.a;
        int i2 = this.e;
        a4f a4fVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(a4fVar.I);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            tg5 tg5Var = (tg5) view;
            iqb iqbVar = (iqb) a4fVar.f.get(i - this.f);
            String str = (String) a4fVar.h.get(i - this.f);
            String str2 = iqbVar.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            tg5Var.e(iqbVar, str2, str, z);
            tg5Var.c(a4fVar.x.contains(Long.valueOf(iqbVar.id)), false);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        String M0;
        tg5 tg5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        tg5Var = new tg5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        tg5Var = new b44(viewGroup.getContext(), pm.M(12.0f));
                    }
                } else {
                    xi5 xi5Var = new xi5(viewGroup.getContext(), ave.F6, 21, 8, false, null);
                    xi5Var.setHeight(54);
                    xi5Var.setText(rf6.M0(2131748852, null));
                    tg5Var = xi5Var;
                }
            } else {
                View igaVar = new iga(viewGroup.getContext(), (dd8) null);
                Drawable Y0 = ave.Y0(viewGroup.getContext(), 2131231238, ave.V6);
                int i2 = ave.U6;
                ColorDrawable colorDrawable = new ColorDrawable(ave.v0(null, i2, false));
                in2 in2Var = new in2(colorDrawable, Y0);
                in2Var.x = true;
                igaVar.setBackground(in2Var);
                bwe.x(igaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                tg5Var = igaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = ave.g9;
            bwe.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            of4.x(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, g2i.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            bwe.X(textView2, ave.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, g2i.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(pm.M(12.0f));
            textPaint.setTypeface(pm.o());
            b10 b10Var = new b10(context, new Paint(1), textPaint);
            b10Var.setWillNotDraw(false);
            b10Var.addView(imageView, g2i.e(-2, -2, 1));
            frameLayout.addView(b10Var, g2i.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(rf6.M0(2131743452, null));
            imageView.setImageResource(2131231243);
            a4f a4fVar = this.r;
            a4fVar.y = frameLayout;
            int i4 = a4fVar.K;
            if (i4 == 0) {
                M0 = rf6.M0(2131743449, null);
            } else if (i4 == 1) {
                M0 = rf6.M0(2131743450, null);
            } else {
                M0 = rf6.M0(2131743451, null);
            }
            a4fVar.y.setMessageText(M0);
            dc9 dc9Var = new dc9(-1, -2);
            ((ViewGroup.MarginLayoutParams) dc9Var).bottomMargin = pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) dc9Var).topMargin = pm.M(23.0f);
            a4fVar.y.setLayoutParams(dc9Var);
            tg5Var = frameLayout;
        }
        return new rc9(tg5Var);
    }
}
