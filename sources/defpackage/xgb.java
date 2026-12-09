package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class xgb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public zb6 H;
    public xx9 I;
    public final int a;
    public final rcb b;
    public final u1 c;
    public final m91 d;
    public final ImageView e;
    public final vgb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final qb7 x;
    public final qb7 y;

    public xgb(Context context, final int i) {
        super(context, 2131755352);
        g83 g83Var = new g83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        rcb rcbVar = new rcb((byte) 1, context, this);
        this.b = rcbVar;
        rcbVar.setOnClickListener(new lra(this, (byte) 15));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        rcbVar.addView(u1Var, k1f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        ugb ugbVar = new ugb(this, context);
        ugbVar.setWillNotDraw(false);
        u1Var.addView(ugbVar, k1f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        ugbVar.addView(frameLayout, k1f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131744220, null));
        textView.setTextColor(-1);
        lu2.s(textView, 1, 18.0f);
        TextView l = js8.l(frameLayout, textView, k1f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(kh6.M0(2131744221, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, k1f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        m91 m91Var = new m91(this, context);
        this.d = m91Var;
        ugbVar.addView(m91Var, k1f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        m91Var.addView(imageView, k1f.e(-1, -1, 119));
        vgb vgbVar = new vgb(this, context, bm.p);
        this.f = vgbVar;
        m91Var.addView(vgbVar, k1f.e(-2, -2, 17));
        wz5 I = wz5.I(rcbVar, g83Var, rcbVar);
        qb7 qb7Var = new qb7(getContext(), 2131624142, kh6.M0(2131744231, null), 2131624141, kh6.M0(2131744230, null), g83Var);
        this.x = qb7Var;
        qb7Var.setOnClickListener(new View.OnClickListener(this) {
            public final xgb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                xgb xgbVar = this.b;
                switch (b) {
                    case 0:
                        zb6 zb6Var = xgbVar.H;
                        boolean z = zb6Var.f;
                        zb6Var.f = !z;
                        xgbVar.x.a(z, true);
                        xgbVar.f.b(i2, xgbVar.H, true);
                        return;
                    default:
                        zb6 zb6Var2 = xgbVar.H;
                        boolean z2 = zb6Var2.e;
                        zb6Var2.e = !z2;
                        xgbVar.y.a(z2, true);
                        xgbVar.f.b(i2, xgbVar.H, true);
                        return;
                }
            }
        });
        I.q(qb7Var);
        qb7 qb7Var2 = new qb7(context, 2131624091, kh6.M0(2131748634, null), 2131624088, kh6.M0(2131748633, null), g83Var);
        this.y = qb7Var2;
        qb7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final xgb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                xgb xgbVar = this.b;
                switch (b) {
                    case 0:
                        zb6 zb6Var = xgbVar.H;
                        boolean z = zb6Var.f;
                        zb6Var.f = !z;
                        xgbVar.x.a(z, true);
                        xgbVar.f.b(i2, xgbVar.H, true);
                        return;
                    default:
                        zb6 zb6Var2 = xgbVar.H;
                        boolean z2 = zb6Var2.e;
                        zb6Var2.e = !z2;
                        xgbVar.y.a(z2, true);
                        xgbVar.f.b(i2, xgbVar.H, true);
                        return;
                }
            }
        });
        I.q(qb7Var2);
        I.k();
        I.b(2131232367, kh6.M0(2131754203, null), new sgb(this, (byte) 2), false);
        I.b(2131232118, kh6.M0(2131751319, null), new sgb(this, (byte) 3), true);
        u1Var.addView(I.H, k1f.p(-2, -2, 0.0f, 85));
        rcbVar.setFitsSystemWindows(true);
        rcbVar.setOnApplyWindowInsetsListener(new wgb(this));
    }

    public final void a(boolean z, sgb sgbVar) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.E;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new y8a(this, (byte) 28));
        this.F.addListener(new nx(this, z, sgbVar, (byte) 13));
        this.F.setInterpolator(t63.h);
        ValueAnimator valueAnimator2 = this.F;
        if (z) {
            j = 420;
        } else {
            j = 320;
        }
        valueAnimator2.setDuration(j);
        this.F.start();
    }

    public final void b() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        if (this.G) {
            return;
        }
        xx9 xx9Var = this.I;
        if (xx9Var != null) {
            xx9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new sgb(this, (byte) 1));
        this.b.invalidate();
    }

    @Override
    public final boolean isShowing() {
        return !this.G;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        rcb rcbVar = this.b;
        setContentView(rcbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        rcbVar.setSystemUiVisibility(256);
        bm.m3(rcbVar, !nwb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        bm.m2(new xx9(this, (byte) 15), 14.0f);
        a(true, null);
    }
}
