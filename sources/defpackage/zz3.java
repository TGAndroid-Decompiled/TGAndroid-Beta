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
public final class zz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public xy3 e;
    public final b04 f;

    public zz3(b04 b04Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = b04Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(bm.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(bm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (b04Var.A0(4)) {
            wz3 wz3Var = new wz3(this, 4, 2131232214, wi6.M0(2131743920, null));
            int i = b04.y1;
            if (!znc.h(b04Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232257).mutate();
                wz3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(p0c.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                wz3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(wz3Var);
        }
        if (b04Var.A0(0)) {
            arrayList.add(new wz3(this, 0, 2131231657, wi6.M0(2131743919, null)));
        }
        if (b04Var.A0(5)) {
            fbd fbdVar = gbd.b;
            wz3[] wz3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (fbdVar == null) {
                str = "🌤";
            } else {
                str = fbdVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (fbdVar == null) {
                if (gbd.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = fbdVar.a();
            }
            sb.append(a);
            CharSequence m = sy3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (pk7.u1(b04Var.a).n4.K2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (iaf.d("android.permission.ACCESS_COARSE_LOCATION") && fbdVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new fi6(bm.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    wz3VarArr[0] = new wz3(this, spannableStringBuilder2);
                    iaf.c(2131624124, 2131746895, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new nx1(this, wz3VarArr, (byte) 17), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            wz3 wz3Var2 = wz3VarArr[0];
            arrayList.add(wz3Var2 == null ? new wz3(this, spannableStringBuilder) : wz3Var2);
        }
        if (b04Var.A0(6)) {
            arrayList.add(new wz3(this, 6, 2131231195, wi6.M0(2131743921, null)));
        }
        if (b04Var.A0(1)) {
            arrayList.add(new wz3(this, 1, 2131231196, wi6.M0(2131743922, null)));
        }
        if (b04Var.A0(2)) {
            arrayList.add(new wz3(this, 2, 2131231151, wi6.M0(2131743918, null)));
        }
        if (b04Var.A0(3)) {
            arrayList.add(new yz3(this));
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
                zf4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            vz3 vz3Var = (vz3) obj;
            int i4 = vz3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + vz3Var.h.f(false, vz3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            vz3 vz3Var2 = (vz3) obj2;
            vz3Var2.a(canvas, xr1.y((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[vz3Var2.e - 1], 2.0f, getPaddingLeft()) + vz3Var2.d, nu9.y(48.0f, vz3Var2.e - 1, bm.M(12.0f)));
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
            ((vz3) obj).b(true);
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
            ((vz3) obj).b(false);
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
            vz3 vz3Var = (vz3) obj;
            vz3Var.d = f;
            float M = vz3Var.b + bm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                vz3Var.d = 0.0f;
                f = vz3Var.b + bm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            vz3Var.e = i4;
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
            vz3 vz3Var2 = (vz3) obj2;
            int i6 = vz3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + vz3Var2.b;
        }
        setMeasuredDimension(size, nu9.y(12.0f, i4 - 1, nu9.y(36.0f, i4, bm.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vz3 vz3Var;
        xy3 xy3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vz3Var = (vz3) obj;
                if (vz3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                vz3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            vz3 vz3Var2 = (vz3) obj2;
            if (vz3Var2 != vz3Var) {
                vz3Var2.g.c(false);
            }
        }
        if (vz3Var != null) {
            b61 b61Var = vz3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            b61Var.c(z);
        }
        if (motionEvent.getAction() == 1 && vz3Var != null && (xy3Var = this.e) != null) {
            byte b = vz3Var.a;
            b04 b04Var = xy3Var.b;
            int i3 = b04.y1;
            b04Var.D0(b);
        }
        if (vz3Var == null) {
            return false;
        }
        return true;
    }
}
