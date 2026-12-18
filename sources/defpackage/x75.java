package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public abstract class x75 extends jz0 {
    public static final int k1 = 0;

    public x75(Activity activity, e eVar) {
        super(activity, true);
        int i;
        int i2 = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = nk4.m(activity, 1);
        this.Q = m;
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(true);
        imageView.f(2131624334, 120, 120, null);
        imageView.d();
        m.addView((View) imageView, zdf.t(160, 160, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        wz8.w(textView, 1, 24.0f);
        wz8.y(textView, j6c.d5, null, null, 2131749256);
        m.addView(textView, zdf.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, zdf.t(-2, -2, 1, 0, 12, 0, 0));
        int i3 = 0;
        while (true) {
            if (i3 < 3) {
                LinearLayout m2 = nk4.m(activity, i2);
                if (on6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                linearLayout.addView(m2, zdf.t(-2, -2, i, 0, 8, 0, 0));
                ImageView imageView2 = new ImageView(activity);
                int i4 = j6c.l5;
                m7c.s(imageView2, i4, null, PorterDuff.Mode.MULTIPLY);
                imageView2.setImageResource(2131231632);
                TextView textView2 = new TextView(activity);
                int i5 = i2;
                textView2.setTextSize(1, 15.0f);
                m7c.X(textView2, i4, null);
                textView2.setGravity((on6.a0 ? 5 : 3) | 16);
                textView2.setMaxWidth(cm.M(260.0f));
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            textView2.setText(on6.M0(2131749258, null));
                        }
                    } else {
                        textView2.setText(on6.M0(2131749259, null));
                    }
                } else {
                    textView2.setText(on6.M0(2131749260, null));
                }
                if (on6.a0) {
                    m2.addView(textView2, zdf.o(-2, -2));
                    m2.addView(imageView2, zdf.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    m2.addView(imageView2, zdf.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                    m2.addView(textView2, zdf.o(-2, -2));
                }
                i3++;
                i2 = i5;
            } else {
                int i6 = i2;
                ?? frameLayout = new FrameLayout(activity);
                View view = new View(activity);
                frameLayout.a = view;
                int i7 = j6c.xi;
                float[] fArr = new float[1];
                fArr[i6] = 4.0f;
                view.setBackground(b6c.f(i7, fArr));
                frameLayout.addView(view, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView3 = new TextView(activity);
                frameLayout.b = textView3;
                textView3.setLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity(1);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setGravity(17);
                nk4.w(textView3, j6c.Bi, null, 1, 14.0f);
                frameLayout.addView(textView3, zdf.e(-2, -2, 17));
                frameLayout.setBackground(null);
                frameLayout.setText(on6.M0(2131749257, null));
                view.setOnClickListener(new i65(this, activity, eVar, (byte) 2));
                m.addView((View) frameLayout, zdf.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                wz8.y(textView4, j6c.h5, null, null, 2131749262);
                textView4.setGravity(17);
                m.addView(textView4, zdf.t(-2, 48, 49, 17, 0, 17, 16));
                textView4.setOnClickListener(new kk3(this, (byte) 29));
                return;
            }
        }
    }

    public abstract void y0();

    public void x0() {
    }
}
