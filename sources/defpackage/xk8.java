package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.webkit.CookieManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class xk8 extends zl8 {
    public final Rect Q;
    public final PhotoViewer R;

    public xk8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, a8 a8Var) {
        super(context);
        this.R = photoViewer;
        this.a = b6f.w0;
        this.w = new ArrayList();
        this.P = new hh8(this, (byte) 16);
        this.b = photoViewer2;
        this.r = a8Var;
        cz3 cz3Var = new cz3(this, context, context, (byte) 1);
        this.f = cz3Var;
        cz3Var.getSettings().setJavaScriptEnabled(true);
        cz3Var.getSettings().setDomStorageEnabled(true);
        cz3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        cz3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(cz3Var, true);
        cz3Var.setWebViewClient(new bw(this, (byte) 2));
        addView(cz3Var, nqh.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, nqh.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        cke.X(textView, aje.s6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, nqh.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = aje.h6;
        cke.X(textView2, i, null);
        textView2.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        int i2 = sie.a;
        textView2.setBackground(sie.d(0, sie.b(aje.v0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, nqh.t(-2, -2, 1, 0, 8, 0, 0));
        ub ubVar = new ub((byte) 29, context, this);
        this.h = ubVar;
        ubVar.setBackgroundColor(-16777216);
        ubVar.setVisibility(4);
        addView(ubVar, nqh.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, nqh.e(-2, -2, 17));
        this.Q = new Rect();
    }

    public final void i(Canvas canvas, int i, int i2) {
        Bitmap m = this.R.E4.m();
        if (m != null) {
            float min = Math.min(i / m.getWidth(), i2 / m.getHeight());
            int width = (int) (m.getWidth() * min);
            int height = (int) (m.getHeight() * min);
            int i3 = (i2 - height) / 2;
            int i4 = (i - width) / 2;
            Rect rect = this.Q;
            rect.set(i4, i3, width + i4, height + i3);
            canvas.drawBitmap(m, (Rect) null, rect, (Paint) null);
        }
    }
}
