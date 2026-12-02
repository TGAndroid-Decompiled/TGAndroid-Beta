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
    public final stb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final x25 h;
    public final im0 n;
    public float r;
    public final a66 s;
    public final psa w;
    public cy5 x;
    public FrameLayout y;

    public wz9(Context context, stb stbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = stbVar;
        a66 a66Var = new a66((byte) 18, context, this);
        this.s = a66Var;
        a66Var.setOnClickListener(new xs8(this, (byte) 12));
        psa psaVar = new psa(context, null);
        this.w = psaVar;
        psaVar.setClipToPadding(false);
        a66Var.addView(psaVar, tye.e(-1, -1, 119));
        x25 x25Var = new x25();
        this.h = x25Var;
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        this.n = im0Var;
        im0Var.h = new zoc(a66Var);
        im0Var.i = a66Var;
        yt8 yt8Var = new yt8(this, (byte) 12);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(a66Var, yt8Var);
    }

    public static void d(jic jicVar) {
        ol.k2(new bn9(jicVar, (byte) 2), 15.0f);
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

    public final void e(cy5 cy5Var) {
        int i = xtb.E8;
        stb stbVar = this.b;
        cy5Var.W(xtb.p1(0.06f, xtb.v0(i, stbVar)));
        cy5Var.T(this.n, i0e.k(stbVar), false);
        this.x = cy5Var;
        this.E = cy5Var.F;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, tye.c(-2.0f, -2));
        this.w.addView(this.y, tye.c(-2.0f, -2));
    }

    public final void f(defpackage.ld2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz9.f(ld2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        a66 a66Var = this.s;
        setContentView(a66Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        ol.m(attributes);
        window.setAttributes(attributes);
        a66Var.setSystemUiVisibility(256);
        ol.k3(a66Var, !xtb.I.o());
    }

    @Override
    public final void show() {
        if (!ol.L1(getContext())) {
            return;
        }
        super.show();
        d(new rn8(this, (byte) 15));
        a(null, true);
    }
}
