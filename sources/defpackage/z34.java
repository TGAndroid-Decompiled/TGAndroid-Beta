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
public final class z34 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public x24 e;
    public final b44 f;

    public z34(b44 b44Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = b44Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(cn.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(cn.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (b44Var.A0(4)) {
            w34 w34Var = new w34(this, 4, 2131232215, uo6.M0(2131743892, null));
            int i = b44.B1;
            if (!yuc.h(b44Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                w34Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(d7c.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                w34Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(w34Var);
        }
        if (b44Var.A0(0)) {
            arrayList.add(new w34(this, 0, 2131231658, uo6.M0(2131743891, null)));
        }
        if (b44Var.A0(5)) {
            kjd kjdVar = ljd.b;
            w34[] w34VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (kjdVar == null) {
                str = "🌤";
            } else {
                str = kjdVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (kjdVar == null) {
                if (ljd.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = kjdVar.a();
            }
            sb.append(a);
            CharSequence m = s24.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (cq7.w1(b44Var.a).r4.K2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (zif.d("android.permission.ACCESS_COARSE_LOCATION") && kjdVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new do6(cn.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    w34VarArr[0] = new w34(this, spannableStringBuilder2);
                    zif.c(2131624140, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new uw1(this, w34VarArr, (byte) 18), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            w34 w34Var2 = w34VarArr[0];
            arrayList.add(w34Var2 == null ? new w34(this, spannableStringBuilder) : w34Var2);
        }
        if (b44Var.A0(6)) {
            arrayList.add(new w34(this, 6, 2131231196, uo6.M0(2131743893, null)));
        }
        if (b44Var.A0(1)) {
            arrayList.add(new w34(this, 1, 2131231197, uo6.M0(2131743894, null)));
        }
        if (b44Var.A0(2)) {
            arrayList.add(new w34(this, 2, 2131231152, uo6.M0(2131743890, null)));
        }
        if (b44Var.A0(3)) {
            arrayList.add(new y34(this));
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
                rk4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            v34 v34Var = (v34) obj;
            int i4 = v34Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + cn.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + v34Var.h.f(false, v34Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            v34 v34Var2 = (v34) obj2;
            v34Var2.a(canvas, bs1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[v34Var2.e - 1], 2.0f, getPaddingLeft()) + v34Var2.d, hd9.x(48.0f, v34Var2.e - 1, cn.M(12.0f)));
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
            ((v34) obj).b(true);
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
            ((v34) obj).b(false);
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
            v34 v34Var = (v34) obj;
            v34Var.d = f;
            float M = v34Var.b + cn.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                v34Var.d = 0.0f;
                f = v34Var.b + cn.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            v34Var.e = i4;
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
            v34 v34Var2 = (v34) obj2;
            int i6 = v34Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + cn.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + v34Var2.b;
        }
        setMeasuredDimension(size, hd9.x(12.0f, i4 - 1, hd9.x(36.0f, i4, cn.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v34 v34Var;
        x24 x24Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v34Var = (v34) obj;
                if (v34Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                v34Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            v34 v34Var2 = (v34) obj2;
            if (v34Var2 != v34Var) {
                v34Var2.g.c(false);
            }
        }
        if (v34Var != null) {
            t71 t71Var = v34Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            t71Var.c(z);
        }
        if (motionEvent.getAction() == 1 && v34Var != null && (x24Var = this.e) != null) {
            byte b = v34Var.a;
            b44 b44Var = x24Var.b;
            int i3 = b44.B1;
            b44Var.D0(b);
        }
        if (v34Var == null) {
            return false;
        }
        return true;
    }
}
