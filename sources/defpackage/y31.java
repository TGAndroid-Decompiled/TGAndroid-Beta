package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class y31 extends z21 {
    public final la9 a;
    public final io b;
    public final io c;

    public y31(Context context, iwb iwbVar) {
        super(context, iwbVar);
        int i = nwb.wj;
        getThemedColor(i);
        setBackground(getThemedColor(nwb.uj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, k1f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(nwb.vj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        io ioVar = new io(context, true, true, true);
        this.b = ioVar;
        ioVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        lxb.U(ioVar, i, iwbVar);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setTypeface(bm.o());
        ioVar.setEllipsizeByGradient(true);
        linearLayout.addView(ioVar, k1f.o(-1, 20));
        io ioVar2 = new io(context, true, true, true);
        this.c = ioVar2;
        ioVar2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        lxb.U(ioVar2, i, iwbVar);
        ioVar2.setTypeface(Typeface.SANS_SERIF);
        ioVar2.setTextSize(bm.M(13.0f));
        ioVar2.setEllipsizeByGradient(true);
        linearLayout.addView(ioVar2, k1f.o(-1, 18));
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
