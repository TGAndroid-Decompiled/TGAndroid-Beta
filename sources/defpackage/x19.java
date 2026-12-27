package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class x19 extends FrameLayout {
    public final i5b a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public s29 f;
    public nn h;
    public Drawable n;

    public x19(Context context, krd krdVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(15);
        qsd.W(i5bVar, ord.A6, krdVar);
        linearLayout.addView(i5bVar, tzg.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.s6, krdVar);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout.addView(textView, tzg.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, tzg.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, tzg.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        qsd.s(imageView2, ord.G6, krdVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(s29 s29Var, boolean z) {
        long longValue;
        boolean p = mfe.h(mfe.w0).p();
        ImageView imageView = this.d;
        if (p && s29Var.a == 12 && s29Var.b == 2131231156) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new nn(an.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = zfe.i(mfe.h(mfe.w0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            nn nnVar = this.h;
            if (nnVar != null) {
                nnVar.b();
                this.h = null;
            }
        }
        this.f = s29Var;
        this.a.l(s29Var.c, false);
        this.b.setText(s29Var.d);
        this.c.setImageResource(s29Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new nn(an.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232325).mutate();
                this.n = mutate;
                qsd.x(this, mutate, ord.p6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - an.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - an.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(ord.v0(null, ord.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(an.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), ord.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        nn nnVar = this.h;
        if (nnVar != null) {
            nnVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        nn nnVar = this.h;
        if (nnVar != null) {
            nnVar.b();
        }
        super.onDetachedFromWindow();
    }
}
