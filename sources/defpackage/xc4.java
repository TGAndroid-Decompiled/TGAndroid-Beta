package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public class xc4 extends ViewGroup implements nt7 {
    public static View P;
    public static final int Q = pl.M(20.0f);
    public int E;
    public int F;
    public float G;
    public int H;
    public float I;
    public ValueAnimator J;
    public ValueAnimator K;
    public vc4 L;
    public String M;
    public String N;
    public boolean O;
    public final hvb a;
    public final int b;
    public final TextView c;
    public final ArrayList d;
    public final ArrayList e;
    public TextView f;
    public View h;
    public ImageView n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public xc4(int i, hvb hvbVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.G = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.a = hvbVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(pl.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        jwb.X(textView, lvb.G6, hvbVar);
        addView(textView);
    }

    public final void a(defpackage.vc4 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc4.a(vc4):void");
    }

    public final void b() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            removeView((sc4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((wc4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((sc4) obj).invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.G >= 1.0f && this.H < 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            canvas.save();
            canvas.clipRect(0, 0, getWidth(), getHeight() - 1);
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        rt7.e().n(this, rt7.n4);
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.O) {
            return;
        }
        canvas.drawLine(pl.M(14.0f), getHeight() - 1, getWidth() - pl.M(14.0f), getHeight() - 1, lvb.j0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int width = getWidth();
        View view = this.h;
        if (view != null) {
            int measuredWidth = (width - view.getMeasuredWidth()) / 2;
            View view2 = this.h;
            view2.layout(measuredWidth, this.r, view2.getMeasuredWidth() + measuredWidth, this.h.getMeasuredHeight() + this.r);
        }
        ImageView imageView = this.n;
        float f = 40.0f;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.n.layout((width - pl.M(8.0f)) - pl.M(36.0f), pl.M(4.0f), width - pl.M(8.0f), pl.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M2 = pl.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 14.0f);
        int i10 = this.s;
        int i11 = width - M2;
        this.c.layout(M2, i10, i11, this.w + i10);
        TextView textView = this.f;
        if (textView != null && textView.getVisibility() == 0) {
            TextView textView2 = this.f;
            int i12 = this.x;
            textView2.layout(M2, i12, i11, textView2.getMeasuredHeight() + i12);
        }
        boolean z2 = this.O;
        float f2 = 28.0f;
        int i13 = Q;
        if (z2) {
            M = pl.M(14.0f) + i13;
        } else {
            M = pl.M(28.0f);
        }
        int i14 = width - M;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i15 = this.y;
        for (int i16 = 0; i16 < size; i16 = i7) {
            i7 = i16;
            int i17 = 0;
            while (i7 < size) {
                int measuredWidth2 = ((sc4) arrayList.get(i7)).getMeasuredWidth();
                if (i17 != 0) {
                    measuredWidth2 = io9.v(5.0f, i17, measuredWidth2);
                }
                if (i17 > 0 && measuredWidth2 > i14) {
                    break;
                }
                i7++;
                i17 = measuredWidth2;
            }
            if (this.O) {
                if (ag6.a0) {
                    i8 = (width - i13) - i17;
                } else {
                    i8 = i13;
                }
            } else {
                i8 = (width - i17) / 2;
            }
            int i18 = i16;
            while (i18 < i7) {
                if (ag6.a0) {
                    i9 = ((i16 + i7) - 1) - i18;
                } else {
                    i9 = i18;
                }
                View view3 = (View) arrayList.get(i9);
                float f3 = f2;
                view3.layout(i8, i15, view3.getMeasuredWidth() + i8, pl.M(f3) + i15);
                i8 = io9.v(5.0f, view3.getMeasuredWidth(), i8);
                i18++;
                f2 = f3;
            }
            i15 += pl.M(34.0f);
            f2 = f2;
        }
        ArrayList arrayList2 = this.e;
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i19 = 0;
            int i20 = 0;
            while (i20 < size2) {
                Object obj = arrayList2.get(i20);
                i20++;
                int measuredWidth3 = ((wc4) obj).getMeasuredWidth();
                if (i19 > 0) {
                    i6 = pl.M(8.0f);
                } else {
                    i6 = 0;
                }
                i19 += measuredWidth3 + i6;
            }
            int i21 = (width - i19) / 2;
            for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                if (ag6.a0) {
                    i5 = (arrayList2.size() - 1) - i22;
                } else {
                    i5 = i22;
                }
                View view4 = (View) arrayList2.get(i5);
                view4.layout(i21, this.E, view4.getMeasuredWidth() + i21, view4.getMeasuredHeight() + this.E);
                i21 = io9.v(8.0f, view4.getMeasuredWidth(), i21);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        boolean z;
        float f;
        float f2;
        float f3;
        int i3;
        TextView textView;
        int M2;
        int i4;
        int i5;
        int M3;
        int size = View.MeasureSpec.getSize(i);
        float f4 = 28.0f;
        if (this.O) {
            M = pl.M(14.0f) + Q;
        } else {
            M = pl.M(28.0f);
        }
        int i6 = size - M;
        ImageView imageView = this.n;
        boolean z2 = true;
        if (imageView != null && imageView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 40.0f;
        } else {
            f = 14.0f;
        }
        int M4 = size - (pl.M(f) << 1);
        int M5 = pl.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i5 = layoutParams.width) <= 0) {
                i5 = i6;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            if (layoutParams == null || (M3 = layoutParams.height) <= 0) {
                M3 = pl.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M3, 1073741824));
            int M6 = pl.M(15.0f);
            this.r = M6;
            M5 = pl.M(13.0f) + this.h.getMeasuredHeight() + M6;
        }
        if (z) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), 1073741824));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M4, 1073741824);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M4, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        }
        this.s = M5;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        float f5 = 5.0f;
        int v = io9.v(5.0f, measuredHeight, M5);
        if (this.O) {
            this.w = 0;
            v = pl.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M4, 1073741824), 0);
            int M7 = v - pl.M(1.0f);
            this.x = M7;
            v = pl.M(9.0f) + this.f.getMeasuredHeight() + M7;
        }
        this.y = v;
        ArrayList arrayList = this.d;
        int size2 = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size2) {
            Object obj = arrayList.get(i8);
            i8++;
            float f6 = f4;
            sc4 sc4Var = (sc4) obj;
            sc4Var.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(f6), 1073741824));
            if (i7 > 0 && sc4Var.getMeasuredWidth() + i7 > i6) {
                v = pl.M(34.0f) + v;
                i7 = 0;
            }
            i7 = io9.v(5.0f, sc4Var.getMeasuredWidth(), i7);
            f4 = f6;
        }
        float f7 = f4;
        if (!arrayList.isEmpty()) {
            v += pl.M(f7);
        }
        ArrayList arrayList2 = this.e;
        if (!arrayList2.isEmpty()) {
            if (!arrayList.isEmpty()) {
                M2 = pl.M(12.0f);
            } else {
                M2 = pl.M(2.0f);
            }
            int i9 = M2 + v;
            this.E = i9;
            int size3 = arrayList2.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size3) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                boolean z3 = z2;
                wc4 wc4Var = (wc4) obj2;
                wc4Var.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), 1073741824));
                int measuredWidth = wc4Var.getMeasuredWidth();
                if (i10 > 0) {
                    i4 = pl.M(8.0f);
                } else {
                    i4 = 0;
                }
                i10 += measuredWidth + i4;
                z2 = z3;
            }
            f2 = 8.0f;
            int size4 = arrayList2.size();
            int i12 = 0;
            int i13 = 0;
            while (i13 < size4) {
                Object obj3 = arrayList2.get(i13);
                i13++;
                i12 = Math.max(i12, ((wc4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i12, (i6 - ((arrayList2.size() - 1) * pl.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i14 = 0;
            while (i14 < size5) {
                Object obj4 = arrayList2.get(i14);
                i14++;
                ((wc4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), 1073741824));
            }
            v = pl.M(30.0f) + i9;
        } else {
            f2 = 8.0f;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.O)) {
            if (this.h != null) {
                f5 = f2;
            }
            v -= pl.M(f5);
        }
        if (this.O) {
            f3 = 14.0f;
        } else {
            f3 = 13.0f;
        }
        int M8 = pl.M(f3) + v;
        this.F = M8;
        if (this.H >= 0) {
            M8 = Math.round(pl.W1(this.I, i3, M8));
        }
        setMeasuredDimension(size, Math.round(M8 * this.G));
    }

    public void setArt(View view) {
        View view2 = this.h;
        if (view2 != view) {
            if (view2 != null) {
                removeView(view2);
            }
            this.h = view;
            if (view != null) {
                addView(view);
            }
        }
    }

    public void setClose(Runnable runnable) {
        ImageView imageView = this.n;
        if (runnable == null) {
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.n = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.n.setImageResource(2131232104);
            this.n.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
            jwb.s(this.n, lvb.y6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(dvb.c(null, dvb.b(lvb.w0(null, dvb.a, false))));
            this.n.setContentDescription(ag6.M0(2131751998, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new bn3(runnable, (byte) 2));
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f;
        if (isEmpty) {
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (textView == null) {
            TextView textView2 = new TextView(getContext());
            this.f = textView2;
            textView2.setTextSize(13.0f);
            this.f.setGravity(1);
            this.f.setLineSpacing(pl.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            jwb.X(this.f, lvb.y6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
