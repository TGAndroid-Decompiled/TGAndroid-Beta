package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ys0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public ys0(int i, wie wieVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        y6b y6bVar = new y6b(context, 70, 0);
        frameLayout.addView(y6bVar, nqh.c(-1.0f, -1));
        ky4 ky4Var = new ky4(context, 1, 2);
        this.c = ky4Var;
        ay4 ay4Var = ky4Var.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        ky4Var.setStarParticlesView(y6bVar);
        frameLayout.addView(ky4Var, nqh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ky4Var.setPaused(false);
        g7b g7bVar = new g7b(i, wieVar, context);
        this.d = g7bVar;
        cxh.a(g7bVar);
        g7bVar.setOnClickListener(new dja(this, (byte) 14));
        frameLayout.addView(g7bVar, nqh.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, nqh.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        du2.t(textView, 1, 20.0f);
        int i2 = aje.d5;
        cke.X(textView, i2, wieVar);
        textView.setGravity(17);
        addView(textView, nqh.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, i2, wieVar);
        textView2.setGravity(17);
        addView(textView2, nqh.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                sn snVar = (sn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(aje.u0(aje.U6, (wie) this.b));
                kf9 kf9Var = (kf9) this.c;
                float f = 1.0f;
                if (kf9Var != null) {
                    if (!kf9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (snVar.f(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (snVar.f(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), nm.i1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public ys0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, nqh.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        addView(textView, nqh.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        kd6 kd6Var = new kd6(context, null);
        this.c = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        kd6Var.setGravity(1);
        addView(kd6Var, nqh.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, nqh.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ys0(Context context, wie wieVar) {
        super(context);
        setPadding(nm.M(24.0f), nm.M(21.0f), nm.M(24.0f), nm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = aje.s6;
        cke.X(textView, i, wieVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, nqh.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        vb vbVar = new vb(context, true, wieVar, (byte) 2);
        this.c = vbVar;
        vbVar.setMinWidth(nm.M(200.0f));
        vbVar.i(ki6.M0(2131746281, null), false, true);
        addView(vbVar, nqh.r(-2, 44, 17));
        xs0 xs0Var = new xs0(context, wieVar, (byte) 0);
        this.d = xs0Var;
        cke.X(xs0Var, i, wieVar);
        xs0Var.setText(ki6.M0(2131746267, null));
        xs0Var.setTextSize(1, 14.0f);
        xs0Var.setTextAlignment(4);
        xs0Var.setGravity(17);
        xs0Var.setTypeface(nm.o());
        addView(xs0Var, nqh.t(165, -2, 17, 0, 17, 0, 12));
        v61 v61Var = new v61(wieVar, context, false);
        this.e = v61Var;
        v61Var.setMinWidth(nm.M(200.0f));
        addView(v61Var, nqh.r(-2, 44, 17));
    }

    public ys0(Context context, wie wieVar, kf9 kf9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new sn(this);
        this.b = wieVar;
        this.c = kf9Var;
    }
}
