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
public final class xka extends LinearLayout implements zxb {
    public final cyb a;
    public final ad0 b;
    public final mf0 c;
    public final yva d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public xka(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        setOrientation(0);
        this.b = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        yva yvaVar = new yva(context);
        this.d = yvaVar;
        yvaVar.setTextSize(15);
        yvaVar.setTypeface(bm.o());
        izb.W(yvaVar, gyb.A6, cybVar);
        this.h = new om(bm.M(24.0f), 7, yvaVar, false);
        this.n = new om(bm.M(24.0f), 7, yvaVar, false);
        yvaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        izb.X(textView, gyb.Bi, cybVar);
        int M = bm.M(10.0f);
        int i = gyb.xi;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i, cybVar));
        ezb M2 = izb.M(i);
        textView.setBackground(Y);
        izb.j(textView, Y, M2, null, cybVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232069);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(imageView, gyb.g6, cybVar, PorterDuff.Mode.SRC_IN);
        if (ki6.a0) {
            yvaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, l3f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, l3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(yvaVar, l3f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(mf0Var, l3f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        yvaVar.setGravity(19);
        addView(mf0Var, l3f.t(28, 28, 19, 18, 0, 18, 0));
        addView(yvaVar, l3f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, l3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, l3f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xka.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = gyb.A6;
        cyb cybVar = this.a;
        int u0 = gyb.u0(i, cybVar);
        yva yvaVar = this.d;
        yvaVar.setTextColor(u0);
        TextView textView = this.e;
        gyb.A1(gyb.u0(gyb.xi, cybVar), textView.getBackground());
        textView.invalidate();
        int u02 = gyb.u0(gyb.g6, cybVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = gyb.ii;
        this.n.k(Integer.valueOf(gyb.u0(i3, cybVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(gyb.u0(i3, cybVar)));
                yvaVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
