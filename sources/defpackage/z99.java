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
public final class z99 extends FrameLayout {
    public final ad0 a;
    public final ImageReceiver b;
    public final lza c;
    public final yi2 d;
    public final ImageView e;
    public final ayb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public z99(ayb aybVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new ad0((ayb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = aybVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        lza lzaVar = new lza(context);
        this.c = lzaVar;
        lzaVar.setLines(2);
        lzaVar.setEllipsize(TextUtils.TruncateAt.END);
        gzb.X(lzaVar, eyb.t6, aybVar);
        lzaVar.setTextSize(1, 14.0f);
        boolean z2 = ii6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(lzaVar, j3f.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            gzb.s(imageView, eyb.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (ii6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, j3f.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        yi2 yi2Var = new yi2(21, aybVar, getContext());
        this.d = yi2Var;
        yi2Var.b(-1, eyb.X5, eyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, j3f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(da9 da9Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        tt5 tt5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (da9Var != null) {
            z2 = da9Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) da9Var.b);
        spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
        int i = eyb.A6;
        ayb aybVar = this.f;
        spannableStringBuilder.setSpan(new fs4(i, aybVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            fs4 fs4Var = new fs4(eyb.i6, aybVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(fs4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        bb7 bb7Var = da9Var.e;
        lza lzaVar = this.c;
        if (bb7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = da9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = da9Var.e.v;
            }
            CharSequence m = ry3.m(new SpannableStringBuilder(charSequence), lzaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = da9Var.e.k;
            if (message != null) {
                bb7.E5(m, message.entities, lzaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (da9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = bm.q.x - bm.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(da9Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + bm.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, lzaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        lzaVar.setText(spannableStringBuilder);
        int i3 = glc.t0;
        TLRPC.MessageMedia n1 = bb7.n1(da9Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = xf4.x(photo2.sizes, bm.M(36.0f), true, null, true);
                tt5 f = tt5.f(x, n1.photo);
                bb7 bb7Var2 = da9Var.e;
                BitmapDrawable bitmapDrawable = bb7Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, bb7Var2, 0);
                imageReceiver.q0(bm.M(4.0f));
            } else if (n1.document != null && (bb7.N4(da9Var.e.k) || da9Var.e.u4())) {
                TLRPC.PhotoSize x2 = xf4.x(n1.document.thumbs, bm.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    tt5 b = tt5.b(document);
                    j = n1.document.size;
                    tt5Var = b;
                    str2 = "g";
                } else {
                    tt5 f2 = tt5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    tt5Var = f2;
                }
                long j3 = j;
                bb7 bb7Var3 = da9Var.e;
                imageReceiver.c0(tt5Var, str2, bb7Var3.I1, j3, null, bb7Var3, 0);
                imageReceiver.q0(bm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 != null && (webPage = n1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = xf4.x(photo.sizes, bm.M(36.0f), true, null, true);
            tt5 f3 = tt5.f(x3, n1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = da9Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, n1.webpage, 0);
            imageReceiver.q0(bm.M(4.0f));
        } else {
            TLRPC.User f4 = glc.h(i3).f();
            ad0 ad0Var = this.a;
            ad0Var.q(f4);
            imageReceiver.U(glc.h(i3).f(), ad0Var, null);
            imageReceiver.q0(bm.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (ii6.a0) {
            M = getMeasuredWidth() - bm.M(51.0f);
        } else {
            M = bm.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, bm.M(7.0f), bm.M(36.0f), bm.M(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint T0 = eyb.T0(this.f);
            if (T0 == null) {
                T0 = eyb.h0;
            }
            Paint paint = T0;
            float f3 = 64.0f;
            if (ii6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ii6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - bm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
