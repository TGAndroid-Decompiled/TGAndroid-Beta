package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class y9c extends FrameLayout implements ptb {
    public final stb a;
    public boolean b;
    public final v9c c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final w9c f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final tm s;

    public y9c(Context context, stb stbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new tm(this, 0L, 320L, j63.h);
        this.a = stbVar;
        setClipToPadding(false);
        setPadding(ol.M(20.0f), 0, ol.M(20.0f), ol.M(16.0f));
        v9c v9cVar = new v9c(this, context);
        this.c = v9cVar;
        es7.i(v9cVar);
        v9cVar.setTextSize(1, 16.0f);
        v9cVar.setMaxLines(1);
        v9cVar.setSingleLine();
        v9cVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(v9cVar, tye.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        jg4.u(14.0f, 2131751418, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = wt2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        int M = ol.M(8.0f);
        if (B < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, ol.M(8.0f), B <= 0.0f ? 0 : round);
        e5f.a(textView);
        Paint.FontMetrics fontMetrics2 = v9cVar.getPaint().getFontMetrics();
        v9cVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (v9cVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, tye.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - ol.M(9.0f)) / ol.p), 0.0f, 0.0f));
        ?? lvaVar = new lva(context);
        this.f = lvaVar;
        es7.i(lvaVar);
        lvaVar.setTextSize(1, 16.0f);
        lvaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = tye.c(-2.0f, -1);
        this.e = c;
        addView((View) lvaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(pf6.M0(2131751724, null));
        e5f.a(imageView);
        addView(imageView, tye.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.lg));
        hashSet.add(Integer.valueOf(xtb.mg));
        hashSet.add(Integer.valueOf(xtb.Fi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), this.s.e(false, this.r));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        View view;
        super.onDraw(canvas);
        if (this.b) {
            if (this.h) {
                view = this.c;
            } else {
                view = this.f;
            }
            Paint U0 = xtb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = xtb.j0;
            }
            Paint paint = U0;
            if (pf6.a0) {
                canvas.drawRect(0.0f, getMeasuredHeight() - 1, view.getRight(), getMeasuredHeight(), paint);
            } else {
                canvas.drawRect(view.getLeft(), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.r = getMeasuredHeight();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.bottomMargin = 0;
        super.onMeasure(makeMeasureSpec, i2);
        if (this.n.getVisibility() == 0) {
            Layout layout = this.f.getLayout();
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - ol.M(42.0f)) {
                layoutParams.bottomMargin = ol.M(26.0f);
                super.onMeasure(makeMeasureSpec, i2);
            }
        }
        if (getMeasuredHeight() > this.r && !this.h) {
            this.r = getMeasuredHeight();
            invalidate();
            return;
        }
        int measuredHeight = getMeasuredHeight();
        this.r = measuredHeight;
        this.s.e(true, measuredHeight);
    }

    public void setHandlesColor(int i) {
        w9c w9cVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !daf.b()) {
            try {
                Drawable textSelectHandleLeft = w9cVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                w9cVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = w9cVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                w9cVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = w9cVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                w9cVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.a;
        this.c.setTextColor(xtb.v0(i, stbVar));
        int i2 = xtb.L6;
        int v0 = xtb.v0(i2, stbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(xtb.b0(ol.M(9.0f), xtb.p1(0.1f, xtb.v0(i2, stbVar))));
        int v02 = xtb.v0(i, stbVar);
        w9c w9cVar = this.f;
        w9cVar.setTextColor(v02);
        w9cVar.setLinkTextColor(xtb.v0(i2, stbVar));
        w9cVar.setHighlightColor(xtb.v0(xtb.lg, stbVar));
        setHandlesColor(xtb.v0(xtb.mg, stbVar));
        int i3 = xtb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(xtb.v0(i3, stbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(xtb.f0(xtb.p1(0.1f, xtb.v0(i3, stbVar)), 1, -1));
    }
}
