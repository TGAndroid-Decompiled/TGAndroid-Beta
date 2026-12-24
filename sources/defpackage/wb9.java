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
public final class wb9 extends FrameLayout {
    public final ad0 a;
    public final ImageReceiver b;
    public final j1b c;
    public final yi2 d;
    public final ImageView e;
    public final k0c f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public wb9(k0c k0cVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new ad0((k0c) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = k0cVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        j1b j1bVar = new j1b(context);
        this.c = j1bVar;
        j1bVar.setLines(2);
        j1bVar.setEllipsize(TextUtils.TruncateAt.END);
        r1c.X(j1bVar, p0c.t6, k0cVar);
        j1bVar.setTextSize(1, 14.0f);
        boolean z2 = wi6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(j1bVar, o6f.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231636);
            r1c.s(imageView, p0c.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (wi6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, o6f.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        yi2 yi2Var = new yi2(21, k0cVar, getContext());
        this.d = yi2Var;
        yi2Var.b(-1, p0c.X5, p0c.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, o6f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(ac9 ac9Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        gu5 gu5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (ac9Var != null) {
            z2 = ac9Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) ac9Var.b);
        spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
        int i = p0c.A6;
        k0c k0cVar = this.f;
        spannableStringBuilder.setSpan(new fs4(i, k0cVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            fs4 fs4Var = new fs4(p0c.i6, k0cVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(fs4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        fc7 fc7Var = ac9Var.e;
        j1b j1bVar = this.c;
        if (fc7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = ac9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = ac9Var.e.v;
            }
            CharSequence m = sy3.m(new SpannableStringBuilder(charSequence), j1bVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = ac9Var.e.k;
            if (message != null) {
                fc7.M5(m, message.entities, j1bVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (ac9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = bm.q.x - bm.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(ac9Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + bm.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, j1bVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        j1bVar.setText(spannableStringBuilder);
        int i3 = znc.t0;
        TLRPC.MessageMedia q1 = fc7.q1(ac9Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (q1 != null) {
            TLRPC.Photo photo2 = q1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = uf4.y(photo2.sizes, bm.M(36.0f), true, null, true);
                gu5 f = gu5.f(y, q1.photo);
                fc7 fc7Var2 = ac9Var.e;
                BitmapDrawable bitmapDrawable = fc7Var2.I1;
                if (y != null) {
                    j2 = y.size;
                }
                imageReceiver.a0(f, "36_36", bitmapDrawable, j2, null, fc7Var2, 0);
                imageReceiver.o0(bm.M(4.0f));
            } else if (q1.document != null && (fc7.V4(ac9Var.e.k) || ac9Var.e.C4())) {
                TLRPC.PhotoSize y2 = uf4.y(q1.document.thumbs, bm.M(36.0f), true, null, true);
                TLRPC.Document document = q1.document;
                if (y2 == null) {
                    gu5 b = gu5.b(document);
                    j = q1.document.size;
                    gu5Var = b;
                    str2 = "g";
                } else {
                    gu5 f2 = gu5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    gu5Var = f2;
                }
                long j3 = j;
                fc7 fc7Var3 = ac9Var.e;
                imageReceiver.a0(gu5Var, str2, fc7Var3.I1, j3, null, fc7Var3, 0);
                imageReceiver.o0(bm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (q1 != null && (webPage = q1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize y3 = uf4.y(photo.sizes, bm.M(36.0f), true, null, true);
            gu5 f3 = gu5.f(y3, q1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = ac9Var.e.I1;
            if (y3 != null) {
                j2 = y3.size;
            }
            imageReceiver.a0(f3, "36_36", bitmapDrawable2, j2, null, q1.webpage, 0);
            imageReceiver.o0(bm.M(4.0f));
        } else {
            TLRPC.User f4 = znc.h(i3).f();
            ad0 ad0Var = this.a;
            ad0Var.q(f4);
            imageReceiver.S(znc.h(i3).f(), ad0Var, null);
            imageReceiver.o0(bm.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (wi6.a0) {
            M = getMeasuredWidth() - bm.M(51.0f);
        } else {
            M = bm.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, bm.M(7.0f), bm.M(36.0f), bm.M(36.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = p0c.U0(this.f);
            if (U0 == null) {
                U0 = p0c.h0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (wi6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!wi6.a0) {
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
