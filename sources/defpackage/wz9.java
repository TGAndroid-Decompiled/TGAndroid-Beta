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
public final class wz9 extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public hm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final stb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final y25 h;
    public final jm0 n;
    public float r;
    public final b66 s;
    public final psa w;
    public dy5 x;
    public FrameLayout y;

    public wz9(Context context, stb stbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = stbVar;
        b66 b66Var = new b66((byte) 18, context, this);
        this.s = b66Var;
        b66Var.setOnClickListener(new xs8(this, (byte) 12));
        psa psaVar = new psa(context, null);
        this.w = psaVar;
        psaVar.setClipToPadding(false);
        b66Var.addView(psaVar, sye.e(-1, -1, 119));
        y25 y25Var = new y25();
        this.h = y25Var;
        jm0 jm0Var = new jm0(y25Var, y25Var, y25Var);
        this.n = jm0Var;
        jm0Var.h = new zoc(b66Var);
        jm0Var.i = b66Var;
        yt8 yt8Var = new yt8(this, (byte) 12);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(b66Var, yt8Var);
    }

    public static void d(jic jicVar) {
        pl.l2(new bn9(jicVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new p89(this, (byte) 12));
        this.O.addListener(new dx(this, z, runnable, (byte) 11));
        this.O.setInterpolator(k63.h);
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
        a(new fn1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(dy5 dy5Var) {
        int i = wtb.E8;
        stb stbVar = this.b;
        dy5Var.W(wtb.p1(0.06f, wtb.v0(i, stbVar)));
        dy5Var.T(this.n, h0e.k(stbVar), false);
        this.x = dy5Var;
        this.E = dy5Var.F;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, sye.c(-2.0f, -2));
        this.w.addView(this.y, sye.c(-2.0f, -2));
    }

    public final void f(defpackage.md2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz9.f(md2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        b66 b66Var = this.s;
        setContentView(b66Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        pl.m(attributes);
        window.setAttributes(attributes);
        b66Var.setSystemUiVisibility(256);
        pl.l3(b66Var, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        super.show();
        d(new rn8(this, (byte) 15));
        a(null, true);
    }
}
