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
public final class wg5 extends zy0 {
    public final byte O1 = 2;
    public final LinearLayout P1;
    public qec Q1;

    public wg5(Activity activity, atb atbVar, ko9 ko9Var) {
        super(activity, null, false, false, atbVar);
        int i;
        G();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = etb.Fi;
        paint.setColor(etb.v0(i2, atbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(gl.M(6.0f) + this.s0, 0, gl.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = etb.K(gl.M(80.0f), etb.v0(i2, atbVar));
        ytb M = cub.M(i2);
        imageView.setBackground(K);
        cub.j(imageView, K, M, null, atbVar);
        frameLayout.addView(imageView, vxe.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(ue6.M0(2131745540, null));
        textView.setTypeface(gl.o());
        int i3 = etb.G6;
        cub.X(textView, i3, atbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, vxe.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(ue6.M0(2131745541, null));
        cub.X(textView2, i3, atbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, vxe.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new bw8(this, activity, 2131231867, ue6.M0(2131745548, null), (CharSequence) ue6.M0(2131745549, null)), vxe.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = dgc.h(this.a).p();
        String M0 = ue6.M0(2131745545, null);
        if (p) {
            i = 2131745546;
        } else {
            i = 2131745547;
        }
        linearLayout.addView(new bw8(this, activity, 2131231814, M0, (CharSequence) gl.E2(gl.O2(ue6.M0(i, null), -1, 0, new yu6(this, p, ko9Var, (byte) 21), null), true)), vxe.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        cub.h(etb.d7, atbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(gl.M(24.0f), gl.M(20.0f), gl.M(24.0f), gl.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(ue6.M0(2131745542, null));
        textView3.setTypeface(gl.o());
        cub.X(textView3, i3, atbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, vxe.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder H2 = gl.H2(gl.T2(ue6.M0(2131745543, null)), gl.E2(gl.O2(ue6.M0(2131745544, null), -1, 0, new n0a(this, (byte) 0), null), true), "%1$s");
        t96 t96Var = new t96(activity, null);
        t96Var.setText(H2);
        cub.X(t96Var, i3, atbVar);
        cub.G(t96Var, etb.Xc, atbVar);
        t96Var.setTextSize(1, 14.0f);
        t96Var.setGravity(1);
        t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(t96Var, vxe.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        cub.X(textView4, etb.Ji, atbVar);
        textView4.setTypeface(gl.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(ue6.M0(2131745539, null));
        rf0 e = wsb.e(etb.v0(i2, atbVar), 24.0f);
        ytb M2 = cub.M(i2);
        ytb e2 = cub.e(i2);
        textView4.setBackground(e);
        cub.j(textView4, e, M2, e2, atbVar);
        textView4.setOnClickListener(new is8(this, (byte) 14));
        linearLayout.addView(textView4, vxe.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static aw8 T0(Activity activity, TLObject tLObject, int i) {
        aw8 aw8Var = new aw8(activity);
        aw8Var.setRoundRadius(i / 2);
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.k(tLObject);
        aw8Var.setImageDrawable(bc0Var);
        aw8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return aw8Var;
    }

    public static wg5 U0(Context context, e eVar, atb atbVar, y0 y0Var) {
        wg5 wg5Var = new wg5(context, atbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(wg5Var);
            }
            return wg5Var;
        }
        wg5Var.show();
        return wg5Var;
    }

    public static void V0(ov1 ov1Var, atb atbVar, Context context) {
        U0(context, ov1Var, atbVar, null);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        switch (this.O1) {
            case 0:
                qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new ew4(this, (byte) 10), this.H0);
                this.Q1 = qecVar;
                qecVar.r = false;
                return qecVar;
            case 1:
                qec qecVar2 = new qec(ub9Var, getContext(), this.a, 0, true, new cn8(this, (byte) 11), this.H0);
                this.Q1 = qecVar2;
                return qecVar2;
            case 2:
                qec qecVar3 = new qec(ub9Var, getContext(), this.a, 0, true, new cn8(this, (byte) 16), this.H0);
                this.Q1 = qecVar3;
                return qecVar3;
            default:
                o84 o84Var = new o84(ub9Var, getContext(), this.a, 0, true, new o92(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = o84Var;
                return o84Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return ue6.M0(2131754939, null);
            case 2:
                return ue6.M0(2131754939, null);
            default:
                return ue6.M0(2131750817, null);
        }
    }

    public wg5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        G();
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        t3b t3bVar = new t3b(context, 70, 0);
        frameLayout.addView(t3bVar, vxe.c(-1.0f, -1));
        gv4 gv4Var = new gv4(context, 1, 2);
        wu4 wu4Var = gv4Var.b;
        wu4Var.z = etb.Wk;
        wu4Var.A = etb.Xk;
        wu4Var.b();
        gv4Var.setStarParticlesView(t3bVar);
        frameLayout.addView(gv4Var, vxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        gv4Var.setPaused(false);
        linearLayout.addView(frameLayout, vxe.c(150.0f, -1));
        TextView textView = new TextView(context);
        et2.s(textView, 1, 20.0f);
        int i2 = etb.j5;
        cub.X(textView, i2, this.H0);
        nm9.p(textView, 17, null, 2131750817);
        TextView m = zo8.m(linearLayout, textView, vxe.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        cub.X(m, i2, this.H0);
        nm9.p(m, 17, null, 2131750816);
        linearLayout.addView(m, vxe.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        o51 o51Var = new o51(this.H0, context, true);
        o51Var.i(ue6.M0(2131750826, null), false, true);
        o51Var.setOnClickListener(new ri3(this, (byte) 9));
        frameLayout2.addView(o51Var, vxe.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        cub.h(etb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, vxe.e(-1, -2, 87));
        ((o84) this.Q1).O(false);
    }

    public wg5(Activity activity, atb atbVar, TLRPC.User user, TLObject tLObject, le2 le2Var) {
        super(activity, null, false, false, 1, atbVar);
        G();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        aw8 T0 = T0(activity, user, gl.M(60.0f));
        aw8 T02 = T0(activity, tLObject, gl.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232064);
        cub.s(imageView, etb.z6, atbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, vxe.o(60, 60));
        linearLayout2.addView(imageView, vxe.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, vxe.o(60, 60));
        frameLayout.addView(linearLayout2, vxe.e(-2, -2, 17));
        linearLayout.addView(frameLayout, vxe.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setText(ue6.M0(2131749115, null));
        textView.setTextSize(1, 20.0f);
        int i = etb.G6;
        cub.X(textView, i, atbVar);
        linearLayout.addView(textView, vxe.t(-1, -2, 17, 20, 0, 20, 6));
        String t = bh3.t(user);
        String t2 = bh3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        nm9.q(null, null, 2131749116, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        cub.X(textView2, i, atbVar);
        textView2.setLineSpacing(gl.M(2.66f), 1.0f);
        linearLayout.addView(textView2, vxe.t(-1, -2, 17, 24, 0, 24, 29));
        o51 o51Var = new o51(atbVar, activity, true);
        o51Var.f();
        o51Var.i(ue6.a0(null, null, 2131749114, t2), false, true);
        o51Var.setOnClickListener(new pf3(this, le2Var, (byte) 26));
        linearLayout.addView(o51Var, vxe.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        o51 o51Var2 = new o51(atbVar, activity, true);
        o51Var2.f();
        o51Var2.e();
        o51Var2.i(ue6.a0(null, null, 2131749117, t), false, true);
        o51Var2.setOnClickListener(new sd5(this, (byte) 7));
        linearLayout.addView(o51Var2, vxe.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        ub9 ub9Var = this.j1;
        int i2 = this.s0;
        ub9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public wg5(Context context, atb atbVar, y0 y0Var) {
        super(context, null, false, false, atbVar);
        atb atbVar2;
        G();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(gl.M(6.0f) + this.s0, 0, gl.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new d76(context, context), vxe.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        cub.s(imageView, etb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = etb.i6;
        imageView.setBackground(etb.f0(etb.v0(i, atbVar), 1, -1));
        imageView.setContentDescription(ue6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final wg5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wg5 wg5Var = this.b;
                switch (b) {
                    case 0:
                        wg5Var.dismiss();
                        return;
                    default:
                        wg5Var.dismiss();
                        y01.u(wg5Var.getContext(), ue6.M0(2131746332, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, vxe.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(ue6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            cub.s(imageView2, etb.r5, null, PorterDuff.Mode.SRC_ATOP);
            rf0 f0 = etb.f0(etb.w0(null, i, false), 1, -1);
            ytb M = cub.M(i);
            imageView2.setBackground(f0);
            cub.j(imageView2, f0, null, M, null);
            atbVar2 = atbVar;
            imageView2.setOnClickListener(new bg(this, y0Var, atbVar, imageView2, (byte) 16));
            frameLayout.addView(imageView2, vxe.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            atbVar2 = atbVar;
        }
        linearLayout.addView(frameLayout, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131754335, null));
        textView.setTypeface(gl.o());
        cub.X(textView, etb.G6, atbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, vxe.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = ue6.M0(2131754337, null);
        int i2 = etb.q6;
        linearLayout.addView(new bw8(this, context, 2131230864, ue6.M0(2131754336, null), gl.O2(M0, i2, 0, new Runnable(this) {
            public final wg5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wg5 wg5Var = this.b;
                switch (b) {
                    case 0:
                        wg5Var.dismiss();
                        y01.u(wg5Var.getContext(), ue6.M0(2131746497, null));
                        return;
                    default:
                        wg5Var.dismiss();
                        y01.u(wg5Var.getContext(), ue6.M0(2131746332, null));
                        return;
                }
            }
        }, null)), vxe.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new bw8(this, context, 2131230866, ue6.M0(2131754338, null), ue6.M0(2131754339, null)), vxe.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new bw8(this, context, 2131230865, ue6.M0(2131754340, null), gl.O2(ue6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final wg5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wg5 wg5Var = this.b;
                switch (b) {
                    case 0:
                        wg5Var.dismiss();
                        y01.u(wg5Var.getContext(), ue6.M0(2131746497, null));
                        return;
                    default:
                        wg5Var.dismiss();
                        y01.u(wg5Var.getContext(), ue6.M0(2131746332, null));
                        return;
                }
            }
        }, null)), vxe.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        mj9 mj9Var = new mj9(context, atbVar2, fArr);
        o51 i3 = psb.i(24, atbVar2, context, true);
        i3.i(ue6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final wg5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wg5 wg5Var = this.b;
                switch (b) {
                    case 0:
                        wg5Var.dismiss();
                        return;
                    default:
                        wg5Var.dismiss();
                        y01.u(wg5Var.getContext(), ue6.M0(2131746332, null));
                        return;
                }
            }
        });
        mj9Var.addView(i3, vxe.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        mj9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(mj9Var, vxe.e(-1, 84, 87));
        ub9 ub9Var = this.j1;
        ub9Var.setPadding(ub9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), gl.M(76.0f));
        this.j1.setClipToPadding(false);
        la8 la8Var = new la8(this, fArr, mj9Var, (byte) 25);
        this.j1.j(new wt7(la8Var, (byte) 15));
        this.j1.addOnLayoutChangeListener(new dl1(la8Var, (byte) 6));
        this.Q1.O(false);
    }
}
