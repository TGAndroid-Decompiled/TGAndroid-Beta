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
public final class y49 extends LinearLayout implements rle {
    public final ule a;
    public final uh6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public y49(Context context, ule uleVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = uleVar;
        setOrientation(1);
        uh6 uh6Var = new uh6();
        this.b = uh6Var;
        int i6 = yle.A6;
        int u0 = yle.u0(i6, uleVar);
        uh6Var.g(yle.q1(0.05f, u0), yle.q1(0.15f, u0), yle.q1(0.1f, u0), yle.q1(0.3f, u0));
        uh6Var.j(4.0f);
        uh6Var.x.setStrokeWidth(nm.M(1.0f));
        imageReceiver.o0(nm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        ane.X(textView, i6, uleVar);
        textView.setTextSize(1, 16.0f);
        boolean z = fj6.a0;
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
        addView(textView, euh.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(fj6.a0 ? 5 : 3);
        nu8.y(textView2, yle.t6, uleVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = fj6.a0;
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
        addView(textView2, euh.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(hub hubVar, boolean z) {
        if (hubVar != null) {
            this.d.setText(hubVar.address);
            k3c k3cVar = hubVar.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (k3cVar != null) {
                imageReceiver.a0(au5.p(wyf.b(hubVar.geo_point, nm.M(44.0f), nm.M(44.0f), 15, Math.min(2, (int) Math.ceil(nm.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.e0(null);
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
        if (fj6.a0) {
            width = nm.M(16.0f);
        } else {
            width = getWidth() - nm.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(f2, nm.M(8.0f), nm.M(44.0f), nm.M(44.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = yle.V0(this.a);
            if (V0 == null) {
                V0 = yle.h0;
            }
            Paint paint = V0;
            float f3 = 21.33f;
            if (fj6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = nm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!fj6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - nm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        uh6 uh6Var = this.b;
        if (uh6Var != null) {
            try {
                int u0 = yle.u0(yle.A6, this.a);
                uh6Var.g(yle.q1(0.05f, u0), yle.q1(0.15f, u0), yle.q1(0.1f, u0), yle.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                ug4.g(e, true);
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
