package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class z33 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        usb usbVar = (usb) view;
        usbVar.c(yfcVar.m, yfcVar.o, !yfcVar.j);
        hxa hxaVar = usbVar.a;
        if (yfcVar.m instanceof SpannableStringBuilder) {
            hxaVar.setTextSize(1, 13.0f);
            hxaVar.setTranslationY(ul.M(2.0f));
            hxaVar.setTypeface(ul.p1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        usb usbVar = new usb(nvbVar, context, true);
        qwb.h(svb.d6, nvbVar, usbVar);
        Drawable mutate = context.getDrawable(2131232111).mutate();
        qwb.x(usbVar, mutate, svb.L6, nvbVar, PorterDuff.Mode.MULTIPLY);
        usbVar.setImage(mutate);
        usbVar.setImageClickListener(new xc1(this, context, usbVar));
        return usbVar;
    }
}
