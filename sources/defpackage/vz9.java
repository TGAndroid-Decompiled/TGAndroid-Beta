package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class vz9 extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public gm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final rtb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final w25 h;
    public final im0 n;
    public float r;
    public final z56 s;
    public final osa w;
    public by5 x;
    public FrameLayout y;

    public vz9(Context context, rtb rtbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = rtbVar;
        z56 z56Var = new z56((byte) 18, context, this);
        this.s = z56Var;
        z56Var.setOnClickListener(new ws8(this, (byte) 12));
        osa osaVar = new osa(context, null);
        this.w = osaVar;
        osaVar.setClipToPadding(false);
        z56Var.addView(osaVar, sye.e(-1, -1, 119));
        w25 w25Var = new w25();
        this.h = w25Var;
        im0 im0Var = new im0(w25Var, w25Var, w25Var);
        this.n = im0Var;
        im0Var.h = new yoc(z56Var);
        im0Var.i = z56Var;
        xt8 xt8Var = new xt8(this, (byte) 12);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(z56Var, xt8Var);
    }

    public static void d(iic iicVar) {
        ol.k2(new an9(iicVar, (byte) 2), 15.0f);
    }

    public final void a(Runnable runnable, boolean z) {
        float f;
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.r;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new o89(this, (byte) 12));
        this.O.addListener(new cx(this, z, runnable, (byte) 11));
        this.O.setInterpolator(j63.h);
        this.O.setDuration(350L);
        this.O.start();
    }

    public final void b() {
        super.dismiss();
    }

    public final void c() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        if (this.N) {
            return;
        }
        this.N = true;
        a(new en1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(by5 by5Var) {
        int i = wtb.E8;
        rtb rtbVar = this.b;
        by5Var.W(wtb.p1(0.06f, wtb.v0(i, rtbVar)));
        by5Var.T(this.n, h0e.k(rtbVar), false);
        this.x = by5Var;
        this.E = by5Var.F;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, sye.c(-2.0f, -2));
        this.w.addView(this.y, sye.c(-2.0f, -2));
    }

    public final void f(defpackage.ld2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz9.f(ld2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
    }

    @Override
    public final boolean isShowing() {
        return !this.N;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        z56 z56Var = this.s;
        setContentView(z56Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        ol.m(attributes);
        window.setAttributes(attributes);
        z56Var.setSystemUiVisibility(256);
        ol.k3(z56Var, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (!ol.L1(getContext())) {
            return;
        }
        super.show();
        d(new qn8(this, (byte) 15));
        a(null, true);
    }
}
