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
public final class ww9 extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public jl0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final kqb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final k05 h;
    public final ll0 n;
    public float r;
    public final f36 s;
    public final jpa w;
    public gv5 x;
    public FrameLayout y;

    public ww9(Context context, kqb kqbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = kqbVar;
        f36 f36Var = new f36((byte) 18, context, this);
        this.s = f36Var;
        f36Var.setOnClickListener(new up8(this, (byte) 12));
        jpa jpaVar = new jpa(context, null);
        this.w = jpaVar;
        jpaVar.setClipToPadding(false);
        f36Var.addView(jpaVar, que.e(-1, -1, 119));
        k05 k05Var = new k05();
        this.h = k05Var;
        ll0 ll0Var = new ll0(k05Var, k05Var, k05Var);
        this.n = ll0Var;
        ll0Var.h = new plc(f36Var);
        ll0Var.i = f36Var;
        gh9 gh9Var = new gh9(this, (byte) 5);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(f36Var, gh9Var);
    }

    public static void d(zec zecVar) {
        gl.k2(new ak9(zecVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new k69(this, (byte) 8));
        this.O.addListener(new qw(this, z, runnable, (byte) 11));
        this.O.setInterpolator(t43.h);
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
        a(new fm1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(gv5 gv5Var) {
        int i = pqb.E8;
        kqb kqbVar = this.b;
        gv5Var.W(pqb.p1(0.06f, pqb.v0(i, kqbVar)));
        gv5Var.T(this.n, awd.k(kqbVar), false);
        this.x = gv5Var;
        this.E = gv5Var.F;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, que.c(-2.0f, -2));
        this.w.addView(this.y, que.c(-2.0f, -2));
    }

    public final void f(defpackage.ec2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww9.f(ec2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        f36 f36Var = this.s;
        setContentView(f36Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        gl.m(attributes);
        window.setAttributes(attributes);
        f36Var.setSystemUiVisibility(256);
        gl.k3(f36Var, !pqb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
        d(new jl8(this, (byte) 14));
        a(null, true);
    }
}
