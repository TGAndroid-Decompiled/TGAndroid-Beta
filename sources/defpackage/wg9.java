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
public final class wg9 extends FrameLayout {
    public final ld0 a;
    public final ImageReceiver b;
    public final h7b c;
    public final ck2 d;
    public final ImageView e;
    public final f6c f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public wg9(f6c f6cVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new ld0((f6c) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = f6cVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        h7b h7bVar = new h7b(context);
        this.c = h7bVar;
        h7bVar.setLines(2);
        h7bVar.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(h7bVar, j6c.t6, f6cVar);
        h7bVar.setTextSize(1, 14.0f);
        boolean z2 = on6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(h7bVar, zdf.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231636);
            m7c.s(imageView, j6c.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (on6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, zdf.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        ck2 ck2Var = new ck2(21, f6cVar, getContext());
        this.d = ck2Var;
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        addView(ck2Var, zdf.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(ah9 ah9Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        qy5 qy5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (ah9Var != null) {
            z2 = ah9Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) ah9Var.b);
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        int i = j6c.A6;
        f6c f6cVar = this.f;
        spannableStringBuilder.setSpan(new bw4(i, f6cVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            bw4 bw4Var = new bw4(j6c.i6, f6cVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(bw4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        ug7 ug7Var = ah9Var.e;
        h7b h7bVar = this.c;
        if (ug7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = ah9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = ah9Var.e.v;
            }
            CharSequence m = m14.m(new SpannableStringBuilder(charSequence), h7bVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = ah9Var.e.k;
            if (message != null) {
                ug7.H5(m, message.entities, h7bVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (ah9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = cm.q.x - cm.M(80.0f);
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(ah9Var.a() - 1);
            this.n[0] = (int) (s0Var.c.c + cm.M(10.0f));
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, h7bVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        h7bVar.setText(spannableStringBuilder);
        int i3 = ztc.w0;
        TLRPC.MessageMedia n1 = ug7.n1(ah9Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = kj4.x(photo2.sizes, cm.M(36.0f), true, null, true);
                qy5 f = qy5.f(x, n1.photo);
                ug7 ug7Var2 = ah9Var.e;
                BitmapDrawable bitmapDrawable = ug7Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.b0(f, "36_36", bitmapDrawable, j2, null, ug7Var2, 0);
                imageReceiver.p0(cm.M(4.0f));
            } else if (n1.document != null && (ug7.Q4(ah9Var.e.k) || ah9Var.e.x4())) {
                TLRPC.PhotoSize x2 = kj4.x(n1.document.thumbs, cm.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    qy5 b = qy5.b(document);
                    j = n1.document.size;
                    qy5Var = b;
                    str2 = "g";
                } else {
                    qy5 f2 = qy5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    qy5Var = f2;
                }
                long j3 = j;
                ug7 ug7Var3 = ah9Var.e;
                imageReceiver.b0(qy5Var, str2, ug7Var3.I1, j3, null, ug7Var3, 0);
                imageReceiver.p0(cm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 != null && (webPage = n1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = kj4.x(photo.sizes, cm.M(36.0f), true, null, true);
            qy5 f3 = qy5.f(x3, n1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = ah9Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.b0(f3, "36_36", bitmapDrawable2, j2, null, n1.webpage, 0);
            imageReceiver.p0(cm.M(4.0f));
        } else {
            TLRPC.User f4 = ztc.h(i3).f();
            ld0 ld0Var = this.a;
            ld0Var.q(f4);
            imageReceiver.T(ztc.h(i3).f(), ld0Var, null);
            imageReceiver.p0(cm.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (on6.a0) {
            M = getMeasuredWidth() - cm.M(51.0f);
        } else {
            M = cm.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, cm.M(7.0f), cm.M(36.0f), cm.M(36.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint T0 = j6c.T0(this.f);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            Paint paint = T0;
            float f3 = 64.0f;
            if (on6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = cm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!on6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - cm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
