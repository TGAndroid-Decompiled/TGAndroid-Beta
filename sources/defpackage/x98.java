package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class x98 extends FrameLayout implements rle {
    public boolean a;
    public int b;
    public final int c;
    public final ule d;
    public final FrameLayout e;
    public final cg0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public x98(int i, ule uleVar, Context context) {
        super(context);
        this.c = i;
        this.d = uleVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, euh.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.f = cg0Var;
        cg0Var.setImageResource(2131232047);
        a();
        frameLayout.addView(cg0Var, euh.e(36, 36, 17));
        TextView b = s3i.b(context, 15.0f, yle.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, euh.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = yle.s6;
        TextView b2 = s3i.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, euh.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        ane.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, -1);
        wme M = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, uleVar);
        addView(imageView, euh.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = yle.q1(0.3f, yle.u0(yle.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = yle.V0(this.d);
            if (V0 == null) {
                V0 = yle.h0;
            }
            Paint paint = V0;
            float f2 = 72.0f;
            if (fj6.a0) {
                f = 0.0f;
            } else {
                f = 72.0f;
            }
            float M = nm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fj6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - nm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        cg0 cg0Var;
        int q1;
        try {
            if (this.a && (cg0Var = this.f) != null && (q1 = yle.q1(0.3f, yle.u0(yle.A6, this.d))) != this.b) {
                this.b = q1;
                cg0Var.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
