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
public final class yz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public wy3 e;
    public final a04 f;

    public yz3(a04 a04Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = a04Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(bm.q1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(bm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        setPadding(0, 0, 0, 0);
        if (a04Var.z0(4)) {
            vz3 vz3Var = new vz3(this, 4, 2131232210, hi6.M0(2131743999, null));
            int i = a04.y1;
            if (!dlc.h(a04Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232253).mutate();
                vz3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(cyb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                vz3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(vz3Var);
        }
        if (a04Var.z0(0)) {
            arrayList.add(new vz3(this, 0, 2131231655, hi6.M0(2131743998, null)));
        }
        if (a04Var.z0(5)) {
            u7d u7dVar = v7d.b;
            vz3[] vz3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (u7dVar == null) {
                str = "🌤";
            } else {
                str = u7dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (u7dVar == null) {
                if (v7d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = u7dVar.a();
            }
            sb.append(a);
            CharSequence m = qy3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (lj7.s1(a04Var.a).n4.E2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (x6f.d("android.permission.ACCESS_COARSE_LOCATION") && u7dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new qh6(bm.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    vz3VarArr[0] = new vz3(this, spannableStringBuilder2);
                    x6f.c(2131624123, 2131746944, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new ux1(this, vz3VarArr, (byte) 16), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            vz3 vz3Var2 = vz3VarArr[0];
            arrayList.add(vz3Var2 == null ? new vz3(this, spannableStringBuilder) : vz3Var2);
        }
        if (a04Var.z0(6)) {
            arrayList.add(new vz3(this, 6, 2131231193, hi6.M0(2131744000, null)));
        }
        if (a04Var.z0(1)) {
            arrayList.add(new vz3(this, 1, 2131231194, hi6.M0(2131744001, null)));
        }
        if (a04Var.z0(2)) {
            arrayList.add(new vz3(this, 2, 2131231151, hi6.M0(2131743997, null)));
        }
        if (a04Var.z0(3)) {
            arrayList.add(new xz3(this));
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
                bg4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            uz3 uz3Var = (uz3) obj;
            int i4 = uz3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + uz3Var.h.e(false, uz3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            uz3 uz3Var2 = (uz3) obj2;
            uz3Var2.a(canvas, ds1.y((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[uz3Var2.e - 1], 2.0f, getPaddingLeft()) + uz3Var2.d, ps9.x(48.0f, uz3Var2.e - 1, bm.M(12.0f)));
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
            ((uz3) obj).b(true);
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
            ((uz3) obj).b(false);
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
            uz3 uz3Var = (uz3) obj;
            uz3Var.d = f;
            float M = uz3Var.b + bm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                uz3Var.d = 0.0f;
                f = uz3Var.b + bm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            uz3Var.e = i4;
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
            uz3 uz3Var2 = (uz3) obj2;
            int i6 = uz3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + uz3Var2.b;
        }
        setMeasuredDimension(size, ps9.x(12.0f, i4 - 1, ps9.x(36.0f, i4, bm.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uz3 uz3Var;
        wy3 wy3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uz3Var = (uz3) obj;
                if (uz3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                uz3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            uz3 uz3Var2 = (uz3) obj2;
            if (uz3Var2 != uz3Var) {
                uz3Var2.g.c(false);
            }
        }
        if (uz3Var != null) {
            e61 e61Var = uz3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            e61Var.c(z);
        }
        if (motionEvent.getAction() == 1 && uz3Var != null && (wy3Var = this.e) != null) {
            byte b = uz3Var.a;
            a04 a04Var = wy3Var.b;
            int i3 = a04.y1;
            a04Var.C0(b);
        }
        if (uz3Var == null) {
            return false;
        }
        return true;
    }
}
