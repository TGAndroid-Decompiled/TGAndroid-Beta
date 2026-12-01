package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class vy8 extends yx0 {
    public long h1;

    public vy8(Context context, long j, TL_stars.SavedStarGift savedStarGift, ysb ysbVar, khc khcVar) {
        super(1, ysbVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = u5f.b(context, 20.0f, ctb.G6, true, ysbVar);
        b.setText(ve6.M0(2131749819, null));
        linearLayout.addView(b, uxe.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = u5f.b(context, 14.0f, ctb.y6, false, ysbVar);
        b2.setText(ve6.M0(2131749820, null));
        linearLayout.addView(b2, uxe.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o51 o51Var = new o51(ysbVar, context, true);
        z1b D = i2b.v(this.a, false).D(j, true);
        tec tecVar = new tec(context, this.a, 0, false, new td7(this, D, (byte) 9), new vc8(this, o51Var, (byte) 16), null, ysbVar);
        tecVar.setSpanCount(3);
        tecVar.setOverScrollMode(2);
        tecVar.setScrollEnabled(false);
        linearLayout.addView(tecVar, uxe.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o51Var.i(ve6.M0(2131749821, null), false, true);
        linearLayout.addView(o51Var, uxe.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o51Var.setEnabled(false);
        o51Var.setOnClickListener(new bg(this, D, savedStarGift, khcVar, (byte) 15));
        this.N = linearLayout;
    }
}
