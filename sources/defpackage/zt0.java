package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zt0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public zt0(int i, z6c z6cVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        jhb jhbVar = new jhb(context, 70, 0);
        frameLayout.addView(jhbVar, eff.c(-1.0f, -1));
        o25 o25Var = new o25(context, 1, 2);
        this.c = o25Var;
        e25 e25Var = o25Var.b;
        e25Var.z = d7c.Ok;
        e25Var.A = d7c.Pk;
        e25Var.b();
        o25Var.setStarParticlesView(jhbVar);
        frameLayout.addView(o25Var, eff.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        o25Var.setPaused(false);
        shb shbVar = new shb(i, z6cVar, context);
        this.d = shbVar;
        slf.a(shbVar);
        shbVar.setOnClickListener(new usa(this, (byte) 14));
        frameLayout.addView(shbVar, eff.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, eff.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        yw2.t(textView, 1, 20.0f);
        int i2 = d7c.d5;
        f8c.X(textView, i2, z6cVar);
        textView.setGravity(17);
        addView(textView, eff.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, i2, z6cVar);
        textView2.setGravity(17);
        addView(textView2, eff.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                io ioVar = (io) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(d7c.u0(d7c.U6, (z6c) this.b));
                un9 un9Var = (un9) this.c;
                float f = 1.0f;
                if (un9Var != null) {
                    if (!un9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (ioVar.f(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (ioVar.f(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), cn.i1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public zt0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, eff.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        addView(textView, eff.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        tj6 tj6Var = new tj6(context, null);
        this.c = tj6Var;
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        tj6Var.setGravity(1);
        addView(tj6Var, eff.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, eff.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public zt0(Context context, z6c z6cVar) {
        super(context);
        setPadding(cn.M(24.0f), cn.M(21.0f), cn.M(24.0f), cn.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = d7c.s6;
        f8c.X(textView, i, z6cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, eff.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, z6cVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(cn.M(200.0f));
        xbVar.i(uo6.M0(2131746281, null), false, true);
        addView(xbVar, eff.r(-2, 44, 17));
        w8 w8Var = new w8(context, z6cVar);
        this.d = w8Var;
        f8c.X(w8Var, i, z6cVar);
        w8Var.setText(uo6.M0(2131746267, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(cn.o());
        addView(w8Var, eff.t(165, -2, 17, 0, 17, 0, 12));
        d81 d81Var = new d81(z6cVar, context, false);
        this.e = d81Var;
        d81Var.setMinWidth(cn.M(200.0f));
        addView(d81Var, eff.r(-2, 44, 17));
    }

    public zt0(Context context, z6c z6cVar, un9 un9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new io(this);
        this.b = z6cVar;
        this.c = un9Var;
    }
}
