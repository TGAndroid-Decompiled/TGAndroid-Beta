package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class yx8 extends vx8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public yx8(String str) {
        long j;
        String str2;
        this.b = str;
        this.c = null;
        File file = new File(str);
        try {
            j = file.length();
        } catch (Throwable unused) {
            j = 0;
        }
        this.e = j;
        String name = file.getName();
        this.d = name;
        String[] split = name.split("\\.");
        if (split.length > 1) {
            str2 = split[split.length - 1];
        } else {
            str2 = "?";
        }
        this.f = str2;
        int p1 = an.p1(name, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            de9.o(textPaint, an.M(13.0f));
            textPaint.setColor(ord.v0(null, ord.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, an.M(34.0f), TextUtils.TruncateAt.END), textPaint, an.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static xx8 d(View view, String str, String str2, TLRPC.Document document, vh7 vh7Var) {
        xx8 xx8Var = new xx8();
        xx8Var.a.setColor(ord.v0(null, ord.A6, false));
        xx8Var.b.setColor(ord.v0(null, ord.s6, false));
        xx8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        xx8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(an.M(21.0f));
        xx8Var.c.f(ord.Te, ord.Ue, ord.fd, ord.gd);
        if (vh7.V3(document)) {
            if (vh7.i3(document)) {
                TLRPC.PhotoSize y = hk4.y(document.thumbs, an.M(22.0f), true, null, false);
                xx8Var.c.i(hk4.y(document.thumbs, an.M(44.0f), true, y, true), y, document, vh7Var);
            } else {
                String u0 = vh7.u0(document, true);
                boolean isEmpty = TextUtils.isEmpty(u0);
                RadialProgress2 radialProgress22 = xx8Var.c;
                if (!isEmpty) {
                    radialProgress22.g(u0);
                } else {
                    radialProgress22.h(null, null, null);
                }
            }
            xx8Var.c.setIcon(0, false, false);
        } else {
            xx8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        xx8Var.e = str;
        xx8Var.f = str2;
        xx8Var.m = -1;
        xx8Var.g = null;
        xx8Var.h = null;
        xx8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new wx8(xx8Var));
        return xx8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - an.M(34.0f)) / 2.0f, an.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public yx8(Uri uri) {
        this.b = null;
        this.c = uri;
        String w = MediaController.w(uri);
        this.d = w;
        String[] split = w.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int p1 = an.p1(w, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            de9.o(textPaint, an.M(13.0f));
            textPaint.setColor(ord.v0(null, ord.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, an.M(34.0f), TextUtils.TruncateAt.END), textPaint, an.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
