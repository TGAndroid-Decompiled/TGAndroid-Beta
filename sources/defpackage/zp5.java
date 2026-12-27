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
public final class zp5 extends e11 {
    public final byte R1 = 0;
    public final LinearLayout S1;
    public wde T1;

    public zp5(Activity activity, krd krdVar, wy9 wy9Var) {
        super((Context) activity, (e) null, false, false, krdVar);
        int i;
        D();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = ord.xi;
        paint.setColor(ord.u0(i2, krdVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231610);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = ord.I(an.M(80.0f), ord.u0(i2, krdVar));
        msd M = qsd.M(i2);
        imageView.setBackground(I);
        qsd.j(imageView, I, M, null, krdVar);
        frameLayout.addView(imageView, tzg.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(qo6.M0(2131745387, null));
        textView.setTypeface(an.o());
        int i3 = ord.A6;
        qsd.X(textView, i3, krdVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, tzg.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(qo6.M0(2131745388, null));
        qsd.X(textView2, i3, krdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, tzg.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new k79(this, activity, 2131231873, qo6.M0(2131745395, null), (CharSequence) qo6.M0(2131745396, null)), tzg.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = mfe.h(this.a).p();
        String M0 = qo6.M0(2131745392, null);
        if (p) {
            i = 2131745393;
        } else {
            i = 2131745394;
        }
        linearLayout.addView(new k79(this, activity, 2131231820, M0, (CharSequence) an.I2(an.S2(qo6.M0(i, null), -1, 0, new y47(this, p, wy9Var, (byte) 23), null), true)), tzg.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        qsd.h(ord.X6, krdVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(an.M(24.0f), an.M(20.0f), an.M(24.0f), an.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(qo6.M0(2131745389, null));
        textView3.setTypeface(an.o());
        qsd.X(textView3, i3, krdVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, tzg.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder L2 = an.L2(an.X2(qo6.M0(2131745390, null)), an.I2(an.S2(qo6.M0(2131745391, null), -1, 0, new ay9(this, (byte) 18), null), true), "%1$s");
        pj6 pj6Var = new pj6(activity, null);
        pj6Var.setText(L2);
        qsd.X(pj6Var, i3, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setGravity(1);
        pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout.addView(pj6Var, tzg.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        qsd.X(textView4, ord.Bi, krdVar);
        textView4.setTypeface(an.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(qo6.M0(2131745386, null));
        e4a e = grd.e(ord.u0(i2, krdVar), 24.0f);
        msd M2 = qsd.M(i2);
        msd e2 = qsd.e(i2);
        textView4.setBackground(e);
        qsd.j(textView4, e, M2, e2, krdVar);
        textView4.setOnClickListener(new pz8(this, (byte) 20));
        linearLayout.addView(textView4, tzg.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static m89 U0(Activity activity, TLObject tLObject, int i) {
        m89 m89Var = new m89(activity);
        m89Var.setRoundRadius(i / 2);
        je0 je0Var = new je0((krd) null);
        je0Var.k(tLObject);
        m89Var.setImageDrawable(je0Var);
        m89Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return m89Var;
    }

    public static zp5 V0(Context context, e eVar, krd krdVar, x0 x0Var) {
        zp5 zp5Var = new zp5(context, krdVar, x0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(zp5Var);
            }
            return zp5Var;
        }
        zp5Var.show();
        return zp5Var;
    }

    public static void W0(rx1 rx1Var, krd krdVar, Context context) {
        V0(context, rx1Var, krdVar, null);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        switch (this.R1) {
            case 0:
                wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new j35(this, (byte) 10), this.K0);
                this.T1 = wdeVar;
                wdeVar.r = false;
                return wdeVar;
            case 1:
                wde wdeVar2 = new wde(oo9Var, getContext(), this.a, 0, true, new hz8(this, (byte) 12), this.K0);
                this.T1 = wdeVar2;
                return wdeVar2;
            case 2:
                wde wdeVar3 = new wde(oo9Var, getContext(), this.a, 0, true, new hz8(this, (byte) 17), this.K0);
                this.T1 = wdeVar3;
                return wdeVar3;
            default:
                ke4 ke4Var = new ke4(oo9Var, getContext(), this.a, 0, true, new hc2(this, (byte) 28), this.K0, (byte) 0);
                this.T1 = ke4Var;
                return ke4Var;
        }
    }

    @Override
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return "";
            case 1:
                return qo6.M0(2131754939, null);
            case 2:
                return qo6.M0(2131754939, null);
            default:
                return qo6.M0(2131750783, null);
        }
    }

    public zp5(Context context) {
        super(context, (e) null, false, false, (krd) null);
        this.t1 = 0.1f;
        D();
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        cib cibVar = new cib(context, 70, 0);
        frameLayout.addView(cibVar, tzg.c(-1.0f, -1));
        k25 k25Var = new k25(context, 1, 2);
        a25 a25Var = k25Var.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        k25Var.setStarParticlesView(cibVar);
        frameLayout.addView(k25Var, tzg.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        k25Var.setPaused(false);
        linearLayout.addView(frameLayout, tzg.c(150.0f, -1));
        TextView textView = new TextView(context);
        sw2.t(textView, 1, 20.0f);
        int i2 = ord.d5;
        qsd.X(textView, i2, this.K0);
        de9.p(textView, 17, null, 2131750783);
        TextView l = de9.l(linearLayout, textView, tzg.t(-2, -2, 1, 0, 2, 0, 0), context);
        l.setTextSize(1, 14.0f);
        qsd.X(l, i2, this.K0);
        de9.p(l, 17, null, 2131750782);
        linearLayout.addView(l, tzg.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        z71 z71Var = new z71(this.K0, context, true);
        z71Var.i(qo6.M0(2131750792, null), false, true);
        z71Var.setOnClickListener(new pk3(this, (byte) 11));
        frameLayout2.addView(z71Var, tzg.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.v0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        qsd.h(ord.b5, null, frameLayout2);
        this.b.addView(frameLayout2, tzg.e(-1, -2, 87));
        ((ke4) this.T1).O(false);
    }

    public zp5(Activity activity, krd krdVar, TLRPC.User user, TLObject tLObject, mh2 mh2Var) {
        super(activity, null, false, false, 1, krdVar);
        D();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        m89 U0 = U0(activity, user, an.M(60.0f));
        m89 U02 = U0(activity, tLObject, an.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232071);
        qsd.s(imageView, ord.t6, krdVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, tzg.o(60, 60));
        linearLayout2.addView(imageView, tzg.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, tzg.o(60, 60));
        frameLayout.addView(linearLayout2, tzg.e(-2, -2, 17));
        linearLayout.addView(frameLayout, tzg.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setText(qo6.M0(2131749011, null));
        textView.setTextSize(1, 20.0f);
        int i = ord.A6;
        qsd.X(textView, i, krdVar);
        linearLayout.addView(textView, tzg.t(-1, -2, 17, 20, 0, 20, 6));
        String t = dm3.t(user);
        String t2 = dm3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        de9.q(null, null, 2131749012, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, i, krdVar);
        textView2.setLineSpacing(an.M(2.66f), 1.0f);
        linearLayout.addView(textView2, tzg.t(-1, -2, 17, 24, 0, 24, 29));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.f();
        z71Var.i(qo6.a0(null, null, 2131749010, t2), false, true);
        z71Var.setOnClickListener(new qk3(this, mh2Var, (byte) 29));
        linearLayout.addView(z71Var, tzg.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        z71 z71Var2 = new z71(krdVar, activity, true);
        z71Var2.f();
        z71Var2.e();
        z71Var2.i(qo6.a0(null, null, 2131749013, t), false, true);
        z71Var2.setOnClickListener(new t75(this, (byte) 13));
        linearLayout.addView(z71Var2, tzg.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        oo9 oo9Var = this.m1;
        int i2 = this.v0;
        oo9Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    public zp5(Context context, krd krdVar, x0 x0Var) {
        super(context, (e) null, false, false, krdVar);
        krd krdVar2;
        D();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new zg6(context, context), tzg.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231278);
        qsd.s(imageView, ord.g6, null, PorterDuff.Mode.SRC_IN);
        int i = ord.c6;
        imageView.setBackground(ord.d0(ord.u0(i, krdVar), 1, -1));
        imageView.setContentDescription(qo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final zp5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zp5 zp5Var = this.b;
                switch (b) {
                    case 0:
                        zp5Var.dismiss();
                        return;
                    default:
                        zp5Var.dismiss();
                        g31.u(zp5Var.getContext(), qo6.M0(2131746182, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, tzg.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231253));
            imageView2.setContentDescription(qo6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            qsd.s(imageView2, ord.l5, null, PorterDuff.Mode.SRC_ATOP);
            e4a d0 = ord.d0(ord.v0(null, i, false), 1, -1);
            msd M = qsd.M(i);
            imageView2.setBackground(d0);
            qsd.j(imageView2, d0, null, M, null);
            krdVar2 = krdVar;
            imageView2.setOnClickListener(new wh(this, x0Var, krdVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, tzg.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            krdVar2 = krdVar;
        }
        linearLayout.addView(frameLayout, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131754335, null));
        textView.setTypeface(an.o());
        qsd.X(textView, ord.A6, krdVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, tzg.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = qo6.M0(2131754337, null);
        int i2 = ord.k6;
        linearLayout.addView(new k79(this, context, 2131230864, qo6.M0(2131754336, null), an.S2(M0, i2, 0, new Runnable(this) {
            public final zp5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                zp5 zp5Var = this.b;
                switch (b) {
                    case 0:
                        zp5Var.dismiss();
                        g31.u(zp5Var.getContext(), qo6.M0(2131746347, null));
                        return;
                    default:
                        zp5Var.dismiss();
                        g31.u(zp5Var.getContext(), qo6.M0(2131746182, null));
                        return;
                }
            }
        }, null)), tzg.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new k79(this, context, 2131230866, qo6.M0(2131754338, null), qo6.M0(2131754339, null)), tzg.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new k79(this, context, 2131230865, qo6.M0(2131754340, null), an.S2(qo6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final zp5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                zp5 zp5Var = this.b;
                switch (b) {
                    case 0:
                        zp5Var.dismiss();
                        g31.u(zp5Var.getContext(), qo6.M0(2131746347, null));
                        return;
                    default:
                        zp5Var.dismiss();
                        g31.u(zp5Var.getContext(), qo6.M0(2131746182, null));
                        return;
                }
            }
        }, null)), tzg.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        zv9 zv9Var = new zv9(context, krdVar2, fArr);
        z71 g = ayb.g(24, krdVar2, context, true);
        g.i(qo6.M0(2131754342, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) {
            public final zp5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zp5 zp5Var = this.b;
                switch (b) {
                    case 0:
                        zp5Var.dismiss();
                        return;
                    default:
                        zp5Var.dismiss();
                        g31.u(zp5Var.getContext(), qo6.M0(2131746182, null));
                        return;
                }
            }
        });
        zv9Var.addView(g, tzg.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i3 = this.v0;
        zv9Var.setPadding(i3, 0, i3, 0);
        this.b.addView(zv9Var, tzg.e(-1, 84, 87));
        oo9 oo9Var = this.m1;
        oo9Var.setPadding(oo9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), an.M(76.0f));
        this.m1.setClipToPadding(false);
        zc9 zc9Var = new zc9(this, fArr, zv9Var, (byte) 7);
        this.m1.l(new bk7(zc9Var, (byte) 18));
        this.m1.addOnLayoutChangeListener(new pn1(zc9Var, (byte) 8));
        this.T1.O(false);
    }
}
