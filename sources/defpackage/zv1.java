package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zv1 extends LinearLayout {
    public final ule a;
    public final qq b;
    public final qq c;
    public Boolean d;
    public boolean e;
    public float f;

    public zv1(kn0 kn0Var, ur1 ur1Var, ule uleVar, Context context) {
        super(context);
        qq qqVar = new qq(this);
        this.b = qqVar;
        qq qqVar2 = new qq(this);
        this.c = qqVar2;
        this.a = uleVar;
        bw1 c = bw1.c(kn0Var, ur1Var, uleVar, context);
        qqVar.a = c;
        c.setOnClickListener(new z20((byte) 1));
        u0i.b((bw1) qqVar.a, 0.065f, 2.0f);
        bw1 c2 = bw1.c(kn0Var, ur1Var, uleVar, context);
        qqVar2.a = c2;
        c2.setOnClickListener(new z20((byte) 1));
        u0i.b((bw1) qqVar2.a, 0.065f, 2.0f);
        a(qqVar, fj6.M0(2131745792, null), 2131231520, false);
        a(qqVar2, fj6.M0(2131750505, null), 2131231512, true);
        setOrientation(0);
        setClipChildren(false);
        addView((bw1) qqVar.a, euh.m(1.0f, 0, 56, 1, -1, 0));
        addView((bw1) qqVar2.a, euh.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(qq qqVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(nm.M(6.0f));
        textView.setTypeface(nm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        qqVar.b = textView;
        qqVar.c = mutate;
        b(qqVar);
        ((bw1) qqVar.a).addView(textView, euh.e(-2, -2, 17));
    }

    public final void b(qq qqVar) {
        int i;
        int i2;
        ule uleVar = this.a;
        boolean h1 = yle.h1(uleVar);
        if (h1) {
            i = yle.A6;
        } else {
            i = yle.Gl;
        }
        int u0 = yle.u0(i, uleVar);
        if (h1) {
            i2 = yle.A6;
        } else {
            i2 = yle.Fl;
        }
        int u02 = yle.u0(i2, uleVar);
        ((TextView) qqVar.b).setTextColor(u0);
        ((Drawable) qqVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(qq qqVar) {
        int i;
        float f = this.f * ((fo0) qqVar.d).e;
        float f2 = (1.0f - f) * (-nm.M(54.0f));
        float interpolation = (1.0f - hp.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (qqVar == this.b) {
            interpolation *= -1.0f;
        }
        ((bw1) qqVar.a).setTranslationX(interpolation);
        ((bw1) qqVar.a).setTranslationY(f2);
        ((bw1) qqVar.a).setAlpha(f);
        bw1 bw1Var = (bw1) qqVar.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        bw1Var.setVisibility(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean o;
        ule uleVar = this.a;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        Boolean bool = this.d;
        if (bool == null || o != bool.booleanValue() || yle.h1(uleVar) != this.e) {
            this.e = yle.h1(uleVar);
            this.d = Boolean.valueOf(o);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (bw1) this.c.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((bw1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((bw1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
