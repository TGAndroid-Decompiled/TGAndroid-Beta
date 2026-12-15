package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class y39 extends LinearLayout implements zxb {
    public final n09 a;
    public final qh6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public y39(Context context, n09 n09Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = n09Var;
        setOrientation(1);
        qh6 qh6Var = new qh6();
        this.b = qh6Var;
        int i6 = gyb.A6;
        int u0 = gyb.u0(i6, n09Var);
        qh6Var.h(gyb.p1(0.05f, u0), gyb.p1(0.15f, u0), gyb.p1(0.1f, u0), gyb.p1(0.3f, u0));
        qh6Var.k(4.0f);
        qh6Var.x.setStrokeWidth(bm.M(1.0f));
        imageReceiver.q0(bm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        izb.X(textView, i6, n09Var);
        textView.setTextSize(1, 16.0f);
        boolean z = ki6.a0;
        if (z) {
            i2 = 70;
        } else {
            i2 = 18;
        }
        if (z) {
            i3 = 18;
        } else {
            i3 = 70;
        }
        addView(textView, l3f.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        izb.X(textView2, gyb.t6, n09Var);
        textView2.setText(ki6.M0(2131752664, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = ki6.a0;
        if (z2) {
            i4 = 70;
        } else {
            i4 = 18;
        }
        if (z2) {
            i5 = 18;
        } else {
            i5 = 70;
        }
        addView(textView2, l3f.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(vt5.p(p8d.b(tL_businessLocation.geo_point, bm.M(44.0f), bm.M(44.0f), 15, Math.min(2, (int) Math.ceil(bm.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.g0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width;
        float f;
        if (ki6.a0) {
            width = bm.M(16.0f);
        } else {
            width = getWidth() - bm.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f2, bm.M(8.0f), bm.M(44.0f), bm.M(44.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = gyb.T0(this.a);
            if (T0 == null) {
                T0 = gyb.h0;
            }
            Paint paint = T0;
            float f3 = 21.33f;
            if (ki6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!ki6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - bm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        qh6 qh6Var = this.b;
        if (qh6Var != null) {
            try {
                int u0 = gyb.u0(gyb.A6, this.a);
                qh6Var.h(gyb.p1(0.05f, u0), gyb.p1(0.15f, u0), gyb.p1(0.1f, u0), gyb.p1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
