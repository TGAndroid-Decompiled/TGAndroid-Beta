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
public final class y79 extends FrameLayout {
    public final uc0 a;
    public final ImageReceiver b;
    public final hxa c;
    public final ii2 d;
    public final ImageView e;
    public final nvb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public y79(nvb nvbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new uc0((nvb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = nvbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        hxa hxaVar = new hxa(context);
        this.c = hxaVar;
        hxaVar.setLines(2);
        hxaVar.setEllipsize(TextUtils.TruncateAt.END);
        qwb.X(hxaVar, svb.z6, nvbVar);
        hxaVar.setTextSize(1, 14.0f);
        boolean z2 = fg6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(hxaVar, n0f.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            qwb.s(imageView, svb.Ji, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (fg6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, n0f.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        ii2 ii2Var = new ii2(21, nvbVar, getContext());
        this.d = ii2Var;
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(3);
        addView(ii2Var, n0f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(c89 c89Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        sr5 sr5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (c89Var != null) {
            z2 = c89Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) c89Var.b);
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        int i = svb.G6;
        nvb nvbVar = this.f;
        spannableStringBuilder.setSpan(new lr4(i, nvbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            lr4 lr4Var = new lr4(svb.o6, nvbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(lr4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        k97 k97Var = c89Var.e;
        hxa hxaVar = this.c;
        if (k97Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = c89Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = c89Var.e.v;
            }
            CharSequence m = yx3.m(new SpannableStringBuilder(charSequence), hxaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = c89Var.e.k;
            if (message != null) {
                k97.C5(m, message.entities, hxaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (c89Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = ul.q.x - ul.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(c89Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + ul.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, hxaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        hxaVar.setText(spannableStringBuilder);
        int i3 = uic.t0;
        TLRPC.MessageMedia n1 = k97.n1(c89Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = df4.x(photo2.sizes, ul.M(36.0f), true, null, true);
                sr5 f = sr5.f(x, n1.photo);
                k97 k97Var2 = c89Var.e;
                BitmapDrawable bitmapDrawable = k97Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, k97Var2, 0);
                imageReceiver.q0(ul.M(4.0f));
            } else if (n1.document != null && (k97.L4(c89Var.e.k) || c89Var.e.t4())) {
                TLRPC.PhotoSize x2 = df4.x(n1.document.thumbs, ul.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    sr5 b = sr5.b(document);
                    j = n1.document.size;
                    sr5Var = b;
                    str2 = "g";
                } else {
                    sr5 f2 = sr5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    sr5Var = f2;
                }
                long j3 = j;
                k97 k97Var3 = c89Var.e;
                imageReceiver.c0(sr5Var, str2, k97Var3.I1, j3, null, k97Var3, 0);
                imageReceiver.q0(ul.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 != null && (webPage = n1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = df4.x(photo.sizes, ul.M(36.0f), true, null, true);
            sr5 f3 = sr5.f(x3, n1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = c89Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, n1.webpage, 0);
            imageReceiver.q0(ul.M(4.0f));
        } else {
            TLRPC.User f4 = uic.h(i3).f();
            uc0 uc0Var = this.a;
            uc0Var.q(f4);
            imageReceiver.U(uic.h(i3).f(), uc0Var, null);
            imageReceiver.q0(ul.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (fg6.a0) {
            M = getMeasuredWidth() - ul.M(51.0f);
        } else {
            M = ul.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, ul.M(7.0f), ul.M(36.0f), ul.M(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = svb.V0("paintDivider", this.f);
            if (V0 == null) {
                V0 = svb.j0;
            }
            Paint paint = V0;
            float f3 = 64.0f;
            if (fg6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = ul.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fg6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - ul.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
