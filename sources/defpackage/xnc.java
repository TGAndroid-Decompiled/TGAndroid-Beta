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
public final class xnc extends FrameLayout implements w6c {
    public final z6c a;
    public boolean b;
    public final unc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final vnc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final io s;

    public xnc(Context context, z6c z6cVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new io(this, 0L, 320L, k93.h);
        this.a = z6cVar;
        setClipToPadding(false);
        setPadding(cn.M(20.0f), 0, cn.M(20.0f), cn.M(16.0f));
        unc uncVar = new unc(this, context);
        this.c = uncVar;
        v28.i(uncVar);
        uncVar.setTextSize(1, 16.0f);
        uncVar.setMaxLines(1);
        uncVar.setSingleLine();
        uncVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(uncVar, eff.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        pl4.u(14.0f, 2131751384, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = yw2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        int M = cn.M(8.0f);
        if (B < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, cn.M(8.0f), B <= 0.0f ? 0 : round);
        slf.a(textView);
        Paint.FontMetrics fontMetrics2 = uncVar.getPaint().getFontMetrics();
        uncVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (uncVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, eff.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - cn.M(9.0f)) / cn.p), 0.0f, 0.0f));
        ?? f8bVar = new f8b(context);
        this.f = f8bVar;
        v28.i(f8bVar);
        f8bVar.setTextSize(1, 16.0f);
        f8bVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = eff.c(-2.0f, -1);
        this.e = c;
        addView((View) f8bVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232118);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(uo6.M0(2131751690, null));
        slf.a(imageView);
        addView(imageView, eff.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.fg));
        hashSet.add(Integer.valueOf(d7c.gg));
        hashSet.add(Integer.valueOf(d7c.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), this.s.f(false, this.r));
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
            Paint V0 = d7c.V0(this.a);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            Paint paint = V0;
            if (uo6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - cn.M(42.0f)) {
                layoutParams.bottomMargin = cn.M(26.0f);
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
        this.s.f(true, measuredHeight);
    }

    public void setHandlesColor(int i) {
        vnc vncVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !wqf.b()) {
            try {
                Drawable textSelectHandleLeft = vncVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                vncVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = vncVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                vncVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = vncVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                vncVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.c.setTextColor(d7c.u0(i, z6cVar));
        int i2 = d7c.F6;
        int u0 = d7c.u0(i2, z6cVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(d7c.Z(cn.M(9.0f), d7c.q1(0.1f, d7c.u0(i2, z6cVar))));
        int u02 = d7c.u0(i, z6cVar);
        vnc vncVar = this.f;
        vncVar.setTextColor(u02);
        vncVar.setLinkTextColor(d7c.u0(i2, z6cVar));
        vncVar.setHighlightColor(d7c.u0(d7c.fg, z6cVar));
        setHandlesColor(d7c.u0(d7c.gg, z6cVar));
        int i3 = d7c.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(d7c.u0(i3, z6cVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(d7c.d0(d7c.q1(0.1f, d7c.u0(i3, z6cVar)), 1, -1));
    }
}
