package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class w34 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public u24 e;
    public final y34 f;

    public w34(y34 y34Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = y34Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(an.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(an.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (y34Var.A0(4)) {
            t34 t34Var = new t34(this, 4, 2131232215, qo6.M0(2131743892, null));
            int i = y34.B1;
            if (!mfe.h(y34Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                t34Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(ord.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                t34Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(t34Var);
        }
        if (y34Var.A0(0)) {
            arrayList.add(new t34(this, 0, 2131231658, qo6.M0(2131743891, null)));
        }
        if (y34Var.A0(5)) {
            a4f a4fVar = b4f.b;
            t34[] t34VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (a4fVar == null) {
                str = "🌤";
            } else {
                str = a4fVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (a4fVar == null) {
                if (b4f.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = a4fVar.a();
            }
            sb.append(a);
            CharSequence m = p24.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (kq7.w1(y34Var.a).r4.M2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (o3h.d("android.permission.ACCESS_COARSE_LOCATION") && a4fVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new zn6(an.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    t34VarArr[0] = new t34(this, spannableStringBuilder2);
                    o3h.c(2131624140, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new pw1(this, t34VarArr, (byte) 18), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            t34 t34Var2 = t34VarArr[0];
            arrayList.add(t34Var2 == null ? new t34(this, spannableStringBuilder) : t34Var2);
        }
        if (y34Var.A0(6)) {
            arrayList.add(new t34(this, 6, 2131231196, qo6.M0(2131743893, null)));
        }
        if (y34Var.A0(1)) {
            arrayList.add(new t34(this, 1, 2131231197, qo6.M0(2131743894, null)));
        }
        if (y34Var.A0(2)) {
            arrayList.add(new t34(this, 2, 2131231152, qo6.M0(2131743890, null)));
        }
        if (y34Var.A0(3)) {
            arrayList.add(new v34(this));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                float[] fArr = this.d;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = 0.0f;
                i2++;
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            s34 s34Var = (s34) obj;
            int i4 = s34Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + an.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + s34Var.h.f(false, s34Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            s34 s34Var2 = (s34) obj2;
            s34Var2.a(canvas, xr1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[s34Var2.e - 1], 2.0f, getPaddingLeft()) + s34Var2.d, de9.x(48.0f, s34Var2.e - 1, an.M(12.0f)));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s34) obj).b(true);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s34) obj).b(false);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        ArrayList arrayList = this.c;
        int size2 = arrayList.size();
        int i3 = 0;
        int i4 = 1;
        float f = 0.0f;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            s34 s34Var = (s34) obj;
            s34Var.d = f;
            float M = s34Var.b + an.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                s34Var.d = 0.0f;
                f = s34Var.b + an.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            s34Var.e = i4;
        }
        float[] fArr = this.d;
        if (fArr != null && fArr.length == i4) {
            Arrays.fill(fArr, 0.0f);
        } else {
            this.d = new float[i4];
        }
        int size3 = arrayList.size();
        while (i3 < size3) {
            Object obj2 = arrayList.get(i3);
            i3++;
            s34 s34Var2 = (s34) obj2;
            int i6 = s34Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + an.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + s34Var2.b;
        }
        setMeasuredDimension(size, de9.x(12.0f, i4 - 1, de9.x(36.0f, i4, an.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s34 s34Var;
        u24 u24Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                s34Var = (s34) obj;
                if (s34Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                s34Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            s34 s34Var2 = (s34) obj2;
            if (s34Var2 != s34Var) {
                s34Var2.g.c(false);
            }
        }
        if (s34Var != null) {
            p71 p71Var = s34Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            p71Var.c(z);
        }
        if (motionEvent.getAction() == 1 && s34Var != null && (u24Var = this.e) != null) {
            byte b = s34Var.a;
            y34 y34Var = u24Var.b;
            int i3 = y34.B1;
            y34Var.D0(b);
        }
        if (s34Var == null) {
            return false;
        }
        return true;
    }
}
