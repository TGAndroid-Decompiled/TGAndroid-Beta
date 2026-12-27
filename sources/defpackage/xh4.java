package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;
public final class xh4 extends pj6 {
    public final krd P;
    public vh4 Q;
    public int R;
    public ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public final Stack V;
    public boolean W;
    public boolean a0;
    private final Path b0;
    public Layout c0;
    public SpannableStringBuilder d0;
    public int e0;
    public final Paint f0;
    private final Path g0;
    public final float[] h0;
    public Drawable i0;
    public int j0;
    public byte k0;
    public uh4 l0;
    public oce m0;
    public float n0;
    public float o0;
    public boolean p0;

    public xh4(Context context, krd krdVar) {
        super(context, krdVar);
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = new Stack();
        this.b0 = new Path();
        this.f0 = new Paint(1);
        this.g0 = new Path();
        this.h0 = new float[8];
        this.k0 = (byte) 0;
        this.P = krdVar;
    }

    public final void f(SpannableStringBuilder spannableStringBuilder) {
        th4[] th4VarArr;
        setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (getText() instanceof Spannable) {
            Spannable spannable = (Spannable) getText();
            for (th4 th4Var : (th4[]) spannable.getSpans(0, spannable.length(), th4.class)) {
                if (!TextUtils.isEmpty(th4Var.a.a)) {
                    try {
                        uo2.c(spannable, spannable.getSpanStart(th4Var), spannable.getSpanEnd(th4Var), th4Var.a.a);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public final void g() {
        this.p0 = false;
        this.k0 = (byte) 0;
        this.m0 = null;
        if (this.l0 != null) {
            this.l0 = null;
            invalidate();
        }
    }

    public final void h() {
        xh4 xh4Var;
        ArrayList arrayList = this.U;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.V;
        stack.addAll(arrayList);
        arrayList.clear();
        if (!this.W && getLayout() != null && (getText() instanceof Spanned)) {
            ArrayList arrayList2 = this.S;
            short s = r8b.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            xh4Var = this;
            r8b.a(xh4Var, layout, 0, i, (Spanned) getText(), stack, arrayList, arrayList2);
        } else {
            xh4Var = this;
        }
        xh4Var.invalidate();
    }

    public final boolean i(SpannableStringBuilder spannableStringBuilder, Class cls, int i) {
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cls);
        if (spans.length != 0 && i > 0) {
            StaticLayout build = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), getPaint(), i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency()).build();
            ArrayList arrayList = new ArrayList();
            for (Object obj : spans) {
                int spanStart = spannableStringBuilder.getSpanStart(obj);
                int spanEnd = spannableStringBuilder.getSpanEnd(obj);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    int lineForOffset = build.getLineForOffset(spanEnd - 1);
                    for (int lineForOffset2 = build.getLineForOffset(spanStart); lineForOffset2 < lineForOffset; lineForOffset2++) {
                        int lineEnd = build.getLineEnd(lineForOffset2);
                        if (lineEnd > spanStart && lineEnd < spanEnd && spannableStringBuilder.charAt(lineEnd - 1) != '\n') {
                            arrayList.add(Integer.valueOf(lineEnd));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList);
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    spannableStringBuilder.insert(((Integer) arrayList.get(size)).intValue(), "\n");
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        ArrayList arrayList;
        float f;
        boolean z2;
        gj9[] gj9VarArr;
        int i;
        float f2;
        float f3;
        int i2;
        float f4;
        float[] fArr;
        th4[] th4VarArr;
        Canvas canvas2 = canvas;
        Layout layout = getLayout();
        Layout layout2 = this.c0;
        ArrayList arrayList2 = this.T;
        if (layout != layout2) {
            this.c0 = layout;
            this.S = gj9.g(layout, this.S);
            arrayList2.clear();
            if (layout != null && (layout.getText() instanceof Spanned)) {
                Spanned spanned = (Spanned) layout.getText();
                for (th4 th4Var : (th4[]) spanned.getSpans(0, spanned.length(), th4.class)) {
                    int spanStart = spanned.getSpanStart(th4Var);
                    int spanEnd = spanned.getSpanEnd(th4Var);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        ?? obj = new Object();
                        obj.a = th4Var;
                        int lineForOffset = layout.getLineForOffset(spanStart);
                        int lineForOffset2 = layout.getLineForOffset(Math.max(spanStart, spanEnd - 1));
                        obj.b = th4Var.c() + layout.getLineTop(lineForOffset);
                        th4Var.d.w = Math.max(0, (layout.getLineBottom(lineForOffset2) - th4Var.b()) - obj.b);
                        arrayList2.add(obj);
                    }
                }
            }
            h();
        }
        float totalPaddingLeft = getTotalPaddingLeft() - getScrollX();
        float totalPaddingTop = getTotalPaddingTop() - getScrollY();
        Layout layout3 = getLayout();
        if (layout3 != null && (((arrayList = this.S) != null && !arrayList.isEmpty()) || !arrayList2.isEmpty())) {
            canvas2.save();
            canvas2.translate(totalPaddingLeft, totalPaddingTop);
            boolean z3 = layout3.getText() instanceof Spanned;
            krd krdVar = this.P;
            if (z3) {
                Spanned spanned2 = (Spanned) layout3.getText();
                gj9[] gj9VarArr2 = (gj9[]) spanned2.getSpans(0, spanned2.length(), gj9.class);
                if (gj9VarArr2.length != 0) {
                    int i3 = this.R;
                    if (i3 == 0) {
                        i3 = ord.u0(ord.Fd, krdVar);
                    }
                    Drawable drawable = this.i0;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(2131231980).mutate();
                        this.i0 = drawable;
                    }
                    if (this.j0 != i3) {
                        this.j0 = i3;
                        drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                    }
                    float width = layout3.getWidth();
                    float M = an.M(5.0f);
                    int length = gj9VarArr2.length;
                    int i4 = 0;
                    while (i4 < length) {
                        gj9 gj9Var = gj9VarArr2[i4];
                        int spanStart2 = spanned2.getSpanStart(gj9Var);
                        int spanEnd2 = spanned2.getSpanEnd(gj9Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            gj9VarArr = gj9VarArr2;
                            int lineForOffset3 = layout3.getLineForOffset(spanStart2);
                            int lineForOffset4 = layout3.getLineForOffset(Math.max(spanStart2, spanEnd2 - 1));
                            float M2 = an.M(4.0f) + layout3.getLineTop(lineForOffset3);
                            float lineBottom = layout3.getLineBottom(lineForOffset4) - an.M(4.0f);
                            f3 = M;
                            an.P.set(0.0f, M2, width, lineBottom);
                            int i5 = 0;
                            while (true) {
                                f4 = M2;
                                fArr = this.h0;
                                if (i5 >= 8) {
                                    break;
                                }
                                fArr[i5] = f3;
                                i5++;
                                M2 = f4;
                            }
                            this.g0.rewind();
                            Path path = this.g0;
                            RectF rectF = an.P;
                            f2 = width;
                            path.addRoundRect(rectF, fArr, Path.Direction.CW);
                            canvas2.save();
                            canvas2.clipPath(this.g0);
                            int q1 = ord.q1(0.1f, i3);
                            int i6 = length;
                            Paint paint = this.f0;
                            paint.setColor(q1);
                            canvas2.drawRect(rectF, paint);
                            paint.setColor(i3);
                            i2 = i6;
                            canvas2.drawRect(0.0f, f4, an.M(3.0f), lineBottom, paint);
                            canvas2.restore();
                            i = i3;
                            this.i0.setBounds((int) ((f2 - an.M(4.0f)) - this.i0.getIntrinsicWidth()), (int) (an.M(4.0f) + f4), (int) (f2 - an.M(4.0f)), (int) (f4 + an.M(4.0f) + this.i0.getIntrinsicHeight()));
                            this.i0.draw(canvas2);
                        } else {
                            gj9VarArr = gj9VarArr2;
                            i = i3;
                            f2 = width;
                            f3 = M;
                            i2 = length;
                        }
                        i4++;
                        length = i2;
                        gj9VarArr2 = gj9VarArr;
                        M = f3;
                        width = f2;
                        i3 = i;
                    }
                }
            }
            int u0 = ord.u0(ord.gl, krdVar);
            int q12 = ord.q1(0.5f, ord.u0(ord.Pc, krdVar));
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                int i8 = i7 + 1;
                uh4 uh4Var = (uh4) arrayList2.get(i7);
                canvas2.save();
                canvas2.translate(0.0f, uh4Var.b);
                sh7 sh7Var = uh4Var.a.d;
                float width2 = layout3.getWidth();
                if (this.l0 == uh4Var) {
                    f = width2;
                    z2 = true;
                } else {
                    f = width2;
                    z2 = false;
                }
                Canvas canvas3 = canvas2;
                sh7Var.k(canvas3, f, u0, q12, z2, 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i7 = i8;
            }
            canvas2.restore();
        }
        ArrayList arrayList3 = this.U;
        if (arrayList3.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        canvas2.save();
        this.b0.rewind();
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList3.get(i9);
            i9++;
            Rect bounds = ((r8b) obj2).getBounds();
            this.b0.addRect(bounds.left + totalPaddingLeft, bounds.top + totalPaddingTop, bounds.right + totalPaddingLeft, bounds.bottom + totalPaddingTop, Path.Direction.CW);
        }
        canvas2.clipPath(this.b0, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas2.restore();
        if (((r8b) arrayList3.get(0)).f()) {
            canvas2.save();
            canvas2.clipPath(this.b0);
            this.b0.rewind();
            ((r8b) arrayList3.get(0)).e(this.b0);
            canvas2.clipPath(this.b0);
            super.onDraw(canvas);
            canvas2.restore();
        }
        if (((r8b) arrayList3.get(0)).n != -1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
        } else {
            canvas2.save();
        }
        canvas2.translate(totalPaddingLeft, totalPaddingTop + an.M(2.0f));
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj3 = arrayList3.get(i10);
            i10++;
            r8b r8bVar = (r8b) obj3;
            r8bVar.h(getPaint().getColor());
            r8bVar.draw(canvas2);
        }
        if (z) {
            this.b0.rewind();
            ((r8b) arrayList3.get(0)).e(this.b0);
            canvas2.drawPath(this.b0, ord.ym);
        }
        canvas2.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (this.d0 != null && size > 0 && size != this.e0) {
            this.e0 = size;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.d0);
            if ((i(spannableStringBuilder, gj9.class, size - an.M(26.0f)) | i(spannableStringBuilder, th4.class, size - an.M(14.0f))) || getText() == null || getText().length() != this.d0.length()) {
                f(spannableStringBuilder);
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c0 = null;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = null;
        invalidate();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh4.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccentColor(int i) {
        if (this.R != i) {
            this.R = i;
            invalidate();
        }
    }

    public void setMonoCopier(vh4 vh4Var) {
        this.Q = vh4Var;
    }
}
