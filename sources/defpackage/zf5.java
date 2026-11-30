package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zf5 extends oy0 {
    public final byte S1 = 2;
    public final LinearLayout T1;
    public jdc U1;

    public zf5(Activity activity, trb trbVar, fp9 fp9Var) {
        super(activity, null, false, false, trbVar);
        int i;
        J();
        this.u1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = xrb.Fi;
        paint.setColor(xrb.v0(i2, trbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.T1 = linearLayout;
        linearLayout.setPadding(hl.M(6.0f) + this.u0, 0, hl.M(6.0f) + this.u0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = xrb.K(hl.M(80.0f), xrb.v0(i2, trbVar));
        rsb M = vsb.M(i2);
        imageView.setBackground(K);
        vsb.j(imageView, K, M, null, trbVar);
        frameLayout.addView(imageView, rwe.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(xd6.M0(2131745545, null));
        textView.setTypeface(hl.o());
        int i3 = xrb.G6;
        vsb.X(textView, i3, trbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, rwe.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(xd6.M0(2131745546, null));
        vsb.X(textView2, i3, trbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, rwe.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new xu8(this, activity, 2131231867, xd6.M0(2131745553, null), (CharSequence) xd6.M0(2131745554, null)), rwe.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = wec.h(this.a).p();
        String M0 = xd6.M0(2131745550, null);
        if (p) {
            i = 2131745551;
        } else {
            i = 2131745552;
        }
        linearLayout.addView(new xu8(this, activity, 2131231814, M0, (CharSequence) hl.E2(hl.O2(xd6.M0(i, null), -1, 0, new bu6(this, p, fp9Var, (byte) 21), null), true)), rwe.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        vsb.h(xrb.d7, trbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(hl.M(24.0f), hl.M(20.0f), hl.M(24.0f), hl.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(xd6.M0(2131745547, null));
        textView3.setTypeface(hl.o());
        vsb.X(textView3, i3, trbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, rwe.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder H2 = hl.H2(hl.T2(xd6.M0(2131745548, null)), hl.E2(hl.O2(xd6.M0(2131745549, null), -1, 0, new j99(this, (byte) 26), null), true), "%1$s");
        v86 v86Var = new v86(activity, null);
        v86Var.setText(H2);
        vsb.X(v86Var, i3, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        v86Var.setTextSize(1, 14.0f);
        v86Var.setGravity(1);
        v86Var.setLineSpacing(hl.M(2.0f), 1.0f);
        linearLayout.addView(v86Var, rwe.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        vsb.X(textView4, xrb.Ji, trbVar);
        textView4.setTypeface(hl.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(xd6.M0(2131745544, null));
        hf0 e = prb.e(xrb.v0(i2, trbVar), 24.0f);
        rsb M2 = vsb.M(i2);
        rsb e2 = vsb.e(i2);
        textView4.setBackground(e);
        vsb.j(textView4, e, M2, e2, trbVar);
        textView4.setOnClickListener(new cr8(this, (byte) 14));
        linearLayout.addView(textView4, rwe.t(-1, 48, 0, 14, 22, 14, 14));
        this.U1.O(false);
    }

    public static wu8 Z0(Activity activity, TLObject tLObject, int i) {
        wu8 wu8Var = new wu8(activity);
        wu8Var.setRoundRadius(i / 2);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(tLObject);
        wu8Var.setImageDrawable(rb0Var);
        wu8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return wu8Var;
    }

    public static zf5 a1(Context context, e eVar, trb trbVar, y0 y0Var) {
        zf5 zf5Var = new zf5(context, trbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(zf5Var);
            }
            return zf5Var;
        }
        zf5Var.show();
        return zf5Var;
    }

    public static void b1(cv1 cv1Var, trb trbVar, Context context) {
        a1(context, cv1Var, trbVar, null);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        switch (this.S1) {
            case 0:
                jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new iv4(this, (byte) 10), this.J0);
                this.U1 = jdcVar;
                jdcVar.r = false;
                return jdcVar;
            case 1:
                jdc jdcVar2 = new jdc(ra9Var, getContext(), this.a, 0, true, new wl8(this, (byte) 11), this.J0);
                this.U1 = jdcVar2;
                return jdcVar2;
            case 2:
                jdc jdcVar3 = new jdc(ra9Var, getContext(), this.a, 0, true, new wl8(this, (byte) 16), this.J0);
                this.U1 = jdcVar3;
                return jdcVar3;
            default:
                t74 t74Var = new t74(ra9Var, getContext(), this.a, 0, true, new u82(this, (byte) 28), this.J0, (byte) 0);
                this.U1 = t74Var;
                return t74Var;
        }
    }

    @Override
    public final CharSequence K0() {
        switch (this.S1) {
            case 0:
                return "";
            case 1:
                return xd6.M0(2131754939, null);
            case 2:
                return xd6.M0(2131754939, null);
            default:
                return xd6.M0(2131750817, null);
        }
    }

    public zf5(Context context) {
        super(context, null, false, false, null);
        this.u1 = 0.1f;
        J();
        ra9 ra9Var = this.n1;
        int i = this.u0;
        ra9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        o2b o2bVar = new o2b(context, 70, 0);
        frameLayout.addView(o2bVar, rwe.c(-1.0f, -1));
        ku4 ku4Var = new ku4(context, 1, 2);
        au4 au4Var = ku4Var.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        ku4Var.setStarParticlesView(o2bVar);
        frameLayout.addView(ku4Var, rwe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ku4Var.setPaused(false);
        linearLayout.addView(frameLayout, rwe.c(150.0f, -1));
        TextView textView = new TextView(context);
        ls2.s(textView, 1, 20.0f);
        int i2 = xrb.j5;
        vsb.X(textView, i2, this.J0);
        jl9.p(textView, 17, null, 2131750817);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        vsb.X(m, i2, this.J0);
        jl9.p(m, 17, null, 2131750816);
        linearLayout.addView(m, rwe.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        d51 d51Var = new d51(this.J0, context, true);
        d51Var.i(xd6.M0(2131750826, null), false, true);
        d51Var.setOnClickListener(new yh3(this, (byte) 9));
        frameLayout2.addView(d51Var, rwe.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.u0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        vsb.h(xrb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, rwe.e(-1, -2, 87));
        ((t74) this.U1).O(false);
    }

    public zf5(Activity activity, trb trbVar, TLRPC.User user, TLObject tLObject, rd2 rd2Var) {
        super(activity, null, false, false, 1, trbVar);
        J();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        wu8 Z0 = Z0(activity, user, hl.M(60.0f));
        wu8 Z02 = Z0(activity, tLObject, hl.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232064);
        vsb.s(imageView, xrb.z6, trbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(Z0, rwe.o(60, 60));
        linearLayout2.addView(imageView, rwe.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(Z02, rwe.o(60, 60));
        frameLayout.addView(linearLayout2, rwe.e(-2, -2, 17));
        linearLayout.addView(frameLayout, rwe.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setText(xd6.M0(2131749115, null));
        textView.setTextSize(1, 20.0f);
        int i = xrb.G6;
        vsb.X(textView, i, trbVar);
        linearLayout.addView(textView, rwe.t(-1, -2, 17, 20, 0, 20, 6));
        String t = ig3.t(user);
        String t2 = ig3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        jl9.q(null, null, 2131749116, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, i, trbVar);
        textView2.setLineSpacing(hl.M(2.66f), 1.0f);
        linearLayout.addView(textView2, rwe.t(-1, -2, 17, 24, 0, 24, 29));
        d51 d51Var = new d51(trbVar, activity, true);
        d51Var.f();
        d51Var.i(xd6.a0(null, null, 2131749114, t2), false, true);
        d51Var.setOnClickListener(new ve3(this, rd2Var, (byte) 26));
        linearLayout.addView(d51Var, rwe.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        d51 d51Var2 = new d51(trbVar, activity, true);
        d51Var2.f();
        d51Var2.e();
        d51Var2.i(xd6.a0(null, null, 2131749117, t), false, true);
        d51Var2.setOnClickListener(new uc5(this, (byte) 7));
        linearLayout.addView(d51Var2, rwe.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        ra9 ra9Var = this.n1;
        int i2 = this.u0;
        ra9Var.setPadding(i2, 0, i2, 0);
        this.U1.O(false);
    }

    public zf5(Context context, trb trbVar, y0 y0Var) {
        super(context, null, false, false, trbVar);
        trb trbVar2;
        J();
        this.u1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setPadding(hl.M(6.0f) + this.u0, 0, hl.M(6.0f) + this.u0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new h66(context, context), rwe.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        vsb.s(imageView, xrb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = xrb.i6;
        imageView.setBackground(xrb.f0(xrb.v0(i, trbVar), 1, -1));
        imageView.setContentDescription(xd6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final zf5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zf5 zf5Var = this.b;
                switch (b) {
                    case 0:
                        zf5Var.dismiss();
                        return;
                    default:
                        zf5Var.dismiss();
                        n01.u(zf5Var.getContext(), xd6.M0(2131746337, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, rwe.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(xd6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            vsb.s(imageView2, xrb.r5, null, PorterDuff.Mode.SRC_ATOP);
            hf0 f0 = xrb.f0(xrb.w0(null, i, false), 1, -1);
            rsb M = vsb.M(i);
            imageView2.setBackground(f0);
            vsb.j(imageView2, f0, null, M, null);
            trbVar2 = trbVar;
            imageView2.setOnClickListener(new cg(this, y0Var, trbVar, imageView2, (byte) 16));
            frameLayout.addView(imageView2, rwe.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            trbVar2 = trbVar;
        }
        linearLayout.addView(frameLayout, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131754335, null));
        textView.setTypeface(hl.o());
        vsb.X(textView, xrb.G6, trbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, rwe.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = xd6.M0(2131754337, null);
        int i2 = xrb.q6;
        linearLayout.addView(new xu8(this, context, 2131230864, xd6.M0(2131754336, null), hl.O2(M0, i2, 0, new Runnable(this) {
            public final zf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                zf5 zf5Var = this.b;
                switch (b) {
                    case 0:
                        zf5Var.dismiss();
                        n01.u(zf5Var.getContext(), xd6.M0(2131746502, null));
                        return;
                    default:
                        zf5Var.dismiss();
                        n01.u(zf5Var.getContext(), xd6.M0(2131746337, null));
                        return;
                }
            }
        }, null)), rwe.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new xu8(this, context, 2131230866, xd6.M0(2131754338, null), xd6.M0(2131754339, null)), rwe.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new xu8(this, context, 2131230865, xd6.M0(2131754340, null), hl.O2(xd6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final zf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                zf5 zf5Var = this.b;
                switch (b) {
                    case 0:
                        zf5Var.dismiss();
                        n01.u(zf5Var.getContext(), xd6.M0(2131746502, null));
                        return;
                    default:
                        zf5Var.dismiss();
                        n01.u(zf5Var.getContext(), xd6.M0(2131746337, null));
                        return;
                }
            }
        }, null)), rwe.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        ii9 ii9Var = new ii9(context, trbVar2, fArr);
        d51 i3 = irb.i(24, trbVar2, context, true);
        i3.i(xd6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final zf5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zf5 zf5Var = this.b;
                switch (b) {
                    case 0:
                        zf5Var.dismiss();
                        return;
                    default:
                        zf5Var.dismiss();
                        n01.u(zf5Var.getContext(), xd6.M0(2131746337, null));
                        return;
                }
            }
        });
        ii9Var.addView(i3, rwe.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.u0;
        ii9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(ii9Var, rwe.e(-1, 84, 87));
        ra9 ra9Var = this.n1;
        ra9Var.setPadding(ra9Var.getPaddingLeft(), this.n1.getPaddingTop(), this.n1.getPaddingRight(), hl.M(76.0f));
        this.n1.setClipToPadding(false);
        h98 h98Var = new h98(this, fArr, ii9Var, (byte) 25);
        this.n1.j(new jc8(h98Var, (byte) 14));
        this.n1.addOnLayoutChangeListener(new rk1(h98Var, (byte) 5));
        this.U1.O(false);
    }
}
