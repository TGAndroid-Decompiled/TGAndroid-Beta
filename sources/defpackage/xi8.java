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
public final class xi8 extends bk8 {
    public final Rect N;
    public final PhotoViewer O;

    public xi8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, b8 b8Var) {
        super(context);
        this.O = photoViewer;
        this.a = nic.t0;
        this.w = new ArrayList();
        this.M = new vj8(this, (byte) 1);
        this.b = photoViewer2;
        this.r = b8Var;
        jx3 jx3Var = new jx3(this, context, context, (byte) 1);
        this.f = jx3Var;
        jx3Var.getSettings().setJavaScriptEnabled(true);
        jx3Var.getSettings().setDomStorageEnabled(true);
        jx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        jx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(jx3Var, true);
        jx3Var.setWebViewClient(new fv(this, (byte) 2));
        addView(jx3Var, j0f.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, j0f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.y6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, j0f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = lvb.n6;
        jwb.X(textView2, i, null);
        textView2.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        int i2 = dvb.a;
        textView2.setBackground(dvb.d(0, dvb.b(lvb.w0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, j0f.t(-2, -2, 1, 0, 8, 0, 0));
        tb tbVar = new tb((byte) 28, context, this);
        this.h = tbVar;
        tbVar.setBackgroundColor(-16777216);
        tbVar.setVisibility(4);
        addView(tbVar, j0f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, j0f.e(-2, -2, 17));
        this.N = new Rect();
    }

    public final void j(Canvas canvas, int i, int i2) {
        Bitmap n = this.O.B4.n();
        if (n != null) {
            float min = Math.min(i / n.getWidth(), i2 / n.getHeight());
            int width = (int) (n.getWidth() * min);
            int height = (int) (n.getHeight() * min);
            int i3 = (i2 - height) / 2;
            int i4 = (i - width) / 2;
            Rect rect = this.N;
            rect.set(i4, i3, width + i4, height + i3);
            canvas.drawBitmap(n, (Rect) null, rect, (Paint) null);
        }
    }
}
