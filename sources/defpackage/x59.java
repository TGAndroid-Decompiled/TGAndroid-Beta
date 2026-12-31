package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class x59 extends FrameLayout {
    public final nd0 a;
    public final ImageReceiver b;
    public final ysa c;
    public final xg2 d;
    public final ImageView e;
    public final wue f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public x59(wue wueVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new nd0((wue) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = wueVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        ysa ysaVar = new ysa(context);
        this.c = ysaVar;
        ysaVar.setLines(2);
        ysaVar.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(ysaVar, ave.t6, wueVar);
        ysaVar.setTextSize(1, 14.0f);
        boolean z2 = rf6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(ysaVar, g2i.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231637);
            bwe.s(imageView, ave.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (rf6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, g2i.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        xg2 xg2Var = new xg2(21, wueVar, getContext());
        this.d = xg2Var;
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, g2i.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(b69 b69Var, String str, boolean z) {
        boolean z2;
        tcd tcdVar;
        TLRPC.Photo photo;
        long j;
        String str2;
        tq5 tq5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (b69Var != null) {
            z2 = b69Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) b69Var.b);
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        int i = ave.A6;
        wue wueVar = this.f;
        spannableStringBuilder.setSpan(new nq4(i, wueVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            nq4 nq4Var = new nq4(ave.i6, wueVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(nq4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        z77 z77Var = b69Var.e;
        ysa ysaVar = this.c;
        if (z77Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = b69Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = b69Var.e.v;
            }
            CharSequence m = wx3.m(new SpannableStringBuilder(charSequence), ysaVar.getPaint().getFontMetricsInt(), false, null, 0);
            fac facVar = b69Var.e.k;
            if (facVar != null) {
                z77.Q5(m, facVar.entities, ysaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (b69Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = pm.q.x - pm.M(80.0f);
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(b69Var.a() - 1);
            this.n[0] = (int) (s0Var.c.c + pm.M(10.0f));
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ysaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ysaVar.setText(spannableStringBuilder);
        int i3 = zhf.w0;
        mfc r1 = z77.r1(b69Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (r1 != null) {
            TLRPC.Photo photo2 = r1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = le4.y(photo2.sizes, pm.M(36.0f), true, null, true);
                tq5 f = tq5.f(y, r1.photo);
                z77 z77Var2 = b69Var.e;
                BitmapDrawable bitmapDrawable = z77Var2.I1;
                if (y != null) {
                    j2 = y.size;
                }
                imageReceiver.a0(f, "36_36", bitmapDrawable, j2, null, z77Var2, 0);
                imageReceiver.o0(pm.M(4.0f));
            } else if (r1.document != null && (z77.Z4(b69Var.e.k) || b69Var.e.G4())) {
                TLRPC.PhotoSize y2 = le4.y(r1.document.thumbs, pm.M(36.0f), true, null, true);
                TLRPC.Document document = r1.document;
                if (y2 == null) {
                    tq5 c = tq5.c(document);
                    j = r1.document.size;
                    tq5Var = c;
                    str2 = "g";
                } else {
                    tq5 f2 = tq5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    tq5Var = f2;
                }
                long j3 = j;
                z77 z77Var3 = b69Var.e;
                imageReceiver.a0(tq5Var, str2, z77Var3.I1, j3, null, z77Var3, 0);
                imageReceiver.o0(pm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (r1 != null && (tcdVar = r1.webpage) != null && (photo = tcdVar.photo) != null) {
            TLRPC.PhotoSize y3 = le4.y(photo.sizes, pm.M(36.0f), true, null, true);
            tq5 f3 = tq5.f(y3, r1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = b69Var.e.I1;
            if (y3 != null) {
                j2 = y3.size;
            }
            imageReceiver.a0(f3, "36_36", bitmapDrawable2, j2, null, r1.webpage, 0);
            imageReceiver.o0(pm.M(4.0f));
        } else {
            s8d f4 = zhf.h(i3).f();
            nd0 nd0Var = this.a;
            nd0Var.p(f4);
            imageReceiver.S(zhf.h(i3).f(), nd0Var, null);
            imageReceiver.o0(pm.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (rf6.a0) {
            M = getMeasuredWidth() - pm.M(51.0f);
        } else {
            M = pm.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, pm.M(7.0f), pm.M(36.0f), pm.M(36.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = ave.V0(this.f);
            if (V0 == null) {
                V0 = ave.h0;
            }
            Paint paint = V0;
            float f3 = 64.0f;
            if (rf6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = pm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!rf6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - pm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f) + (this.r ? 1 : 0), 1073741824));
    }

    public void setReorder(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.e.animate();
        if (z && !this.h) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).start();
    }
}
