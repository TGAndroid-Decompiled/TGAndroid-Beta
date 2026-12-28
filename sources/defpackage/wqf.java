package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class wqf extends FrameLayout {
    public final wie a;
    public final FrameLayout b;
    public final sd0 c;
    public final cg0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final vqf h;
    public final ImageView n;
    public qzc r;
    public String s;

    public wqf(wie wieVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new sd0((wie) null);
        this.a = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, nqh.c(-1.0f, -1));
        int i = aje.U6;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(i, wieVar);
        int i2 = aje.c6;
        wu9 X = aje.X(u0, aje.s(u02, aje.u0(i2, wieVar)), nm.M(32.0f), nm.M(32.0f));
        yje M = cke.M(i);
        yje p = cke.p(i, i2);
        frameLayout.setBackground(X);
        cke.j(frameLayout, X, M, p, wieVar);
        cxh.b(this, 0.02f, 1.2f);
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        frameLayout.addView(cg0Var, nqh.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.A6, wieVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(nm.o());
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        vqf vqfVar = new vqf(this, context);
        this.h = vqfVar;
        frameLayout.addView(vqfVar, nqh.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232043);
        cke.s(imageView, aje.x6, wieVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, nqh.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new th(this, wieVar, runnable, runnable2, (byte) 21));
    }

    public final void a(qzc qzcVar, String str) {
        long j;
        boolean z;
        qzc qzcVar2 = this.r;
        long j2 = 0;
        if (qzcVar2 == null) {
            j = 0;
        } else {
            j = qzcVar2.id;
        }
        if (qzcVar != null) {
            j2 = qzcVar.id;
        }
        if (j != j2) {
            z = true;
        } else {
            z = false;
        }
        this.r = qzcVar;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        qzc qzcVar3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        vqf vqfVar = this.h;
        cg0 cg0Var = this.d;
        if (qzcVar3 != null) {
            setClickable(true);
            setVisibility(0);
            qzc qzcVar4 = this.r;
            sd0 sd0Var = this.c;
            sd0Var.p(qzcVar4);
            cg0Var.g(this.r, sd0Var);
            textView.setText(n6f.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                vqfVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            vqfVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable I = aje.I(nm.M(34.0f), -1);
                this.e = I;
                cke.x(cg0Var, I, aje.xi, this.a, PorterDuff.Mode.SRC_IN);
            }
            cg0Var.setImageDrawable(new vo2(this.e, getContext().getResources().getDrawable(2131231842).mutate()));
            textView.setText(ki6.M0(2131742541, null));
            vqfVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            vqfVar.c(null, true);
        }
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout = this.b;
        int round = Math.round((getMeasuredHeight() - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vqf vqfVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vqfVar.getLayoutParams();
        int ceil = ((int) Math.ceil(vqfVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
