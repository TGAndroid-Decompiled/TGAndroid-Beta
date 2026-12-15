package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public abstract class zb2 extends LinearLayout implements oxb {
    public static final int N = 0;
    public wb2 E;
    public boolean F;
    public boolean G;
    public AnimatorSet H;
    public boolean I;
    public boolean J;
    public float K;
    public int L;
    public boolean M;
    public TLRPC.Document a;
    public final TextView b;
    public final TextView c;
    public yb2 d;
    public final int e;
    public final FrameLayout f;
    public mf0 h;
    public mf0 n;
    public final rxb r;
    public final uha s;
    public boolean w;
    public db9 x;
    public TextView y;

    public zb2(Context context, int i, TLRPC.Document document, rxb rxbVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = rxbVar;
        this.s = new uha(rxbVar);
        setPadding(0, bm.M(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextAlignment(4);
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextAlignment(4);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        mf0 mf0Var = new mf0(context);
        this.h = mf0Var;
        mf0Var.getImageReceiver().S0 = true;
        frameLayout.addView(this.h, x2f.c(112.0f, 112));
        h9f.a(this.h);
        mf0 mf0Var2 = new mf0(context);
        this.n = mf0Var2;
        mf0Var2.getImageReceiver().S0 = true;
        frameLayout.addView(this.n, x2f.c(112.0f, 112));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        h9f.a(this.n);
        e();
        updateColors();
        String M0 = fi6.M0(2131747839, null);
        String M02 = fi6.M0(2131747837, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(sm5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            my6 d0 = my6.d0(i);
            TLRPC.Document document2 = d0.z0;
            d0.p1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (bm.R1()) {
            min = bm.R0();
            f = 0.4f;
        } else {
            Point point = bm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        float f2 = min * f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 < document.attributes.size()) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                    i2 = documentAttribute.w;
                    i = documentAttribute.h;
                    break;
                }
                i3++;
            } else {
                i = 0;
                break;
            }
        }
        if (xa7.M2(document, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = bm.M(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = bm.p;
        Locale locale = Locale.US;
        return go4.m((int) (f4 / f5), (int) (i4 / f5), "_");
    }

    public final void b(boolean z, boolean z2, SpannableStringBuilder spannableStringBuilder, String str, View.OnClickListener onClickListener) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        this.G = z2;
        if (z) {
            if (this.x == null) {
                ?? imageView = new ImageView(getContext());
                this.x = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.x.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                this.x.setBackground(vxb.H(bm.M(78.0f), 469762048));
                db9 db9Var = this.x;
                if (z2) {
                    db9Var.setImageResource(2131231102);
                } else {
                    db9Var.f(2131624079, 80, 80, null);
                    this.x.setOnClickListener(new x81(this, (byte) 14));
                }
            }
            this.x.d();
            if (this.y == null) {
                TextView textView = new TextView(getContext());
                this.y = textView;
                textView.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTextSize(1, 13.0f);
            }
            this.y.setText(spannableStringBuilder);
            TextView textView2 = this.y;
            textView2.setMaxWidth(sm5.a(textView2.getText(), this.y.getPaint()));
            TextView textView3 = this.y;
            int i = vxb.Tc;
            rxb rxbVar = this.r;
            xyb.X(textView3, i, rxbVar);
            this.y.setLineSpacing(bm.M(2.0f), 1.0f);
            if (this.E == null) {
                wb2 wb2Var = new wb2(getContext());
                this.E = wb2Var;
                wb2Var.setTextAlignment(4);
                this.E.setGravity(17);
                this.E.setTypeface(bm.o());
                this.E.setTextSize(1, 14.0f);
                this.E.setPadding(bm.M(13.0f), bm.M(5.0f), bm.M(13.0f), bm.M(8.0f));
                wb2 wb2Var2 = this.E;
                int M = bm.M(15.0f);
                wb2Var2.setBackground(vxb.g0(M, M, M, M, 503316480, 855638016, 855638016));
                h9f.a(this.E);
            }
            this.E.setText(str);
            xyb.X(this.E, i, rxbVar);
            this.E.setOnClickListener(onClickListener);
        }
        e();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2) {
        String trim;
        String trim2;
        int i;
        this.J = true;
        if (charSequence == null) {
            trim = null;
        } else {
            trim = charSequence.toString().trim();
        }
        if (TextUtils.isEmpty(trim)) {
            charSequence = fi6.M0(2131747839, null);
        }
        this.b.setText(charSequence);
        if (charSequence2 == null) {
            trim2 = null;
        } else {
            trim2 = charSequence2.toString().trim();
        }
        if (TextUtils.isEmpty(trim2)) {
            charSequence2 = fi6.M0(2131747837, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        if (textView.getText().length() > 60) {
            i = Math.min((int) (bm.q.x * 0.5f), sm5.a(textView.getText(), textView.getPaint()));
        } else {
            i = (int) (bm.q.x * 0.5f);
        }
        textView.setMaxWidth(i);
    }

    public final void d() {
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.n.setVisibility(0);
        this.h.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.H = animatorSet2;
        animatorSet2.setDuration(420L);
        this.H.setInterpolator(f73.h);
        this.H.addListener(new a8(this));
        AnimatorSet animatorSet3 = this.H;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.n, property3, 0.7f, 1.0f);
        mf0 mf0Var = this.n;
        float[] fArr = {-bm.M(24.0f), 0.0f};
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(mf0Var, property4, fArr), ObjectAnimator.ofFloat(this.h, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property4, 0.0f, bm.M(24.0f)));
        this.H.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.M) {
            float M = this.K + bm.M(4.0f);
            uha uhaVar = this.s;
            uhaVar.c(getMeasuredWidth(), this.L, 0.0f, M);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), uhaVar.b(1.0f, 1));
        }
        if (!this.w) {
            this.w = true;
            setSticker(this.a);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i;
        removeAllViews();
        if (this.F) {
            addView(this.x, x2f.t(78, 78, 49, 20, 9, 20, 9));
            boolean N3 = ij7.s1(this.e).N3();
            TextView textView = this.y;
            if (N3) {
                i = 13;
            } else {
                i = 9;
            }
            addView(textView, x2f.t(-2, -2, 49, 20, 0, 20, i));
            if (!N3) {
                wb2 wb2Var = this.E;
                if ((wb2Var != null && !TextUtils.isEmpty(wb2Var.getText())) || !this.G) {
                    addView(this.E, x2f.t(-2, 30, 49, 20, 2, 20, 13));
                    return;
                }
                return;
            }
            return;
        }
        addView(this.b, x2f.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.c, x2f.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.f, x2f.t(112, 112, 1, 16, 10, 16, 16));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            my6 d0 = my6.d0(this.e);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.a = document;
            if (this.w) {
                setSticker(document);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    public void onMeasure(int i, int i2) {
        this.I = true;
        boolean z = this.J;
        TextView textView = this.c;
        if (!z) {
            textView.setVisibility(0);
        }
        this.h.setVisibility(0);
        super.onMeasure(i, i2);
        if (getMeasuredHeight() > View.MeasureSpec.getSize(i2) && !this.J) {
            textView.setVisibility(8);
            this.h.setVisibility(8);
        } else {
            if (!this.J) {
                textView.setVisibility(0);
            }
            this.h.setVisibility(0);
        }
        this.I = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        this.M = true;
    }

    public void setListener(yb2 yb2Var) {
        this.d = yb2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.w = true;
        this.n.c();
        aqb f = is3.f(document, vxb.Wc, 1.0f, null);
        if (f != null) {
            this.h.q(qt5.b(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(qt5.b(document), a(document), qt5.c(uf4.x(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new fd1(this, document2, (byte) 17));
    }

    @Override
    public final void updateColors() {
        rxb rxbVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(vxb.u0(vxb.Tc, rxbVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(vxb.u0(vxb.Tc, rxbVar));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setSticker(String str) {
        if (str == null) {
            return;
        }
        this.w = true;
        this.n.c();
        this.h.j(qt5.g(str), "256_256", null, null, 0, null);
    }
}
