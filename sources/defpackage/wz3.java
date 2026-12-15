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
public final class wz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public uy3 e;
    public final yz3 f;

    public wz3(yz3 yz3Var, Context context) {
        super(context);
        String str;
        String a;
        this.f = yz3Var;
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
        if (yz3Var.z0(4)) {
            tz3 tz3Var = new tz3(this, 4, 2131232210, fi6.M0(2131743999, null));
            int i = yz3.y1;
            if (!wkc.h(yz3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(2131232253).mutate();
                tz3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(vxb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                tz3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(tz3Var);
        }
        if (yz3Var.z0(0)) {
            arrayList.add(new tz3(this, 0, 2131231655, fi6.M0(2131743998, null)));
        }
        if (yz3Var.z0(5)) {
            k7d k7dVar = l7d.b;
            tz3[] tz3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            if (k7dVar == null) {
                str = "🌤";
            } else {
                str = k7dVar.c;
            }
            sb.append(str);
            sb.append(" ");
            if (k7dVar == null) {
                if (l7d.a()) {
                    a = "24°C";
                } else {
                    a = "72°F";
                }
            } else {
                a = k7dVar.a();
            }
            sb.append(a);
            CharSequence m = oy3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            SpannableStringBuilder spannableStringBuilder = m;
            if (ij7.s1(yz3Var.a).n4.E2.f) {
                spannableStringBuilder = m;
                spannableStringBuilder = m;
                if (n6f.d("android.permission.ACCESS_COARSE_LOCATION") && k7dVar == null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("___");
                    spannableStringBuilder2.setSpan(new oh6(bm.M(68.0f), this), 0, spannableStringBuilder2.length(), 33);
                    tz3VarArr[0] = new tz3(this, spannableStringBuilder2);
                    n6f.c(2131624123, 2131746944, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new tx1(this, tz3VarArr, (byte) 16), false), false));
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
            tz3 tz3Var2 = tz3VarArr[0];
            arrayList.add(tz3Var2 == null ? new tz3(this, spannableStringBuilder) : tz3Var2);
        }
        if (yz3Var.z0(6)) {
            arrayList.add(new tz3(this, 6, 2131231193, fi6.M0(2131744000, null)));
        }
        if (yz3Var.z0(1)) {
            arrayList.add(new tz3(this, 1, 2131231194, fi6.M0(2131744001, null)));
        }
        if (yz3Var.z0(2)) {
            arrayList.add(new tz3(this, 2, 2131231151, fi6.M0(2131743997, null)));
        }
        if (yz3Var.z0(3)) {
            arrayList.add(new vz3(this));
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
            sz3 sz3Var = (sz3) obj;
            int i4 = sz3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + sz3Var.h.e(false, sz3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            sz3 sz3Var2 = (sz3) obj2;
            sz3Var2.a(canvas, ds1.y((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[sz3Var2.e - 1], 2.0f, getPaddingLeft()) + sz3Var2.d, ms9.x(48.0f, sz3Var2.e - 1, bm.M(12.0f)));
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
            ((sz3) obj).b(true);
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
            ((sz3) obj).b(false);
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
            sz3 sz3Var = (sz3) obj;
            sz3Var.d = f;
            float M = sz3Var.b + bm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                sz3Var.d = 0.0f;
                f = sz3Var.b + bm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            sz3Var.e = i4;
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
            sz3 sz3Var2 = (sz3) obj2;
            int i6 = sz3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + sz3Var2.b;
        }
        setMeasuredDimension(size, ms9.x(12.0f, i4 - 1, ms9.x(36.0f, i4, bm.M(24.0f))));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sz3 sz3Var;
        uy3 uy3Var;
        boolean z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sz3Var = (sz3) obj;
                if (sz3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
            } else {
                sz3Var = null;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            sz3 sz3Var2 = (sz3) obj2;
            if (sz3Var2 != sz3Var) {
                sz3Var2.g.c(false);
            }
        }
        if (sz3Var != null) {
            e61 e61Var = sz3Var.g;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = true;
            } else {
                z = false;
            }
            e61Var.c(z);
        }
        if (motionEvent.getAction() == 1 && sz3Var != null && (uy3Var = this.e) != null) {
            byte b = sz3Var.a;
            yz3 yz3Var = uy3Var.b;
            int i3 = yz3.y1;
            yz3Var.C0(b);
        }
        if (sz3Var == null) {
            return false;
        }
        return true;
    }
}
