package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ya4 extends FrameLayout implements aw5 {
    public final zd E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public wa4 I;
    public s67 J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public boolean P;
    public int Q;
    public float R;
    public float S;
    public float T;
    public int U;
    public int V;
    public int W;
    public final int a;
    public int a0;
    public final wqb b;
    public int b0;
    public final df0 c;
    public int c0;
    public final df0[] d;
    public int[] d0;
    public final TextView[] e;
    public int[] e0;
    public final TextView f;
    public String[] f0;
    public float g0;
    public final TextView h;
    public boolean h0;
    public final Paint i0;
    public final TextPaint j0;
    public Drawable k0;
    public boolean l0;
    public boolean m0;
    public final TextView n;
    public boolean n0;
    public final TextView r;
    public final TextView s;
    public final b6 w;
    public final b31 x;
    public final HorizontalScrollView y;

    public ya4(int i, wqb wqbVar, Context context) {
        super(context);
        int i2;
        this.d = new df0[3];
        this.e = new TextView[2];
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.T = 1.0f;
        int i3 = 0;
        this.d0 = new int[0];
        this.e0 = new int[0];
        this.f0 = new String[0];
        this.i0 = new Paint(1);
        this.j0 = new TextPaint(1);
        this.a = i;
        this.b = wqbVar;
        setWillNotDraw(false);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(8.0f));
        addView(df0Var);
        int i4 = brb.G6;
        TextView q = q(context, 15, i4);
        this.f = q;
        op7.i(q);
        q.setTypeface(hm.o());
        q.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        q.setEllipsize(truncateAt);
        addView(q);
        int i5 = brb.q9;
        TextView q2 = q(context, 13, i5);
        this.h = q2;
        q2.setSingleLine(true);
        addView(q2);
        TextView q3 = q(context, 13, i5);
        this.n = q3;
        q3.setSingleLine(true);
        q3.setCompoundDrawablePadding(hm.L(3.0f));
        Drawable mutate = context.getDrawable(2131232430).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(brb.v0(i5, wqbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        q3.setCompoundDrawables(mutate, null, null, null);
        addView(q3);
        TextView q4 = q(context, 15, brb.g9);
        this.r = q4;
        op7.i(q4);
        q4.setMaxLines(3);
        q4.setEllipsize(truncateAt);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        q4.setGravity(i2 | 48);
        addView(q4);
        b6 b6Var = new b6(context, (byte) 13);
        this.w = b6Var;
        b31 b31Var = new b31(context, wqbVar, (byte) 3);
        this.x = b31Var;
        b31Var.setOnLinkPressListener(new ua4(this, (byte) 0));
        b31Var.setTextSize(16.0f);
        asb.X(b31Var, i4, wqbVar);
        b31Var.setLinkTextColor(brb.v0(brb.J6, wqbVar));
        b31Var.setIncludeFontPadding(false);
        b31Var.setGravity((nd6.a0 ? 5 : 3) | 48);
        op7.i(b31Var);
        b6Var.addView(b31Var);
        addView(b6Var);
        TextView q5 = q(context, 15, brb.n6);
        this.s = q5;
        q5.setText(nd6.M0(2131745035, null));
        q5.setSingleLine(true);
        addView(q5);
        zd zdVar = new zd((byte) 20, context, this);
        this.E = zdVar;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.y = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setLayoutDirection(0);
        horizontalScrollView.addView(zdVar, new FrameLayout.LayoutParams(-2, -1));
        horizontalScrollView.setVisibility(4);
        horizontalScrollView.setOnScrollChangeListener(new dw(this, (byte) 1));
        addView(horizontalScrollView);
        int i6 = 0;
        while (true) {
            df0[] df0VarArr = this.d;
            if (i6 >= df0VarArr.length) {
                break;
            }
            df0 df0Var2 = new df0(context);
            df0VarArr[i6] = df0Var2;
            df0Var2.setRoundRadius(hm.L(8.0f));
            df0Var2.getImageReceiver().l1 = (byte) 1;
            addView(df0Var2);
            i6++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i3 < textViewArr.length) {
                TextView d = d(context);
                textViewArr[i3] = d;
                addView(d);
                i3++;
            } else {
                this.j0.setTextSize(hm.L(12.0f));
                this.j0.setTypeface(hm.o());
                this.j0.setColor(-1);
                return;
            }
        }
    }

    public static float b(s67 s67Var) {
        int i;
        int i2;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.WebPage webPage;
        TLRPC.Document F0 = s67Var.F0();
        if (F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList2 = F0.attributes;
            int size = arrayList2.size();
            i = 0;
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i3);
                i3++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                    i = documentAttribute2.w;
                    i2 = documentAttribute2.h;
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i <= 0 || i2 <= 0) {
            TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
            TLRPC.PhotoSize photoSize = null;
            if (n1 != null) {
                photo = n1.photo;
            } else {
                photo = null;
            }
            if (photo == null && n1 != null && (webPage = n1.webpage) != null) {
                photo = webPage.photo;
            }
            if (photo != null) {
                arrayList = photo.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = ad4.w(arrayList, hm.Y0(false), false, null, false);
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

    public static int g() {
        float f;
        if (nd6.a0) {
            f = 14.0f;
        } else {
            f = 60.0f;
        }
        return hm.L(f);
    }

    public static boolean h(s67 s67Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        if (s67Var.I1 != null) {
            return true;
        }
        TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
        if (n1 != null) {
            photo = n1.photo;
        } else {
            photo = null;
        }
        if (photo == null && n1 != null && (webPage = n1.webpage) != null) {
            photo = webPage.photo;
        }
        if (photo != null) {
            return !photo.sizes.isEmpty();
        }
        TLRPC.Document F0 = s67Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static float k(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static void l(View view, float f) {
        Shader.TileMode tileMode;
        RenderEffect createBlurEffect;
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        float L = hm.L(10.0f) * f;
        if (L >= 1.0f) {
            tileMode = Shader.TileMode.DECAL;
            createBlurEffect = RenderEffect.createBlurEffect(L, L, tileMode);
        } else {
            createBlurEffect = null;
        }
        view.setRenderEffect(createBlurEffect);
    }

    public static boolean n(defpackage.df0 r12, defpackage.s67 r13, int r14, boolean r15, java.lang.String r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya4.n(df0, s67, int, boolean, java.lang.String, boolean):boolean");
    }

    public static String r(s67 s67Var) {
        TLRPC.Document F0 = s67Var.F0();
        if (s67.K4(s67Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return hm.g0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence s(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya4.s(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void a(boolean z) {
        int L = hm.L(8.0f);
        df0[] df0VarArr = this.d;
        if (!z) {
            df0VarArr[0].getImageReceiver().r0(L, 0, 0, L);
            df0VarArr[1].getImageReceiver().r0(0, L, 0, 0);
            df0VarArr[2].getImageReceiver().r0(0, 0, L, 0);
            return;
        }
        for (df0 df0Var : df0VarArr) {
            df0Var.setRoundRadius(L);
        }
    }

    public final void c(Canvas canvas) {
        if (this.P && !this.m0) {
            float U1 = hm.U1(this.R, hm.L(14.0f), hm.L(60.0f));
            if (nd6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - U1, getHeight() - 1, brb.j0);
            } else {
                canvas.drawLine(U1, getHeight() - 1, getWidth(), getHeight() - 1, brb.j0);
            }
        }
    }

    public final TextView d(Context context) {
        TextView q = q(context, 12, brb.G6);
        q.setTextColor(-1);
        q.setGravity(17);
        q.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        q.setBackground(brb.b0(hm.L(4.0f), Integer.MIN_VALUE));
        return q;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        float L;
        float f4 = this.g0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            c(canvas);
            return;
        }
        boolean z = nd6.a0;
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
        int i3 = brb.Fi;
        wqb wqbVar = this.b;
        int v0 = brb.v0(i3, wqbVar);
        Paint paint = this.i0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.k0 == null || this.l0 != this.h0) {
            this.l0 = this.h0;
            Context context = getContext();
            if (this.h0) {
                i = 2131232454;
            } else {
                i = 2131232453;
            }
            Drawable mutate = context.getDrawable(i).mutate();
            this.k0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.h0) {
            i2 = 2131747962;
        } else {
            i2 = 2131747965;
        }
        String M0 = nd6.M0(i2, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / hm.L(88.0f));
        if (z) {
            f3 = 2.0f;
            L = width - (hm.L(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            L = hm.L(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float R1 = hm.R1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = R1 * f7;
        int L2 = hm.L(24.0f);
        canvas.save();
        canvas.scale(f9, f9, L, f8 - hm.L(8.0f));
        float f10 = L2 / f3;
        this.k0.setBounds((int) (L - f10), (int) ((f8 - hm.L(8.0f)) - f10), (int) (L + f10), (int) ((f8 - hm.L(8.0f)) + f10));
        int i4 = (int) (min * 255.0f);
        this.k0.setAlpha(i4);
        this.k0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.j0;
        textPaint.setAlpha(i4);
        canvas.drawText(M0, L - (textPaint.measureText(M0) / f3), f8 + hm.L(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(brb.v0(brb.d6, wqbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        c(canvas);
        canvas.restore();
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        this.m0 = true;
        draw(canvas);
        this.m0 = false;
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<s67> getMedia() {
        return this.H;
    }

    public s67 getMessage() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round(hm.U1(this.R, this.U, this.V));
    }

    public float getProgress() {
        return this.R;
    }

    public final boolean i(int i) {
        if (this.R >= 1.0f) {
            ArrayList arrayList = this.F;
            if (i < arrayList.size() && ((df0) arrayList.get(i)).getImageReceiver().C()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (nd6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (nd6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int round = Math.round(f);
        int round2 = Math.round(f2);
        view.layout(round, round2, measuredWidth + round, measuredHeight + round2);
    }

    public final void m(defpackage.s67 r31, java.util.ArrayList r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya4.m(s67, java.util.ArrayList):void");
    }

    public final void o(boolean z, float f) {
        if (this.g0 == f && this.h0 == z) {
            return;
        }
        this.g0 = f;
        this.h0 = z;
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float measuredWidth;
        int i5;
        int i6;
        boolean z2;
        float f;
        int i7;
        int i8;
        int L;
        boolean z3;
        int i9;
        int i10;
        boolean z4;
        HorizontalScrollView horizontalScrollView;
        df0[] df0VarArr;
        boolean z5;
        boolean z6;
        boolean z7;
        float y;
        float f2;
        int L2;
        float f3;
        float f4;
        int i11;
        boolean z8;
        HorizontalScrollView horizontalScrollView2;
        float f5;
        df0[] df0VarArr2;
        boolean z9;
        int measuredWidth2 = getMeasuredWidth();
        float f6 = this.R;
        boolean z10 = nd6.a0;
        df0 df0Var = this.c;
        df0Var.setRoundRadius((int) (df0Var.getMeasuredWidth() / 2.0f));
        j(df0Var, hm.L(14.0f), hm.U1(f6, hm.L(10.0f), hm.L(12.0f)), 1.0f);
        float R1 = hm.R1(0.8666667f, 1.0f, this.R);
        TextView textView = this.f;
        float measuredWidth3 = textView.getMeasuredWidth() * R1;
        textView.setTextColor(co2.f(f6, brb.v0(brb.G6, this.b), this.Q));
        j(textView, hm.U1(f6, hm.L(36.0f), hm.L(60.0f)), hm.U1(f6, hm.L(18.0f), hm.L(22.0f)) - ((textView.getMeasuredHeight() * R1) / 2.0f), R1);
        View view = this.h;
        float R12 = hm.R1(hm.L(36.0f) + measuredWidth3 + hm.L(6.0f), (measuredWidth2 - hm.L(14.0f)) - view.getMeasuredWidth(), f6);
        j(view, R12, hm.U1(f6, hm.L(18.0f), hm.L(22.0f)) - (view.getMeasuredHeight() / 2.0f), 1.0f);
        float R13 = hm.R1(0.7f, 1.0f, f6);
        View view2 = this.n;
        j(view2, (R12 - hm.L(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + (hm.U1(f6, hm.L(18.0f), hm.L(22.0f)) - (view.getMeasuredHeight() / 2.0f)), 1.0f);
        if (nd6.a0) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = view2.getMeasuredWidth();
        }
        view2.setPivotX(measuredWidth);
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(R13);
        view2.setScaleY(R13);
        view2.setAlpha(f6);
        float U1 = hm.U1(f6, hm.L(14.0f), hm.L(60.0f));
        float U12 = hm.U1(f6, hm.L(31.0f), hm.L(36.0f));
        float k = k(f6, 0.0f, 0.6f);
        float k2 = k(f6, 0.3f, 1.0f);
        float R14 = hm.R1(1.0f, 1.0666667f, f6);
        View view3 = this.r;
        j(view3, U1, U12, R14);
        boolean z11 = false;
        if (k < 1.0f) {
            i5 = 0;
        } else {
            i5 = 4;
        }
        view3.setVisibility(i5);
        view3.setAlpha(this.T * (1.0f - k));
        l(view3, k);
        float R15 = hm.R1(0.875f, 1.0f, f6);
        View view4 = this.w;
        j(view4, U1, U12, R15);
        b31 b31Var = this.x;
        b31Var.layout(0, 0, b31Var.getMeasuredWidth(), b31Var.getMeasuredHeight());
        view4.setAlpha(k2);
        if (this.L && k2 > 0.0f) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        view4.setVisibility(i6);
        l(view4, 1.0f - k2);
        boolean z12 = true;
        if (this.b0 < this.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        float L3 = ((hm.L(4.0f) + view4.getMeasuredHeight()) * R15) + U12;
        View view5 = this.s;
        j(view5, U1, L3, 1.0f);
        if (z2) {
            f = (1.0f - this.S) * k2;
        } else {
            f = 0.0f;
        }
        view5.setAlpha(f);
        if (f > 0.0f) {
            i7 = 0;
        } else {
            i7 = 4;
        }
        view5.setVisibility(i7);
        if (z2) {
            i8 = Math.round((1.0f - this.S) * hm.L(24.0f));
        } else {
            i8 = 0;
        }
        int measuredHeight = view4.getMeasuredHeight() + i8;
        if (this.L) {
            L = hm.L(8.0f) + hm.L(36.0f) + measuredHeight;
        } else {
            L = hm.L(40.0f);
        }
        HorizontalScrollView horizontalScrollView3 = this.y;
        horizontalScrollView3.layout(0, L, measuredWidth2, horizontalScrollView3.getMeasuredHeight() + L);
        int i12 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        ArrayList arrayList = this.H;
        if (i12 > 0 && !arrayList.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i9 = 0;
        } else {
            i9 = 4;
        }
        horizontalScrollView3.setVisibility(i9);
        ArrayList arrayList2 = this.F;
        df0[] df0VarArr3 = this.d;
        if (z3 && !this.M && this.e0.length == arrayList.size()) {
            this.M = true;
            float f7 = hm.p;
            if (this.f0.length != arrayList.size()) {
                this.f0 = new String[arrayList.size()];
            }
            int i13 = 0;
            while (i13 < arrayList.size()) {
                String[] strArr = this.f0;
                StringBuilder sb = new StringBuilder();
                boolean z13 = z11;
                sb.append((int) (this.e0[i13] / f7));
                sb.append("_");
                sb.append((int) (this.c0 / f7));
                strArr[i13] = sb.toString();
                s67 s67Var = (s67) arrayList.get(i13);
                if (s67.K4(s67Var.k) && !s67Var.g4()) {
                    boolean z14 = rha.a;
                    if (ga6.e(1024) && !s67Var.x3() && !s67Var.t2() && (s67Var.z0 || s67Var.y0 || (s67Var.B() && sr3.q(this.a).d(s67Var)))) {
                        String str = this.f0[i13];
                        TLRPC.Document F0 = s67Var.F0();
                        i11 = measuredWidth2;
                        z8 = z10;
                        horizontalScrollView2 = horizontalScrollView3;
                        ep5 ep5Var = null;
                        f5 = f7;
                        df0VarArr2 = df0VarArr3;
                        TLRPC.PhotoSize w = ad4.w(F0.thumbs, hm.Y0(z13), z13, null, true);
                        TLRPC.PhotoSize w2 = ad4.w(F0.thumbs, 40, z13, null, z13);
                        ImageReceiver imageReceiver = ((df0) arrayList2.get(i13)).getImageReceiver();
                        z9 = true;
                        imageReceiver.x0 = true;
                        imageReceiver.u0 = true;
                        imageReceiver.M(1);
                        ep5 b = ep5.b(F0);
                        ep5 c = ep5.c(w, F0);
                        if (w2 != null && w2 != w) {
                            ep5Var = ep5.c(w2, F0);
                        }
                        imageReceiver.Y(b, "g", c, str, ep5Var, te4.o(str, "_b"), s67Var.I1, F0.size, null, s67Var, 0);
                        imageReceiver.w0(false);
                        i13++;
                        z12 = z9;
                        df0VarArr3 = df0VarArr2;
                        measuredWidth2 = i11;
                        z10 = z8;
                        horizontalScrollView3 = horizontalScrollView2;
                        f7 = f5;
                        z11 = false;
                    }
                }
                i11 = measuredWidth2;
                z8 = z10;
                horizontalScrollView2 = horizontalScrollView3;
                f5 = f7;
                df0VarArr2 = df0VarArr3;
                z9 = z12;
                n((df0) arrayList2.get(i13), s67Var, hm.Y0(z13), false, this.f0[i13], false);
                i13++;
                z12 = z9;
                df0VarArr3 = df0VarArr2;
                measuredWidth2 = i11;
                z10 = z8;
                horizontalScrollView3 = horizontalScrollView2;
                f7 = f5;
                z11 = false;
            }
            i10 = measuredWidth2;
            z4 = z10;
            horizontalScrollView = horizontalScrollView3;
            df0VarArr = df0VarArr3;
            z6 = z12;
            for (int i14 = 0; i14 < this.O && i14 < arrayList.size(); i14++) {
                n(df0VarArr[i14], (s67) arrayList.get(i14), hm.Y0(false), false, this.f0[i14], true);
            }
            z5 = false;
        } else {
            i10 = measuredWidth2;
            z4 = z10;
            horizontalScrollView = horizontalScrollView3;
            df0VarArr = df0VarArr3;
            z5 = false;
            z6 = true;
        }
        for (int i15 = z5; i15 < arrayList2.size(); i15++) {
            df0 df0Var2 = (df0) arrayList2.get(i15);
            if (i15 < this.O) {
                if (i(i15)) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
            } else {
                f3 = f6;
            }
            df0Var2.setAlpha(f3);
            TextView textView2 = (TextView) this.G.get(i15);
            if (i15 < this.O) {
                f4 = k(f6, 0.6f, 1.0f);
            } else {
                f4 = f6;
            }
            textView2.setAlpha(f4);
        }
        if (i12 <= 0 && this.O >= 3) {
            z7 = z5;
        } else {
            z7 = z6;
        }
        if (z7 != this.N) {
            this.N = z7;
            a(z7);
        }
        if (i12 > 0) {
            for (int i16 = z5; i16 < this.O; i16++) {
                df0VarArr[i16].setRoundRadius(Math.round(hm.U1(f6, hm.L(8.0f), hm.L(10.0f))));
            }
        }
        int L4 = hm.L(11.0f);
        if (!z4) {
            int i17 = i10 - L4;
            if (this.O == 2) {
                L2 = hm.L(100.0f);
            } else {
                L2 = hm.L(72.0f);
            }
            L4 = i17 - L2;
        }
        int L5 = hm.L(10.0f);
        int L6 = hm.L(72.0f);
        int D = um8.D(2.0f, hm.L(72.0f), 2);
        int i18 = z5;
        while (true) {
            int i19 = this.O;
            if (i18 >= i19) {
                break;
            }
            float f8 = L5;
            if (i19 >= 3) {
                y = i18 == 0 ? L4 : (L4 + L6) - D;
                if (i18 == 2) {
                    f8 = (L5 + L6) - D;
                }
            } else {
                y = mk9.y(52.0f, i18, L4);
            }
            if (i12 > 0 && i18 < this.d0.length) {
                y = hm.R1(y, (g() + this.d0[i18]) - horizontalScrollView.getScrollX(), f6);
                f8 = hm.R1(f8, L, f6);
            }
            df0 df0Var3 = df0VarArr[i18];
            int round = Math.round(y);
            int round2 = Math.round(f8);
            df0Var3.layout(round, round2, df0Var3.getMeasuredWidth() + round, df0Var3.getMeasuredHeight() + round2);
            if (i(i18)) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            df0Var3.setAlpha(f2);
            i18++;
        }
        int i20 = z5;
        while (true) {
            TextView[] textViewArr = this.e;
            if (i20 < textViewArr.length) {
                TextView textView3 = textViewArr[i20];
                df0 df0Var4 = df0VarArr[i20];
                int right = df0Var4.getRight() - hm.L(4.0f);
                int bottom = df0Var4.getBottom() - hm.L(4.0f);
                textView3.layout(right - textView3.getMeasuredWidth(), bottom - hm.L(16.0f), right, bottom);
                textView3.setAlpha(1.0f - k(f6, 0.0f, 0.4f));
                i20++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int L2;
        TextView[] textViewArr;
        int L3;
        int L4;
        int L5;
        int[] iArr;
        int L6;
        int L7;
        int size = View.MeasureSpec.getSize(i);
        float f = this.R;
        if (this.K) {
            int L8 = hm.L(40.0f);
            if (this.O == 2) {
                L7 = hm.L(100.0f);
            } else {
                L7 = hm.L(72.0f);
            }
            L = L7 + L8;
        } else {
            L = hm.L(25.0f);
        }
        int i10 = size - L;
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        int i11 = 1073741824;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hm.L(57.0f), Integer.MIN_VALUE);
        TextView textView2 = this.r;
        textView2.measure(makeMeasureSpec, makeMeasureSpec2);
        this.W = Math.max(1, Math.min(3, textView2.getLineCount()));
        textView2.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(this.W * 19), 1073741824));
        int D = um8.D(2.0f, hm.L(72.0f), 2);
        int L9 = hm.L((this.W * 19) + 42);
        if (this.K) {
            i3 = hm.L(94.0f);
        } else {
            i3 = 0;
        }
        this.U = Math.max(L9, i3);
        int L10 = size - hm.L(74.0f);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(L10, 1073741824);
        b31 b31Var = this.x;
        b31Var.measure(makeMeasureSpec3, 0);
        if (this.L) {
            i4 = b31Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.a0 = i4;
        Layout layout = b31Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.a0;
        }
        this.b0 = i5;
        if (i5 < this.a0) {
            z = true;
        } else {
            z = false;
        }
        int round = Math.round(hm.U1(this.S, i5, i6));
        this.w.measure(View.MeasureSpec.makeMeasureSpec(L10, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        this.s.measure(0, View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        if (z) {
            i7 = Math.round((1.0f - this.S) * hm.L(24.0f));
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.H;
        int size2 = arrayList.size();
        if (this.d0.length != size2) {
            this.d0 = new int[size2];
            this.e0 = new int[size2];
        }
        if (size2 == 0) {
            this.c0 = 0;
            i8 = 0;
        } else if (size2 == 1) {
            float b = b((s67) arrayList.get(0));
            float f2 = L10;
            i8 = 0;
            float min = Math.min(f2 / b, Math.min(hm.L(420.0f), f2 * 1.25f));
            this.e0[0] = (int) Math.min(f2, b * min);
            this.c0 = (int) Math.max(min, hm.L(120.0f));
        } else {
            i8 = 0;
            float f3 = L10;
            this.c0 = (int) Math.min(hm.L(220.0f), 0.75f * f3);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float b2 = b((s67) arrayList.get(i12));
                this.d0[i12] = i13;
                int[] iArr2 = this.e0;
                int i14 = i12;
                float f4 = this.c0;
                iArr2[i14] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * b2)));
                i13 = mk9.w(4.0f, this.e0[i14], i13);
                i12 = i14 + 1;
                size2 = size2;
                round = round;
                i11 = 1073741824;
            }
        }
        int i15 = round;
        int i16 = i11;
        this.y.measure(View.MeasureSpec.makeMeasureSpec(size, i16), View.MeasureSpec.makeMeasureSpec(this.c0, i16));
        int L11 = hm.L(36.0f);
        boolean z2 = this.L;
        if (z2) {
            i9 = i15 + i7;
        } else {
            i9 = i8;
        }
        int i17 = L11 + i9;
        if (this.c0 > 0) {
            int i18 = i15 + i7;
            if (z2) {
                L6 = hm.L(8.0f) + hm.L(36.0f) + i18;
            } else {
                L6 = hm.L(40.0f);
            }
            i17 = L6 + this.c0;
        }
        this.V = ow6.e(12.0f, i17, hm.L(60.0f));
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(hm.L(18.0f), 1073741824);
        TextView textView3 = this.n;
        int i19 = i8;
        textView3.measure(i19, makeMeasureSpec4);
        textView.measure(i19, View.MeasureSpec.makeMeasureSpec(hm.L(18.0f), 1073741824));
        if (textView3.getVisibility() == 8) {
            L2 = 0;
        } else {
            L2 = hm.L(10.0f) + textView3.getMeasuredWidth();
        }
        this.f.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (hm.U1(f, ow6.x(28.0f, i10, ceil), ((L10 - ceil) - L2) - hm.L(8.0f)) / hm.R1(0.8666667f, 1.0f, this.R))), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        int round2 = Math.round(hm.U1(f, hm.L(16.0f), hm.L(36.0f)));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(round2, 1073741824), View.MeasureSpec.makeMeasureSpec(round2, 1073741824));
        int i20 = 0;
        while (true) {
            df0[] df0VarArr = this.d;
            if (i20 >= df0VarArr.length) {
                break;
            }
            int i21 = this.O;
            if (i21 >= 3) {
                L4 = D;
            } else if (i21 == 2) {
                L4 = hm.L(48.0f);
            } else {
                L4 = hm.L(72.0f);
            }
            if (this.O >= 3 && i20 > 0) {
                L5 = D;
            } else {
                L5 = hm.L(72.0f);
            }
            if (i20 < this.O) {
                if (i20 < this.e0.length && f > 0.0f) {
                    L4 = Math.round(hm.U1(f, L4, iArr[i20]));
                    L5 = Math.round(hm.U1(f, L5, this.c0));
                }
            }
            df0VarArr[i20].measure(View.MeasureSpec.makeMeasureSpec(L4, 1073741824), View.MeasureSpec.makeMeasureSpec(L5, 1073741824));
            i20++;
        }
        for (TextView textView4 : this.e) {
            if (this.O == 2) {
                L3 = hm.L(40.0f);
            } else {
                L3 = hm.L(64.0f);
            }
            textView4.measure(View.MeasureSpec.makeMeasureSpec(L3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(hm.U1(f, this.U, this.V)));
    }

    public final void p() {
        s67 s67Var;
        float f;
        wa4 wa4Var = this.I;
        if (wa4Var != null && (s67Var = this.J) != null) {
            no7 no7Var = (no7) wa4Var;
            qo7 qo7Var = no7Var.z3;
            po7 po7Var = (po7) qo7Var.V.get(qo7.z0(no7Var.n3, s67Var));
            if (po7Var == null) {
                po7Var = qo7Var.U;
            }
            float f2 = po7Var.a;
            no7 no7Var2 = (no7) this.I;
            po7 po7Var2 = (po7) no7Var2.z3.W.get(qo7.z0(no7Var2.n3, this.J));
            if (po7Var2 != null) {
                f = po7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.R != max || this.S != max2) {
                this.R = max;
                this.S = max2;
                requestLayout();
                invalidate();
            }
        }
    }

    public final TextView q(Context context, int i, int i2) {
        TextView textView = new TextView(context);
        textView.setTextSize(i);
        asb.X(textView, i2, this.b);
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
        return textView;
    }

    public void setHost(wa4 wa4Var) {
        this.I = wa4Var;
    }

    public void setMessage(s67 s67Var) {
        m(s67Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
