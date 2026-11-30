package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class yg5 extends FrameLayout {
    public final int a;
    public final trb b;
    public ArrayList c;
    public final FrameLayout d;
    public final odc e;
    public final jdc f;
    public ngc h;

    public yg5(int i, trb trbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = trbVar;
        odc odcVar = new odc(activity, i, 0, false, new iv4(this, (byte) 11), new xg5(this), new xg5(this), trbVar);
        this.e = odcVar;
        odcVar.setClipToPadding(false);
        jdc jdcVar = (jdc) odcVar.getAdapter();
        this.f = jdcVar;
        jdcVar.r = false;
        addView(odcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = xrb.m6;
        vsb.s(imageView, i2, trbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, rwe.e(56, 56, 49));
        TextView textView = new TextView(activity);
        vsb.X(textView, i2, trbVar);
        textView.setText(xd6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, rwe.e(210, -2, 17));
        odcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(ngc ngcVar) {
        this.h = ngcVar;
    }

    public void setOnScrollListener(kb9 kb9Var) {
        this.e.j(kb9Var);
    }
}
