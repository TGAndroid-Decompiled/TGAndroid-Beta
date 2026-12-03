package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class xz7 {
    public final long a;
    public final float b;
    public final float c;
    public final k79 d;
    public final Paint e;
    public final ImageReceiver f;
    public final mqb g;
    public boolean h;
    public final tm i;
    public final tm j;

    public xz7(yz7 yz7Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        gad gadVar = Utilities.c;
        this.b = Utilities.l(gadVar.nextFloat());
        this.c = Utilities.l(gadVar.nextFloat());
        if (z) {
            int[] iArr = yz7Var.f;
            k79 k79Var = new k79(iArr[gadVar.nextInt(iArr.length)], ol.M(70.0f), ol.M(70.0f));
            this.d = k79Var;
            k79Var.N(view);
            k79Var.F(true);
            k79Var.G(0);
            k79Var.start();
        }
        TLObject b2 = yg7.s1(i).b2(j);
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(ol.M(2.0f), ol.M(2.0f), ol.M(14.0f), ol.M(14.0f));
        imageReceiver.q0(ol.M(7.0f));
        imageReceiver.U(b2, oc0Var, null);
        view.addOnAttachStateChangeListener(new ed(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        mo2 mo2Var = new mo2(2131232775, 0);
        mo2Var.H = 0.875f;
        spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) of6.E(i2, ','));
        this.g = new mqb(spannableStringBuilder, 10.0f, ol.o1("fonts/num.otf"));
        tm tmVar = new tm(2000L, view, new LinearInterpolator());
        this.i = tmVar;
        tmVar.e(true, 0.0f);
        tmVar.e(false, 1.0f);
        this.j = new tm(view, 350L, 240L, j63.h);
    }
}
