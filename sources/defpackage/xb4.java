package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xb4 extends FrameLayout implements vx5 {
    public static final int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final sb4[] F0;
    public int G0;
    public final wb4 H;
    public int H0;
    public int I;
    public int I0;
    public String J;
    public int J0;
    public boolean K;
    public int[] K0;
    public final Drawable L;
    public int[] L0;
    public final c6 M;
    public String[] M0;
    public final ec4 N;
    public float N0;
    public final ob4 O;
    public final Paint O0;
    public final ke P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final kb4 R0;
    public final ArrayList S;
    public boolean S0;
    public tb4 T;
    public boolean T0;
    public z77 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final wue b;
    public boolean b0;
    public final wf0 c;
    public boolean c0;
    public final cn d;
    public boolean d0;
    public final rb4[] e;
    public int e0;
    public final TextView[] f;
    public boolean f0;
    public int g0;
    public final boolean[] h;
    public float h0;
    public float i0;
    public float j0;
    public int k0;
    public int l0;
    public int m0;
    public final TextView n;
    public int n0;
    public int o0;
    public float p0;
    public ValueAnimator q0;
    public final TextView r;
    public float r0;
    public final TextView s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final on w;
    public float w0;
    public final TextView x;
    public float x0;
    public final wb4 y;
    public float y0;
    public float z0;

    public xb4(int i, wue wueVar, Context context) {
        super(context);
        this.e = new rb4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new sb4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new kb4(this, (byte) 0);
        this.a = i;
        this.b = wueVar;
        setWillNotDraw(false);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(8.0f));
        addView(wf0Var);
        int i3 = ave.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        ws7.i(textView);
        textView.setTypeface(pm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(pm.M(3.0f));
        addView(textView);
        cn cnVar = new cn(pm.M(16.0f), textView);
        this.d = cnVar;
        cnVar.setBounds(0, 0, pm.M(16.0f), pm.M(16.0f));
        int i4 = ave.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(pm.M(3.0f));
        Drawable mutate = context.getDrawable(2131232439).mutate();
        this.L = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(i4, wueVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        wb4 wb4Var = new wb4(i4, wueVar, context);
        this.y = wb4Var;
        wb4Var.setSingleLine(true);
        wb4Var.setEllipsize(truncateAt);
        addView(wb4Var);
        wb4 wb4Var2 = new wb4(ave.s6, wueVar, context);
        this.H = wb4Var2;
        wb4Var2.setMaxLines(2);
        wb4Var2.setEllipsize(truncateAt);
        int i5 = ave.D6;
        wb4Var2.setLinkTextColor(ave.u0(i5, wueVar));
        addView(wb4Var2);
        on onVar = new on(context);
        onVar.setCacheType(26);
        z(onVar, 15, ave.a9);
        this.w = onVar;
        ws7.i(onVar);
        onVar.setMaxLines(3);
        onVar.setEllipsize(truncateAt);
        onVar.setGravity(8388659);
        addView(onVar);
        c6 c6Var = new c6(context, (byte) 15);
        this.M = c6Var;
        final ec4 ec4Var = new ec4(context, wueVar);
        this.N = ec4Var;
        ec4Var.setMonoCopier(new lb4(this));
        ec4Var.setOnLinkPressListener(new z96(this) {
            public final xb4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var;
                boolean b;
                byte b2 = r3;
                xb4 xb4Var = this.b;
                switch (b2) {
                    case 0:
                        tb4 tb4Var = xb4Var.T;
                        if (tb4Var != null && (z77Var = xb4Var.U) != null) {
                            if (!((mq7) tb4Var).Z1(z77Var, clickableSpan)) {
                                ((mq7) xb4Var.T).u3.A(ec4Var, xb4Var.U, xb4Var.V, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(xb4Var.N);
                        return;
                    default:
                        if (xb4Var.T != null && xb4Var.U != null) {
                            ec4 ec4Var2 = ec4Var;
                            ec4Var2.performHapticFeedback(0);
                            tb4 tb4Var2 = xb4Var.T;
                            z77 z77Var2 = xb4Var.U;
                            ArrayList arrayList = xb4Var.V;
                            mq7 mq7Var = (mq7) tb4Var2;
                            rq7 rq7Var = mq7Var.F3;
                            oq7 oq7Var = (oq7) rq7Var.Z.get(rq7.I1(mq7Var.q3, z77Var2));
                            if (oq7Var != null) {
                                b = oq7Var.b();
                            } else {
                                b = rq7Var.Y.b();
                            }
                            if (!b) {
                                mq7Var.u3.z(ec4Var2, z77Var2, arrayList, clickableSpan);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ec4Var.setOnLinkLongPressListener(new z96(this) {
            public final xb4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var;
                boolean b;
                byte b2 = r3;
                xb4 xb4Var = this.b;
                switch (b2) {
                    case 0:
                        tb4 tb4Var = xb4Var.T;
                        if (tb4Var != null && (z77Var = xb4Var.U) != null) {
                            if (!((mq7) tb4Var).Z1(z77Var, clickableSpan)) {
                                ((mq7) xb4Var.T).u3.A(ec4Var, xb4Var.U, xb4Var.V, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(xb4Var.N);
                        return;
                    default:
                        if (xb4Var.T != null && xb4Var.U != null) {
                            ec4 ec4Var2 = ec4Var;
                            ec4Var2.performHapticFeedback(0);
                            tb4 tb4Var2 = xb4Var.T;
                            z77 z77Var2 = xb4Var.U;
                            ArrayList arrayList = xb4Var.V;
                            mq7 mq7Var = (mq7) tb4Var2;
                            rq7 rq7Var = mq7Var.F3;
                            oq7 oq7Var = (oq7) rq7Var.Z.get(rq7.I1(mq7Var.q3, z77Var2));
                            if (oq7Var != null) {
                                b = oq7Var.b();
                            } else {
                                b = rq7Var.Y.b();
                            }
                            if (!b) {
                                mq7Var.u3.z(ec4Var2, z77Var2, arrayList, clickableSpan);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ec4Var.setTextSize(1, oia.S0);
        bwe.X(ec4Var, i3, wueVar);
        ec4Var.setLinkTextColor(ave.u0(i5, wueVar));
        ec4Var.setIncludeFontPadding(false);
        ec4Var.setGravity(8388659);
        ws7.i(ec4Var);
        c6Var.addView(ec4Var);
        addView(c6Var);
        int i6 = ave.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(rf6.M0(2131744862, null));
        textView4.setSingleLine(true);
        addView(textView4);
        ke keVar = new ke((byte) 21, context, this);
        this.P = keVar;
        ob4 ob4Var = new ob4(context, (byte) 0);
        this.O = ob4Var;
        ob4Var.setHorizontalScrollBarEnabled(false);
        ob4Var.setLayoutDirection(0);
        ob4Var.addView(keVar, new FrameLayout.LayoutParams(-2, -1));
        ob4Var.setVisibility(4);
        ob4Var.setOnScrollChangeListener(new lw(this, (byte) 1));
        addView(ob4Var);
        int i7 = 0;
        while (true) {
            rb4[] rb4VarArr = this.e;
            if (i7 >= rb4VarArr.length) {
                break;
            }
            rb4 rb4Var = new rb4(context);
            rb4VarArr[i7] = rb4Var;
            rb4Var.setRoundRadius(pm.M(8.0f));
            rb4Var.getImageReceiver().n1 = (byte) 1;
            addView(rb4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 < textViewArr.length) {
                TextView pb4Var = new pb4(context);
                z(pb4Var, 12, ave.A6);
                pb4Var.setTextColor(-1);
                pb4Var.setGravity(17);
                textViewArr[i2] = pb4Var;
                addView(pb4Var);
                i2++;
            } else {
                this.P0.setTextSize(pm.M(12.0f));
                this.P0.setTypeface(pm.o());
                this.P0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(z77 z77Var) {
        TLRPC.Document I0 = z77Var.I0();
        if (z77.Z4(z77Var.k) && I0 != null) {
            ArrayList<jvb> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                jvb jvbVar = arrayList.get(i);
                i++;
                jvb jvbVar2 = jvbVar;
                if (jvbVar2 instanceof qvb) {
                    return pm.h0((int) jvbVar2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        fn2 fn2Var = new fn2(2131232423, 0);
        fn2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        fn2Var.s = f;
        if (i != 0) {
            fn2Var.y = i;
        }
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float e(z77 z77Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document I0 = z77Var.I0();
        if (I0 != null) {
            ArrayList<jvb> arrayList2 = I0.attributes;
            int size = arrayList2.size();
            i = 0;
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                jvb jvbVar = arrayList2.get(i3);
                i3++;
                jvb jvbVar2 = jvbVar;
                if ((jvbVar2 instanceof qvb) || (jvbVar2 instanceof ovb)) {
                    i = jvbVar2.w;
                    i2 = jvbVar2.h;
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i <= 0 || i2 <= 0) {
            TLRPC.Photo s = s(z77Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (I0 != null) {
                arrayList = I0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = le4.y(arrayList, pm.b1(false), false, null, false);
            }
            if (photoSize != null) {
                i = photoSize.w;
                i2 = photoSize.h;
            }
        }
        if (i > 0 && i2 > 0) {
            return i / i2;
        }
        return 1.0f;
    }

    public static int l() {
        return pm.M(oia.S0 + 44);
    }

    public static int n() {
        if (rf6.a0) {
            return pm.M(14.0f);
        }
        return l();
    }

    public static boolean o(z77 z77Var) {
        if (z77Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(z77Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document I0 = z77Var.I0();
        if (I0 != null && !I0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(z77 z77Var) {
        TLRPC.Photo photo;
        tcd tcdVar;
        fac facVar = z77Var.k;
        if (facVar != null && facVar.rich_message != null) {
            return z77.H1(facVar);
        }
        mfc s1 = z77.s1(facVar);
        if (s1 != null) {
            photo = s1.photo;
        } else {
            photo = null;
        }
        if (photo == null && s1 != null && (tcdVar = s1.webpage) != null) {
            return tcdVar.photo;
        }
        return photo;
    }

    public static int t() {
        return Math.max(11, oia.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.wf0 r13, defpackage.z77 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb4.y(wf0, z77, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return pm.V1(f, f2, f3);
    }

    public final void B() {
        z77 z77Var;
        float f;
        boolean z;
        tb4 tb4Var = this.T;
        if (tb4Var != null && (z77Var = this.U) != null) {
            mq7 mq7Var = (mq7) tb4Var;
            rq7 rq7Var = mq7Var.F3;
            oq7 oq7Var = (oq7) rq7Var.Z.get(rq7.I1(mq7Var.q3, z77Var));
            if (oq7Var == null) {
                oq7Var = rq7Var.Y;
            }
            float f2 = oq7Var.a;
            mq7 mq7Var2 = (mq7) this.T;
            oq7 oq7Var2 = (oq7) mq7Var2.F3.a0.get(rq7.I1(mq7Var2.q3, this.U));
            if (oq7Var2 != null) {
                f = oq7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.h0 != max || this.i0 != max2) {
                this.h0 = max;
                this.i0 = max2;
                if (max >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.c0 && z != this.S0) {
                    this.S0 = z;
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.S;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ArrayList arrayList2 = this.Q;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        if (z77.Z4(((z77) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((wf0) arrayList2.get(i)).getImageReceiver();
                            imageReceiver.x0 = z;
                            if (z) {
                                imageReceiver.u0(false);
                            } else {
                                imageReceiver.v0();
                                g82.g((View) arrayList2.get(i));
                            }
                        }
                        i++;
                    }
                    C();
                }
                requestLayout();
                invalidate();
            }
        }
    }

    public final void C() {
        int i;
        kb4 kb4Var = this.R0;
        pm.r(kb4Var);
        if (isAttachedToWindow() && this.c0 && this.S0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.S;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (z77.Z4(((z77) arrayList.get(i2)).k)) {
                    tn l = ((wf0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((pb4) this.R.get(i2)).d(pm.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                pm.i3(kb4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        long j;
        t43 t43Var;
        if (this.U != null) {
            int i = this.I;
            String str = this.J;
            boolean z8 = this.K;
            v();
            if (i == this.I && TextUtils.equals(str, this.J) && z8 == this.K) {
                return;
            }
            boolean z9 = false;
            if (z8 != this.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && isAttachedToWindow() && isLaidOut() && getHeight() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            wb4 wb4Var = this.H;
            wb4 wb4Var2 = this.y;
            if (z3) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                sb4[] sb4VarArr = this.F0;
                if (z2) {
                    sb4VarArr[0] = sb4.a(this.w);
                    sb4 a = sb4.a(this.M);
                    sb4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                sb4VarArr[2] = sb4.a(wb4Var2);
                sb4VarArr[3] = sb4.a(wb4Var);
            }
            if (wb4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wb4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                f();
            }
            g();
            if (z3 && !z4 && wb4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.A0 = z6;
            if (z3 && !z5 && wb4Var2.getVisibility() == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.D0 = z7;
            if (!z3) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.q0 = ofFloat;
            ofFloat.addUpdateListener(new nb4(this, (byte) 0));
            this.q0.addListener(new qf2(this, (byte) 26));
            if (this.A0 || this.D0) {
                z9 = true;
            }
            ValueAnimator valueAnimator2 = this.q0;
            if (z9) {
                j = 380;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            ValueAnimator valueAnimator3 = this.q0;
            if (z9) {
                t43Var = t43.f;
            } else {
                t43Var = t43.h;
            }
            valueAnimator3.setInterpolator(t43Var);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = oia.S0;
        if (i == i2) {
            return;
        }
        this.J0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, c50.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.L;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.N.setTextSize(1, oia.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, oia.S0 - 1);
    }

    public final void b(boolean z) {
        int M = pm.M(8.0f);
        rb4[] rb4VarArr = this.e;
        if (!z) {
            rb4VarArr[0].getImageReceiver().p0(M, 0, 0, M);
            rb4VarArr[1].getImageReceiver().p0(0, M, 0, 0);
            rb4VarArr[2].getImageReceiver().p0(0, 0, M, 0);
            return;
        }
        for (rb4 rb4Var : rb4VarArr) {
            rb4Var.setRoundRadius(M);
        }
    }

    @Override
    public final void c(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void d(Canvas canvas, float f) {
        this.T0 = true;
        draw(canvas);
        this.T0 = false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.N0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = rf6.a0;
        int width = getWidth();
        int height = getHeight();
        if (z) {
            float f5 = width;
            f = f5;
            f2 = f5 - f4;
        } else {
            f = f4;
            f2 = 0.0f;
        }
        int i = ave.xi;
        wue wueVar = this.b;
        int u0 = ave.u0(i, wueVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(2131232465).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = rf6.M0(2131747844, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / pm.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (pm.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = pm.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = pm.V1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = V1 * f7;
        int M2 = pm.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - pm.M(8.0f));
        float f10 = M2 / f3;
        this.Q0.setBounds((int) (M - f10), (int) ((f8 - pm.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - pm.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.Q0.setAlpha(i2);
        this.Q0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.P0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + pm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(ave.u0(ave.X5, wueVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    public final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb4.f():void");
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<z77> getMedia() {
        return this.S;
    }

    public z77 getMessage() {
        return this.U;
    }

    public int getMorphHeight() {
        return Math.round(pm.Y1(this.h0, this.k0, this.l0));
    }

    public float getProgress() {
        return this.h0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(z77 z77Var) {
        if (z77.Z4(z77Var.k) && !z77Var.u4()) {
            boolean z = oia.a;
            if (a3i.e(1024) && !z77Var.L3() && !z77Var.E2()) {
                if (!z77Var.z0 && !z77Var.y0) {
                    if (z77Var.B() && ls3.q(this.a).d(z77Var)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i() {
        ValueAnimator valueAnimator = this.q0;
        if (valueAnimator != null) {
            this.q0 = null;
            valueAnimator.cancel();
        }
        this.p0 = 1.0f;
        this.A0 = false;
        this.D0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (this.f0 && !this.T0) {
            float Y1 = pm.Y1(this.h0, pm.M(14.0f), l());
            if (rf6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, ave.h0);
            } else {
                canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, ave.h0);
            }
        }
    }

    public final void k(Canvas canvas) {
        sb4[] sb4VarArr;
        if (this.p0 < 1.0f) {
            for (sb4 sb4Var : this.F0) {
                if (sb4Var != null) {
                    Paint paint = sb4Var.d;
                    Bitmap bitmap = sb4Var.b;
                    View view = sb4Var.a;
                    if (sb4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, sb4Var.e) * 255.0f));
                        if (sb4Var.c) {
                            canvas.clipRect(0, 0, Math.max(bitmap.getWidth(), view.getWidth()), Math.max(view.getHeight(), 1));
                        }
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        canvas.restore();
                    }
                }
            }
        }
    }

    public final float m(int i) {
        float f = this.p0;
        if (f >= 1.0f || this.F0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.c0) {
            C();
        }
        this.d.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        pm.r(this.R0);
        this.d.b();
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        on onVar;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        TextView[] textViewArr;
        int M5;
        int M6;
        int M7;
        int[] iArr;
        int M8;
        int M9;
        int size = View.MeasureSpec.getSize(i);
        float f = this.h0;
        if (this.a0) {
            int M10 = pm.M(40.0f);
            if (this.e0 == 2) {
                M9 = pm.M(100.0f);
            } else {
                M9 = pm.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = pm.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - pm.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(qp8.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = pm.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(140.0f), Integer.MIN_VALUE);
        wb4 wb4Var = this.y;
        wb4Var.measure(makeMeasureSpec, 0);
        float f2 = this.u0;
        if (wb4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = pm.M(6.0f) + wb4Var.getMeasuredWidth();
        }
        this.y0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (pm.Y1(f, zo6.A(Math.round(((((oia.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.y0), ((l - ceil) - M2) - pm.M(8.0f)) / pm.V1(0.8666667f, 1.0f, this.h0))), Integer.MIN_VALUE);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = pm.M(5.0f) + pm.M(10.0f) + Math.max(pm.M(Math.round(((((oia.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = pm.M(4.0f) + pm.M(12.0f) + Math.max(pm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        wb4 wb4Var2 = this.H;
        wb4Var2.measure(makeMeasureSpec3, 0);
        if (wb4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = pm.M(6.0f) + wb4Var2.getMeasuredHeight();
        }
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i10 = this.n0;
        this.o0 = i10;
        this.n0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.v0 = A(this.r0, onVar.getMeasuredHeight());
        int E = qp8.E(2.0f, pm.M(72.0f), 2);
        int M11 = pm.M(11.0f) + Math.round(this.v0) + this.m0;
        if (this.a0) {
            i3 = pm.M(94.0f);
        } else {
            i3 = 0;
        }
        this.k0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        ec4 ec4Var = this.N;
        ec4Var.measure(makeMeasureSpec4, 0);
        if (this.b0) {
            i4 = ec4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.G0 = i4;
        Layout layout = ec4Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.G0;
        }
        this.H0 = i5;
        if (i5 < this.G0) {
            z = true;
        } else {
            z = false;
        }
        float A2 = A(this.s0, Math.round(pm.Y1(this.i0, i5, i6)));
        this.w0 = A2;
        int round = Math.round(A2);
        this.M.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.x;
        textView4.measure(0, 0);
        int M12 = pm.M(4.0f) + Math.max(pm.M(20.0f), textView4.getMeasuredHeight());
        if (z) {
            i7 = Math.round((1.0f - this.i0) * M12);
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.S;
        int size2 = arrayList.size();
        if (this.K0.length != size2) {
            this.K0 = new int[size2];
            this.L0 = new int[size2];
        }
        if (size2 == 0) {
            this.I0 = 0;
        } else if (size2 == 1) {
            float e = e((z77) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / e, Math.min(pm.M(420.0f), 1.25f * f3));
            this.L0[0] = (int) Math.min(f3, e * min);
            this.I0 = (int) Math.max(min, pm.M(120.0f));
        } else {
            float f4 = l;
            this.I0 = (int) Math.min(pm.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float e2 = e((z77) arrayList.get(i12));
                this.K0[i12] = i13;
                int[] iArr2 = this.L0;
                float f5 = this.I0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * e2)));
                i13 = dd8.v(4.0f, this.L0[i12], i13);
                i12++;
                i11 = 1073741824;
            }
        }
        int i14 = i11;
        this.O.measure(View.MeasureSpec.makeMeasureSpec(size, i14), View.MeasureSpec.makeMeasureSpec(this.I0, i14));
        int i15 = this.n0;
        boolean z2 = this.b0;
        if (z2) {
            i8 = round + i7;
        } else {
            i8 = 0;
        }
        int i16 = i8 + i15;
        if (this.I0 > 0) {
            int i17 = round + i7;
            if (z2) {
                i15 += i17;
                M8 = pm.M(8.0f);
            } else {
                M8 = pm.M(4.0f);
            }
            i16 = M8 + i15 + this.I0;
        }
        this.l0 = zo6.f(12.0f, i16, pm.M(oia.S0 + 44));
        int M13 = pm.M(oia.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            rb4[] rb4VarArr = this.e;
            if (i18 >= rb4VarArr.length) {
                break;
            }
            int i19 = this.e0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = pm.M(48.0f);
            } else {
                M6 = pm.M(72.0f);
            }
            if (this.e0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = pm.M(72.0f);
            }
            if (i18 < this.e0) {
                if (i18 < this.L0.length && f > 0.0f) {
                    M6 = Math.round(pm.Y1(f, M6, iArr[i18]));
                    M7 = Math.round(pm.Y1(f, M7, this.I0));
                }
            }
            rb4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.f) {
            if (this.e0 == 2) {
                M5 = pm.M(40.0f);
            } else {
                M5 = pm.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(pm.Y1(f, this.k0, this.l0)));
    }

    public final boolean p(int i) {
        if (this.h0 >= 1.0f) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size() && ((wf0) arrayList.get(i)).getImageReceiver().B()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q() {
        boolean z;
        int min;
        boolean z2;
        if (!this.c0) {
            ArrayList arrayList = this.S;
            if (!arrayList.isEmpty()) {
                ?? r2 = 1;
                this.c0 = true;
                if (this.M0.length != arrayList.size()) {
                    this.M0 = new String[arrayList.size()];
                }
                boolean z3 = false;
                int i = 0;
                while (i < arrayList.size()) {
                    String[] strArr = this.M0;
                    Point point = pm.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / pm.p)) + "_" + ((int) (min * 1.34f));
                    z77 z77Var = (z77) arrayList.get(i);
                    boolean h = h(z77Var);
                    ArrayList arrayList2 = this.Q;
                    if (h) {
                        wf0 wf0Var = (wf0) arrayList2.get(i);
                        String str = this.M0[i];
                        if (this.h0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document I0 = z77Var.I0();
                        tq5 tq5Var = null;
                        TLRPC.PhotoSize y = le4.y(I0.thumbs, pm.b1(z3), z3, null, r2);
                        TLRPC.PhotoSize y2 = le4.y(I0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                        imageReceiver.A0 = r2;
                        imageReceiver.x0 = z2;
                        imageReceiver.L(r2);
                        tq5 c = tq5.c(I0);
                        tq5 d = tq5.d(y, I0);
                        if (y2 != null && y2 != y) {
                            tq5Var = tq5.d(y2, I0);
                        }
                        imageReceiver.W(c, "g", d, str, tq5Var, of4.r(str, "_b"), z77Var.I1, I0.size, null, z77Var, 0);
                        if (z2) {
                            imageReceiver.u0(false);
                        }
                    } else {
                        y((wf0) arrayList2.get(i), z77Var, pm.b1(z3), false, this.M0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
                    y(this.e[i2], (z77) arrayList.get(i2), pm.b1(false), false, this.M0[i2], true);
                }
                if (this.h0 >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.S0 = z;
                C();
            }
        }
    }

    public final void r(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (rf6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (rf6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(tb4 tb4Var) {
        this.T = tb4Var;
    }

    public void setMessage(z77 z77Var) {
        x(z77Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            sb4[] sb4VarArr = this.F0;
            if (i < sb4VarArr.length) {
                sb4 sb4Var = sb4VarArr[i];
                if (sb4Var != null) {
                    sb4Var.b.recycle();
                }
                sb4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(z77 z77Var, ArrayList arrayList) {
        TLObject b2;
        String str;
        int i;
        wf7 wf7Var;
        int u0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        rb4[] rb4VarArr;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        float f;
        boolean z3;
        int i3;
        String str3;
        int i4;
        boolean z4;
        boolean z5;
        z77 z77Var2;
        int i5;
        int i6;
        int i7;
        boolean z6;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = z77Var;
        fac facVar = z77Var.k;
        long E0 = z77.E0(facVar);
        int i8 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            b2 = gg7.w1(i9).O0(Long.valueOf(-E0));
        } else {
            b2 = gg7.w1(i9).b2(Long.valueOf(E0));
        }
        nd0 nd0Var = new nd0((wue) null);
        if (b2 instanceof iqb) {
            iqb iqbVar = (iqb) b2;
            nd0Var.o(iqbVar);
            str = iqbVar.title;
            i = gd2.F(iqbVar);
        } else if (b2 instanceof s8d) {
            s8d s8dVar = (s8d) b2;
            nd0Var.p(s8dVar);
            str = iif.r(s8dVar);
            i = iif.f(s8dVar);
        } else {
            str = "";
            i = 0;
        }
        wue wueVar = this.b;
        if (i < 7) {
            u0 = ave.u0(ave.l8[i], wueVar);
        } else {
            a01 a01Var = gg7.w1(i9).K3;
            if (a01Var != null) {
                wf7Var = a01Var.g(i);
            } else {
                wf7Var = null;
            }
            if (wf7Var != null) {
                u0 = wf7Var.e(0, wueVar);
            } else {
                u0 = ave.u0(ave.l8[0], wueVar);
            }
        }
        this.g0 = u0;
        this.c.g(b2, nd0Var);
        long c = nth.c(b2);
        int i10 = (c > 0L ? 1 : (c == 0L ? 0 : -1));
        TextView textView2 = this.n;
        cn cnVar = this.d;
        if (i10 != 0) {
            cnVar.j(c, false);
            cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
            textView2.setCompoundDrawables(cnVar, null, null, null);
        } else {
            cnVar.g(null, false);
            textView2.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = z77Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = pm.z1(str, arrayList5, wueVar)) == null) {
            charSequence = str;
        }
        textView2.setText(wx3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = facVar.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = rf6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = rf6.P(j);
        }
        this.r.setText(P);
        int i11 = facVar.views;
        if (i11 > 0) {
            str2 = rf6.S(null, i11);
        } else {
            str2 = null;
        }
        TextView textView3 = this.s;
        textView3.setText(str2);
        if (facVar.views > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView3.setVisibility(i2);
        this.W = arrayList4;
        boolean z7 = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(z77Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList4.get(i12);
            i12++;
            z77 z77Var3 = (z77) obj;
            if (o(z77Var3)) {
                arrayList6.add(z77Var3);
            }
        }
        i();
        v();
        f();
        g();
        this.e0 = 0;
        int i13 = 0;
        while (true) {
            textViewArr = this.f;
            if (i13 >= textViewArr.length) {
                break;
            }
            pb4 pb4Var = (pb4) textViewArr[i13];
            pb4Var.c(false, false);
            pb4Var.a = null;
            this.h[i13] = false;
            i13++;
        }
        int i14 = 0;
        while (true) {
            int size2 = arrayList4.size();
            rb4VarArr = this.e;
            if (i14 >= size2 || (i7 = this.e0) >= rb4VarArr.length) {
                break;
            }
            rb4 rb4Var = rb4VarArr[i7];
            rb4Var.setImageDrawable(null);
            if (y(rb4Var, (z77) arrayList4.get(i14), pm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((z77) arrayList4.get(i14)));
                if (z77.Z4(((z77) arrayList4.get(i14)).k) && !h((z77) arrayList4.get(i14))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (rb4Var.K != z6) {
                    rb4Var.K = z6;
                    rb4Var.invalidate();
                }
                this.e0++;
            }
            i14++;
        }
        if (this.e0 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = z;
        for (int i15 = 0; i15 < rb4VarArr.length; i15++) {
            rb4 rb4Var2 = rb4VarArr[i15];
            if (i15 < this.e0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            rb4Var2.setVisibility(i6);
            if (i15 >= this.e0) {
                rb4VarArr[i15].setImageDrawable(null);
            }
        }
        if (this.e0 < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d0 = z2;
        b(z2);
        for (int i16 = 0; i16 < textViewArr.length; i16++) {
            TextView textView4 = textViewArr[i16];
            if (i16 < this.e0 && !TextUtils.isEmpty(textView4.getText())) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            textView4.setVisibility(i5);
        }
        this.c0 = false;
        this.O.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.Q;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.R;
            if (size3 >= size4) {
                break;
            }
            rb4 rb4Var3 = new rb4(getContext());
            rb4Var3.setRoundRadius(pm.M(10.0f));
            rb4Var3.getImageReceiver().n1 = (byte) 2;
            rb4Var3.getImageReceiver().k1 = new lb4(this);
            rb4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(rb4Var3);
            ke keVar = this.P;
            keVar.addView(rb4Var3);
            pb4 pb4Var2 = new pb4(getContext());
            z(pb4Var2, 12, ave.A6);
            pb4Var2.setTextColor(-1);
            pb4Var2.setGravity(17);
            pb4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(pb4Var2);
            keVar.addView(pb4Var2);
        }
        int i17 = 0;
        while (i17 < arrayList2.size()) {
            wf0 wf0Var = (wf0) arrayList2.get(i17);
            TextView textView5 = (TextView) arrayList3.get(i17);
            wf0Var.setImageDrawable(null);
            if (i17 < arrayList6.size()) {
                z3 = z7;
            } else {
                z3 = false;
            }
            if (z3) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            wf0Var.setVisibility(i3);
            if (z3) {
                str3 = E((z77) arrayList6.get(i17));
            } else {
                str3 = null;
            }
            pb4 pb4Var3 = (pb4) textView5;
            pb4Var3.c(false, false);
            pb4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            if (z3 && h((z77) arrayList6.get(i17))) {
                z4 = true;
            } else {
                z4 = false;
            }
            rb4 rb4Var4 = (rb4) wf0Var;
            if (z3 && z77.Z4(((z77) arrayList6.get(i17)).k) && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (rb4Var4.K != z5) {
                rb4Var4.K = z5;
                rb4Var4.invalidate();
            }
            if (z4) {
                z77Var2 = (z77) arrayList6.get(i17);
            } else {
                z77Var2 = null;
            }
            rb4Var4.L = i9;
            if (rb4Var4.M != z77Var2) {
                rb4Var4.M = z77Var2;
                if (z77Var2 == null) {
                    g82.g(rb4Var4);
                }
            }
            i17++;
            z7 = true;
        }
        pm.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.w.getText()));
        tb4 tb4Var = this.T;
        if (tb4Var != null) {
            mq7 mq7Var = (mq7) tb4Var;
            rq7 rq7Var = mq7Var.F3;
            oq7 oq7Var = (oq7) rq7Var.Z.get(rq7.I1(mq7Var.q3, z77Var));
            if (oq7Var == null) {
                oq7Var = rq7Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, oq7Var.a));
            mq7 mq7Var2 = (mq7) this.T;
            oq7 oq7Var2 = (oq7) mq7Var2.F3.a0.get(rq7.I1(mq7Var2.q3, z77Var));
            if (oq7Var2 != null) {
                f = oq7Var2.a;
            } else {
                f = 0.0f;
            }
            this.i0 = Math.max(0.0f, Math.min(1.0f, f));
        }
        if (this.h0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        bwe.X(textView, i2, this.b);
        textView.setIncludeFontPadding(false);
        textView.setElegantTextHeight(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            textView.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            textView.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        textView.setGravity(16);
    }
}
