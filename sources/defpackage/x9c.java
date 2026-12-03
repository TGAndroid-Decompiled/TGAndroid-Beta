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
public final class x9c extends FrameLayout implements otb {
    public final rtb a;
    public boolean b;
    public final u9c c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final v9c f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final tm s;

    public x9c(Context context, rtb rtbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new tm(this, 0L, 320L, j63.h);
        this.a = rtbVar;
        setClipToPadding(false);
        setPadding(ol.M(20.0f), 0, ol.M(20.0f), ol.M(16.0f));
        u9c u9cVar = new u9c(this, context);
        this.c = u9cVar;
        ds7.i(u9cVar);
        u9cVar.setTextSize(1, 16.0f);
        u9cVar.setMaxLines(1);
        u9cVar.setSingleLine();
        u9cVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(u9cVar, sye.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        ig4.u(14.0f, 2131751418, 1, textView, null);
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
        d5f.a(textView);
        Paint.FontMetrics fontMetrics2 = u9cVar.getPaint().getFontMetrics();
        u9cVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (u9cVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, sye.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - ol.M(9.0f)) / ol.p), 0.0f, 0.0f));
        ?? kvaVar = new kva(context);
        this.f = kvaVar;
        ds7.i(kvaVar);
        kvaVar.setTextSize(1, 16.0f);
        kvaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = sye.c(-2.0f, -1);
        this.e = c;
        addView((View) kvaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(of6.M0(2131751724, null));
        d5f.a(imageView);
        addView(imageView, sye.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.lg));
        hashSet.add(Integer.valueOf(wtb.mg));
        hashSet.add(Integer.valueOf(wtb.Fi));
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
            Paint U0 = wtb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            Paint paint = U0;
            if (of6.a0) {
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
        v9c v9cVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !caf.b()) {
            try {
                Drawable textSelectHandleLeft = v9cVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                v9cVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = v9cVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                v9cVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = v9cVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                v9cVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = wtb.G6;
        rtb rtbVar = this.a;
        this.c.setTextColor(wtb.v0(i, rtbVar));
        int i2 = wtb.L6;
        int v0 = wtb.v0(i2, rtbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(wtb.b0(ol.M(9.0f), wtb.p1(0.1f, wtb.v0(i2, rtbVar))));
        int v02 = wtb.v0(i, rtbVar);
        v9c v9cVar = this.f;
        v9cVar.setTextColor(v02);
        v9cVar.setLinkTextColor(wtb.v0(i2, rtbVar));
        v9cVar.setHighlightColor(wtb.v0(wtb.lg, rtbVar));
        setHandlesColor(wtb.v0(wtb.mg, rtbVar));
        int i3 = wtb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(wtb.v0(i3, rtbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(wtb.f0(wtb.p1(0.1f, wtb.v0(i3, rtbVar)), 1, -1));
    }
}
