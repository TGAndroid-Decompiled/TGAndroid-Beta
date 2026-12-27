package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
public final class zb8 extends TextView {
    public boolean a;
    public Drawable b;

    public zb8(Context context) {
        super(context);
        setTextColor(-1);
        setTextSize(1, 14.0f);
        setCurrent(false);
        setEllipsize(TextUtils.TruncateAt.END);
        setSingleLine();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, an.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = g19.E(16.0f, getHeight(), 2);
            boolean z = qo6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(an.M(7.0f), E, an.M(23.0f), an.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - an.M(23.0f), E, getWidth() - an.M(7.0f), an.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        float f;
        this.a = z;
        if (z) {
            float f2 = 12.0f;
            if (qo6.a0) {
                f = 27.0f;
            } else {
                f = 12.0f;
            }
            int M = an.M(f);
            int M2 = an.M(6.0f);
            if (!qo6.a0) {
                f2 = 27.0f;
            }
            setPadding(M, M2, an.M(f2), an.M(6.0f));
            setBackground(grd.d(0, grd.b(1090519039), an.M(32.0f)));
        } else {
            setPadding(an.M(24.0f), an.M(14.0f), an.M(24.0f), an.M(14.0f));
            setBackground(grd.d(0, grd.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(2131232553);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
