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
    public final wie a;
    public final qq b;
    public final qq c;
    public Boolean d;
    public boolean e;
    public float f;

    public zv1(kn0 kn0Var, sr1 sr1Var, wie wieVar, Context context) {
        super(context);
        qq qqVar = new qq(this);
        this.b = qqVar;
        qq qqVar2 = new qq(this);
        this.c = qqVar2;
        this.a = wieVar;
        bw1 c = bw1.c(kn0Var, sr1Var, wieVar, context);
        qqVar.a = c;
        c.setOnClickListener(new z20((byte) 1));
        cxh.b((bw1) qqVar.a, 0.065f, 2.0f);
        bw1 c2 = bw1.c(kn0Var, sr1Var, wieVar, context);
        qqVar2.a = c2;
        c2.setOnClickListener(new z20((byte) 1));
        cxh.b((bw1) qqVar2.a, 0.065f, 2.0f);
        a(qqVar, ki6.M0(2131745825, null), 2131231520, false);
        a(qqVar2, ki6.M0(2131750505, null), 2131231512, true);
        setOrientation(0);
        setClipChildren(false);
        addView((bw1) qqVar.a, nqh.m(1.0f, 0, 56, 1, -1, 0));
        addView((bw1) qqVar2.a, nqh.m(1.0f, 0, 56, -1, 1, 0));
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
        ((bw1) qqVar.a).addView(textView, nqh.e(-2, -2, 17));
    }

    public final void b(qq qqVar) {
        int i;
        int i2;
        wie wieVar = this.a;
        boolean h1 = aje.h1(wieVar);
        if (h1) {
            i = aje.A6;
        } else {
            i = aje.Gl;
        }
        int u0 = aje.u0(i, wieVar);
        if (h1) {
            i2 = aje.A6;
        } else {
            i2 = aje.Fl;
        }
        int u02 = aje.u0(i2, wieVar);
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
        wie wieVar = this.a;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        Boolean bool = this.d;
        if (bool == null || o != bool.booleanValue() || aje.h1(wieVar) != this.e) {
            this.e = aje.h1(wieVar);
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
