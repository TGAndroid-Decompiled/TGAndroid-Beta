package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class y31 extends z21 {
    public final ca9 a;
    public final io b;
    public final io c;

    public y31(Context context, ewb ewbVar) {
        super(context, ewbVar);
        int i = jwb.wj;
        getThemedColor(i);
        setBackground(getThemedColor(jwb.uj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, b1f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(jwb.vj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        io ioVar = new io(context, true, true, true);
        this.b = ioVar;
        ioVar.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        hxb.U(ioVar, i, ewbVar);
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setTypeface(am.o());
        ioVar.setEllipsizeByGradient(true);
        linearLayout.addView(ioVar, b1f.o(-1, 20));
        io ioVar2 = new io(context, true, true, true);
        this.c = ioVar2;
        ioVar2.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        hxb.U(ioVar2, i, ewbVar);
        ioVar2.setTypeface(Typeface.SANS_SERIF);
        ioVar2.setTextSize(am.M(13.0f));
        ioVar2.setEllipsizeByGradient(true);
        linearLayout.addView(ioVar2, b1f.o(-1, 18));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
