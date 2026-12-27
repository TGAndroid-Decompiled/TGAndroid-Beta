package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.RadioButton;
public abstract class zh0 extends FrameLayout {
    public final krd a;
    public final je0 b;
    public final vg0 c;
    public final xh0 d;
    public final i5b e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public zh0(Context context, krd krdVar) {
        super(context);
        int i;
        je0 je0Var = new je0((krd) null);
        this.b = je0Var;
        this.h = new Paint(1);
        this.a = krdVar;
        View view = new View(context);
        this.r = view;
        addView(view, tzg.o(-1, -1));
        qsd.h(ord.b5, krdVar, view);
        je0Var.r = an.M(40.0f);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var);
        xh0 xh0Var = new xh0(context, (byte) 0);
        this.d = xh0Var;
        e38.i(xh0Var);
        e38.i(vg0Var);
        xh0Var.setTextSize(16);
        int i2 = ord.d5;
        qsd.W(xh0Var, i2, krdVar);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xh0Var.setGravity(i);
        addView(xh0Var);
        i5b i5bVar = new i5b(context);
        this.e = i5bVar;
        i5bVar.setTextSize(14);
        qsd.W(i5bVar, i2, krdVar);
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        addView(i5bVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(an.M(20.0f));
        qsd.O(radioButton, ord.d7, ord.y5, krdVar);
        addView(radioButton);
        d();
        if (!b()) {
            radioButton.setVisibility(8);
        }
    }

    public int a() {
        return 0;
    }

    public boolean b() {
        return false;
    }

    public void c(boolean z, boolean z2) {
        RadioButton radioButton = this.f;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, true);
        }
    }

    public void d() {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        int i6;
        int i7 = 3;
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        int i8 = i | 16;
        if (b()) {
            f = 53.0f;
        } else {
            f = 16.0f;
        }
        if (b()) {
            f2 = 53.0f;
        } else {
            f2 = 16.0f;
        }
        this.c.setLayoutParams(tzg.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = qo6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i9 = i2 | 16;
        int i10 = 70;
        if (z) {
            f3 = 20.0f;
        } else {
            if (b()) {
                i3 = 105;
            } else {
                i3 = 70;
            }
            f3 = i3;
        }
        if (qo6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(tzg.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = qo6.a0;
        if (z2) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i11 = i4 | 16;
        if (z2) {
            f5 = 20.0f;
        } else {
            if (b()) {
                i5 = 105;
            } else {
                i5 = 70;
            }
            f5 = i5;
        }
        if (qo6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(tzg.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = qo6.a0;
        if (z3) {
            i7 = 5;
        }
        int i12 = i7 | 16;
        if (z3) {
            f7 = 15.0f;
        } else {
            f7 = 20.0f;
        }
        if (z3) {
            f8 = 20.0f;
        } else {
            f8 = 15.0f;
        }
        this.f.setLayoutParams(tzg.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = ord.u0(ord.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            if (b()) {
                i = 105;
            } else {
                i = 70;
            }
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (qo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - an.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(an.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230879);
        hr2 hr2Var = new hr2(2, drawable);
        drawable.setBounds(0, an.M(1.0f), an.M(11.0f), an.M(12.0f));
        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(getFullHeight()), 1073741824));
    }

    public void setCellBackgroundVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.r.setVisibility(i);
    }

    public void setDivider(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        i5b i5bVar = this.e;
        xh0 xh0Var = this.d;
        if (isEmpty) {
            xh0Var.setTranslationY(0.0f);
            i5bVar.setVisibility(8);
        } else {
            xh0Var.setTranslationY(an.M(-9.0f));
            i5bVar.setTranslationY(an.M(12.0f));
            i5bVar.l(charSequence, false);
            i5bVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (qo6.a0) {
                xh0Var.setTranslationX(an.M(40.0f));
                i5bVar.setTranslationX(an.M(40.0f));
                return;
            }
            xh0Var.setTranslationX(an.M(-40.0f));
            i5bVar.setTranslationX(an.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        qsd.W(this.e, i, this.a);
    }
}
