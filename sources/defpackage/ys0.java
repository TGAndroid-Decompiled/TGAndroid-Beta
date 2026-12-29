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

    public ys0(int i, ule uleVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        r8b r8bVar = new r8b(context, 70, 0);
        frameLayout.addView(r8bVar, euh.c(-1.0f, -1));
        ly4 ly4Var = new ly4(context, 1, 2);
        this.c = ly4Var;
        by4 by4Var = ly4Var.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        ly4Var.setStarParticlesView(r8bVar);
        frameLayout.addView(ly4Var, euh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ly4Var.setPaused(false);
        z8b z8bVar = new z8b(i, uleVar, context);
        this.d = z8bVar;
        u0i.a(z8bVar);
        z8bVar.setOnClickListener(new yka(this, (byte) 14));
        frameLayout.addView(z8bVar, euh.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, euh.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        eu2.t(textView, 1, 20.0f);
        int i2 = yle.d5;
        ane.X(textView, i2, uleVar);
        textView.setGravity(17);
        addView(textView, euh.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, i2, uleVar);
        textView2.setGravity(17);
        addView(textView2, euh.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                sn snVar = (sn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(yle.u0(yle.U6, (ule) this.b));
                ch9 ch9Var = (ch9) this.c;
                float f = 1.0f;
                if (ch9Var != null) {
                    if (!ch9Var.canScrollVertically(1)) {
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
        addView(frameLayout, euh.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        addView(textView, euh.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        od6 od6Var = new od6(context, null);
        this.c = od6Var;
        od6Var.setTextSize(1, 14.0f);
        od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        od6Var.setGravity(1);
        addView(od6Var, euh.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, euh.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ys0(Context context, ule uleVar) {
        super(context);
        setPadding(nm.M(24.0f), nm.M(21.0f), nm.M(24.0f), nm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = yle.s6;
        ane.X(textView, i, uleVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, euh.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        vb vbVar = new vb(context, true, uleVar, (byte) 2);
        this.c = vbVar;
        vbVar.setMinWidth(nm.M(200.0f));
        vbVar.i(fj6.M0(2131746248, null), false, true);
        addView(vbVar, euh.r(-2, 44, 17));
        xs0 xs0Var = new xs0(context, uleVar, (byte) 0);
        this.d = xs0Var;
        ane.X(xs0Var, i, uleVar);
        xs0Var.setText(fj6.M0(2131746234, null));
        xs0Var.setTextSize(1, 14.0f);
        xs0Var.setTextAlignment(4);
        xs0Var.setGravity(17);
        xs0Var.setTypeface(nm.o());
        addView(xs0Var, euh.t(165, -2, 17, 0, 17, 0, 12));
        w61 w61Var = new w61(uleVar, context, false);
        this.e = w61Var;
        w61Var.setMinWidth(nm.M(200.0f));
        addView(w61Var, euh.r(-2, 44, 17));
    }

    public ys0(Context context, ule uleVar, ch9 ch9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new sn(this);
        this.b = uleVar;
        this.c = ch9Var;
    }
}
