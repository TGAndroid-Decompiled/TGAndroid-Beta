package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class wh5 extends FrameLayout {
    public final int a;
    public final ysb b;
    public ArrayList c;
    public final FrameLayout d;
    public final tec e;
    public final oec f;
    public shc h;

    public wh5(int i, ysb ysbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = ysbVar;
        tec tecVar = new tec(activity, i, 0, false, new fw4(this, (byte) 11), new vh5(this), new vh5(this), ysbVar);
        this.e = tecVar;
        tecVar.setClipToPadding(false);
        oec oecVar = (oec) tecVar.getAdapter();
        this.f = oecVar;
        oecVar.r = false;
        addView(tecVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = ctb.m6;
        aub.s(imageView, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, uxe.e(56, 56, 49));
        TextView textView = new TextView(activity);
        aub.X(textView, i2, ysbVar);
        textView.setText(ve6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, uxe.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, uxe.e(210, -2, 17));
        tecVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(shc shcVar) {
        this.h = shcVar;
    }

    public void setOnScrollListener(oc9 oc9Var) {
        this.e.j(oc9Var);
    }
}
