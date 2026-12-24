package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class xw extends FrameLayout implements l6c {
    public final iv5 a;
    public final dz b;
    public Drawable c;
    public ay d;
    public ay e;
    public final ImageReceiver f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public TL_iv.pageBlockMap y;

    public xw(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.a = iv5Var;
        this.b = dzVar;
        setWillNotDraw(false);
        this.f = new ImageReceiver(this);
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.d;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.d;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.d;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.y == null) {
            return;
        }
        Paint paint = l8c.Q1;
        int i = l8c.af;
        iv5 iv5Var = this.a;
        ((o) iv5Var).getClass();
        paint.setColor(l8c.t0(i));
        ImageReceiver imageReceiver = this.f;
        canvas.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), l8c.Q1);
        float q = imageReceiver.q();
        Drawable[] drawableArr = l8c.M4;
        int i2 = 0;
        int intrinsicWidth = (int) (q - (drawableArr[0].getIntrinsicWidth() / 2));
        int r = (int) (imageReceiver.r() - (drawableArr[0].getIntrinsicHeight() / 2));
        Drawable drawable = drawableArr[0];
        drawable.setBounds(intrinsicWidth, r, drawable.getIntrinsicWidth() + intrinsicWidth, drawableArr[0].getIntrinsicHeight() + r);
        drawableArr[0].draw(canvas);
        imageReceiver.g(canvas);
        if (this.x == 2 && imageReceiver.D()) {
            Drawable drawable2 = this.c;
            if (drawable2 == null) {
                drawable2 = getContext().getDrawable(2131231656).mutate();
                this.c = drawable2;
            }
            int intrinsicWidth2 = (int) (drawable2.getIntrinsicWidth() * 0.8f);
            int intrinsicHeight = (int) (this.c.getIntrinsicHeight() * 0.8f);
            int x = (int) ds1.x(imageReceiver.Q0, intrinsicWidth2, 2.0f, imageReceiver.O0);
            int i3 = (int) (((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0);
            this.c.setAlpha((int) (imageReceiver.l1 * 255.0f));
            this.c.setBounds(x, i3, intrinsicWidth2 + x, intrinsicHeight + i3);
            this.c.draw(canvas);
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.n, this.r);
            o.s(iv5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
            i2 = 1;
        }
        if (this.e != null) {
            canvas.save();
            canvas.translate(this.n, this.r + this.s);
            o.s(iv5Var, canvas, this, i2);
            this.e.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, iv5Var, this.y, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(xo6.M0(2131748326, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int M;
        int i6;
        int i7;
        float f;
        Layout.Alignment alignment;
        TLRPC.WebPage webPage;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockMap pageblockmap = this.y;
        if (pageblockmap != null) {
            if (pageblockmap.level > 0) {
                i5 = cn.M(18.0f) + cn.M(i4 * 14);
                this.n = i5;
                i6 = j19.C(18.0f, i5, size);
                M = i6;
            } else {
                this.n = cn.M(18.0f);
                i5 = 0;
                M = size - cn.M(36.0f);
                i6 = size;
            }
            TL_iv.pageBlockMap pageblockmap2 = this.y;
            int i8 = (int) ((i6 / pageblockmap2.w) * pageblockmap2.h);
            Point point = cn.q;
            int max = (int) ((Math.max(point.x, point.y) - cn.M(56.0f)) * 0.9f);
            if (i8 > max) {
                TL_iv.pageBlockMap pageblockmap3 = this.y;
                i6 = (int) ((max / pageblockmap3.h) * pageblockmap3.w);
                i5 += ((size - i5) - i6) / 2;
                i7 = max;
            } else {
                i7 = i8;
            }
            float f2 = i5;
            if (!this.h && this.y.level <= 0) {
                f = cn.M(8.0f);
            } else {
                f = 0.0f;
            }
            float f3 = i6;
            float f4 = i7;
            ImageReceiver imageReceiver = this.f;
            imageReceiver.h0(f2, f, f3, f4);
            int i9 = ((o) this.a).b0;
            TLRPC.GeoPoint geoPoint = this.y.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            float f5 = cn.p;
            String f0 = cn.f0(i9, d, d2, (int) (f3 / f5), (int) (f4 / f5), true, 15, -1);
            TLRPC.GeoPoint geoPoint2 = this.y.geo;
            float f6 = cn.p;
            kld b = kld.b(geoPoint2, (int) (f3 / f6), (int) (f4 / f6), 15, Math.min(2, (int) Math.ceil(f6)));
            int i10 = pq7.v1(i9).k3;
            this.x = i10;
            dz dzVar = this.b;
            if (i10 == 2) {
                xz5 p = xz5.p(b);
                if (dzVar != null) {
                    webPage = dzVar.I;
                } else {
                    webPage = null;
                }
                imageReceiver.c0(p, null, null, null, webPage, 0);
            } else {
                imageReceiver.d0(f0, null, null, null, 0L);
            }
            int M2 = (int) (imageReceiver.P0 + imageReceiver.R0 + cn.M(8.0f));
            this.r = M2;
            TL_iv.pageBlockMap pageblockmap4 = this.y;
            ay m = o.m(this.a, this, null, pageblockmap4.caption.text, M, M2, pageblockmap4, this.b);
            this.d = m;
            if (m != null) {
                int height = this.d.d.getHeight() + cn.M(4.0f);
                this.s = height;
                i7 = dg9.w(4.0f, height, i7);
                ay ayVar = this.d;
                ayVar.s = this.n;
                ayVar.w = this.r;
            }
            int i11 = i7;
            TL_iv.pageBlockMap pageblockmap5 = this.y;
            TL_iv.RichText richText = pageblockmap5.caption.credit;
            if (dzVar != null && dzVar.K) {
                alignment = ekb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            ay n = o.n(this.a, this, null, richText, M, 0, pageblockmap5, alignment, 0, this.b);
            this.e = n;
            if (n != null) {
                i11 += this.e.d.getHeight() + cn.M(4.0f);
                ay ayVar2 = this.e;
                ayVar2.s = this.n;
                ayVar2.w = this.r + this.s;
            }
            if (!this.h && this.y.level <= 0) {
                i11 += cn.M(8.0f);
            }
            i3 = cn.M(8.0f) + i11;
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0 && this.f.G(x, y)) {
            this.w = true;
        } else if (motionEvent.getAction() == 1 && this.w) {
            this.w = false;
            try {
                TLRPC.GeoPoint geoPoint = this.y.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                Context context = getContext();
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } else if (motionEvent.getAction() == 3) {
            this.w = false;
        }
        if (!this.w) {
            if (!o.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r)) {
                if (!o.i(this.a, this.b, motionEvent, this, this.e, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }
}
