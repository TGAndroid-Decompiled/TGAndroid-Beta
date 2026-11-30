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
public final class ww8 extends LinearLayout implements hqb {
    public final kqb a;
    public final zb6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public ww8(Context context, kqb kqbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = kqbVar;
        setOrientation(1);
        zb6 zb6Var = new zb6();
        this.b = zb6Var;
        int i6 = pqb.G6;
        int v0 = pqb.v0(i6, kqbVar);
        zb6Var.g(pqb.p1(0.05f, v0), pqb.p1(0.15f, v0), pqb.p1(0.1f, v0), pqb.p1(0.3f, v0));
        zb6Var.j(4.0f);
        zb6Var.x.setStrokeWidth(gl.M(1.0f));
        imageReceiver.q0(gl.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        nrb.X(textView, i6, kqbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = sc6.a0;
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
        addView(textView, que.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(sc6.a0 ? 5 : 3);
        km8.x(textView2, pqb.z6, kqbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = sc6.a0;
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
        addView(textView2, que.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(io5.p(g0d.b(tL_businessLocation.geo_point, gl.M(44.0f), gl.M(44.0f), 15, Math.min(2, (int) Math.ceil(gl.p)))), "44_44", this.b, 0L, null, null, 0);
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
        if (sc6.a0) {
            width = gl.M(16.0f);
        } else {
            width = getWidth() - gl.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f2, gl.M(8.0f), gl.M(44.0f), gl.M(44.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = pqb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = pqb.j0;
            }
            Paint paint = U0;
            float f3 = 21.33f;
            if (sc6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!sc6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - gl.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        zb6 zb6Var = this.b;
        if (zb6Var != null) {
            try {
                int v0 = pqb.v0(pqb.G6, this.a);
                zb6Var.g(pqb.p1(0.05f, v0), pqb.p1(0.15f, v0), pqb.p1(0.1f, v0), pqb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                yc4.g(e, true);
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
