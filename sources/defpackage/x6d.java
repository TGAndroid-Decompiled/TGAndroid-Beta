package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class x6d extends FrameLayout {
    public static final int f = 0;
    public final ewb a;
    public final ui9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public x6d(Context context, ewb ewbVar) {
        super(context);
        ui9 ui9Var = new ui9(this);
        this.b = ui9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = ewbVar;
        int w0 = jwb.w0(jwb.Xl, ewbVar);
        ui9Var.B = w0;
        ui9Var.A = w0;
        ui9Var.z = w0;
        ui9Var.x = jwb.r1(0.1f, w0);
        ui9Var.j = false;
        ui9Var.i = false;
        ui9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        ui9 ui9Var = this.b;
        float[] fArr = ui9Var.e;
        float M = am.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = ui9Var.e;
        float M2 = am.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, am.M(3.0f), getHeight());
        ui9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(TLRPC.WebPage webPage) {
        boolean z;
        float f2;
        removeAllViews();
        if (webPage.photo != null) {
            z = true;
        } else {
            z = false;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = webPage.site_name;
        ewb ewbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(am.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            hxb.X(textView, jwb.Xl, ewbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(am.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            hxb.X(textView2, jwb.j5, ewbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            hxb.X(textView3, jwb.j5, ewbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, b1f.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, b1f.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            lf0 lf0Var = new lf0(getContext());
            lf0Var.setRoundRadius(am.M(6.0f));
            int M = am.M(6.0f);
            int i = jwb.j5;
            ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.08f, jwb.w0(i, ewbVar)));
            dxb K = hxb.K(0.08f, i);
            lf0Var.setBackground(b0);
            hxb.j(lf0Var, b0, K, null, ewbVar);
            addView(lf0Var, b1f.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = gf4.x(webPage.photo.sizes, 40, false, null, false);
            lf0Var.i(1, 0L, vs5.f(gf4.x(webPage.photo.sizes, am.M(36.0f), false, x, true), webPage.photo), vs5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(am.M(10.0f), am.M(2.0f), am.M(7.0f), am.M(6.0f));
    }
}
