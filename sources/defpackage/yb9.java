package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class yb9 implements LeadingMarginSpan {
    public final float[] H;
    private final Path I;
    public final Paint J;
    public final float[] K;
    private final Path L;
    public int M;
    public rg4 N;
    public SpannableString O;
    public final boolean a;
    public boolean b = true;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final xb9 s;
    public fm w;
    public final Drawable x;
    public final Paint y;

    public yb9(boolean z, boolean z2, xb9 xb9Var) {
        Paint paint = new Paint(1);
        this.y = paint;
        this.H = new float[8];
        this.I = new Path();
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new float[8];
        this.L = new Path();
        this.M = -1;
        this.a = z;
        this.s = xb9Var;
        this.e = z2;
        this.x = h50.e(a.b, 2131231980);
        paint2.setColor(this.M);
        paint.setColor(so2.p(this.M, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        int i;
        int i2;
        int i3;
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        xb9[] xb9VarArr = (xb9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xb9.class);
        int i4 = 0;
        while (true) {
            int i5 = 1;
            if (i4 >= xb9VarArr.length) {
                break;
            }
            xb9 xb9Var = xb9VarArr[i4];
            int spanStart = spannableStringBuilder.getSpanStart(xb9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(xb9Var);
            treeSet.add(Integer.valueOf(spanStart));
            Integer valueOf = Integer.valueOf(spanStart);
            if (hashMap.containsKey(Integer.valueOf(spanStart))) {
                i2 = ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue();
            } else {
                i2 = 0;
            }
            if (xb9Var.a.e) {
                i5 = 16;
            }
            hashMap.put(valueOf, Integer.valueOf(i2 | i5));
            treeSet.add(Integer.valueOf(spanEnd));
            Integer valueOf2 = Integer.valueOf(spanEnd);
            if (hashMap.containsKey(Integer.valueOf(spanEnd))) {
                i3 = ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue();
            } else {
                i3 = 0;
            }
            hashMap.put(valueOf2, Integer.valueOf(i3 | 2));
            spannableStringBuilder.removeSpan(xb9Var);
            spannableStringBuilder.removeSpan(xb9Var.a);
            i4++;
        }
        Iterator it = treeSet.iterator();
        int i6 = 0;
        int i7 = 0;
        boolean z = false;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            int intValue2 = ((Integer) hashMap.get(num)).intValue();
            if (i6 != intValue) {
                int i8 = intValue - 1;
                if (i8 >= 0 && i8 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i8) == '\n') {
                    i = intValue - 1;
                } else {
                    i = intValue;
                }
                if (i7 > 0) {
                    e(spannableStringBuilder, i6, i, z);
                }
                i6 = intValue + 1;
                if (i6 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(intValue) != '\n') {
                    i6 = intValue;
                }
            }
            if ((intValue2 & 2) != 0) {
                i7--;
            }
            if ((intValue2 & 1) != 0 || (intValue2 & 16) != 0) {
                i7++;
                if ((intValue2 & 16) != 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (i6 < spannableStringBuilder.length() && i7 > 0) {
            e(spannableStringBuilder, i6, spannableStringBuilder.length(), z);
        }
    }

    public static void d(Spannable spannable, int i, int i2, boolean z) {
        yb9[] yb9VarArr = (yb9[]) spannable.getSpans(i, i2, yb9.class);
        if (yb9VarArr != null && yb9VarArr.length > 0) {
            return;
        }
        int j = Utilities.j(i, spannable.length(), 0);
        int j2 = Utilities.j(i2, spannable.length(), 0);
        ?? metricAffectingSpan = new MetricAffectingSpan();
        yb9 yb9Var = new yb9(false, z, metricAffectingSpan);
        metricAffectingSpan.a = yb9Var;
        yb9Var.c = j;
        yb9Var.d = j2;
        spannable.setSpan(metricAffectingSpan, j, j2, 33);
        spannable.setSpan(yb9Var, j, j2, 33);
    }

    public static int e(Editable editable, int i, int i2, boolean z) {
        if (editable == 0) {
            return -1;
        }
        int j = Utilities.j(i, editable.length(), 0);
        int j2 = Utilities.j(i2, editable.length(), 0);
        if (j > 0 && editable.charAt(j - 1) != '\n') {
            editable.insert(j, "\n");
            j++;
            j2++;
        }
        int i3 = j2 + 1;
        if (j2 >= editable.length() || editable.charAt(j2) != '\n') {
            editable.insert(j2, "\n");
        }
        ?? metricAffectingSpan = new MetricAffectingSpan();
        yb9 yb9Var = new yb9(true, z, metricAffectingSpan);
        metricAffectingSpan.a = yb9Var;
        yb9Var.c = j;
        yb9Var.d = j2;
        editable.setSpan(yb9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(metricAffectingSpan, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    public static java.util.ArrayList f(defpackage.sx3 r20, android.text.Layout r21, java.util.ArrayList r22, boolean[] r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb9.f(sx3, android.text.Layout, java.util.ArrayList, boolean[]):java.util.ArrayList");
    }

    public static ArrayList g(Layout layout, ArrayList arrayList) {
        yb9[] yb9VarArr;
        if (layout == null) {
            if (arrayList != null) {
                arrayList.clear();
                return arrayList;
            }
        } else {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spanned)) {
                Spanned spanned = (Spanned) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                for (yb9 yb9Var : (yb9[]) spanned.getSpans(0, spanned.length(), yb9.class)) {
                    boolean z = yb9Var.n;
                    ub9 ub9Var = new ub9(null, layout, spanned, yb9Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(ub9Var);
                }
                return arrayList;
            } else if (arrayList != null) {
                arrayList.clear();
            }
        }
        return arrayList;
    }

    @Override
    public final int getLeadingMargin(boolean z) {
        float f;
        if (this.b) {
            f = 8.0f;
        } else {
            f = 10.0f;
        }
        return nm.M(f);
    }

    @Override
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}
