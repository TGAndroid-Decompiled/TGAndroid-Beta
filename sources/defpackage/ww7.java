package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class ww7 {
    public final long a;
    public final float b;
    public final float c;
    public final j49 d;
    public final Paint e;
    public final ImageReceiver f;
    public final enb g;
    public boolean h;
    public final lm i;
    public final lm j;

    public ww7(xw7 xw7Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        l6d l6dVar = Utilities.c;
        this.b = Utilities.l(l6dVar.nextFloat());
        this.c = Utilities.l(l6dVar.nextFloat());
        if (z) {
            int[] iArr = xw7Var.f;
            j49 j49Var = new j49(iArr[l6dVar.nextInt(iArr.length)], gl.M(70.0f), gl.M(70.0f));
            this.d = j49Var;
            j49Var.M(view);
            j49Var.E(true);
            j49Var.F(0);
            j49Var.start();
        }
        TLObject b2 = ce7.s1(i).b2(j);
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(gl.M(2.0f), gl.M(2.0f), gl.M(14.0f), gl.M(14.0f));
        imageReceiver.q0(gl.M(7.0f));
        imageReceiver.U(b2, rb0Var, null);
        view.addOnAttachStateChangeListener(new wc(this, (byte) 11));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        fn2 fn2Var = new fn2(2131232774, 0);
        fn2Var.H = 0.875f;
        spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) sc6.E(i2, ','));
        this.g = new enb(spannableStringBuilder, 10.0f, gl.o1("fonts/num.otf"));
        lm lmVar = new lm(2000L, view, new LinearInterpolator());
        this.i = lmVar;
        lmVar.e(true, 0.0f);
        lmVar.e(false, 1.0f);
        this.j = new lm(view, 350L, 240L, t43.h);
    }
}
