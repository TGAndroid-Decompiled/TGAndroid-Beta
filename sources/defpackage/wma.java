package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class wma extends LinearLayout implements h0c {
    public final k0c a;
    public final ad0 b;
    public final mf0 c;
    public final xxa d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public wma(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        setOrientation(0);
        this.b = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        xxa xxaVar = new xxa(context);
        this.d = xxaVar;
        xxaVar.setTextSize(15);
        xxaVar.setTypeface(bm.o());
        r1c.W(xxaVar, p0c.A6, k0cVar);
        this.h = new om(bm.M(24.0f), 7, xxaVar, false);
        this.n = new om(bm.M(24.0f), 7, xxaVar, false);
        xxaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        r1c.X(textView, p0c.Bi, k0cVar);
        int M = bm.M(10.0f);
        int i = p0c.xi;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i, k0cVar));
        n1c M2 = r1c.M(i);
        textView.setBackground(Z);
        r1c.j(textView, Z, M2, null, k0cVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232073);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.g6, k0cVar, PorterDuff.Mode.SRC_IN);
        if (wi6.a0) {
            xxaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, o6f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, o6f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(xxaVar, o6f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(mf0Var, o6f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        xxaVar.setGravity(19);
        addView(mf0Var, o6f.t(28, 28, 19, 18, 0, 18, 0));
        addView(xxaVar, o6f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, o6f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, o6f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wma.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        int u0 = p0c.u0(i, k0cVar);
        xxa xxaVar = this.d;
        xxaVar.setTextColor(u0);
        TextView textView = this.e;
        p0c.A1(p0c.u0(p0c.xi, k0cVar), textView.getBackground());
        textView.invalidate();
        int u02 = p0c.u0(p0c.g6, k0cVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = p0c.ii;
        this.n.k(Integer.valueOf(p0c.u0(i3, k0cVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(p0c.u0(i3, k0cVar)));
                xxaVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
