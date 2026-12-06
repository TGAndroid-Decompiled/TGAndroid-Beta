package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
public final class y18 extends TextView {
    public boolean a;
    public Drawable b;

    public y18(Context context) {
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
        canvas.translate(0.0f, ul.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = er8.E(16.0f, getHeight(), 2);
            boolean z = fg6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(ul.M(7.0f), E, ul.M(23.0f), ul.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - ul.M(23.0f), E, getWidth() - ul.M(7.0f), ul.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        float f;
        this.a = z;
        if (z) {
            float f2 = 12.0f;
            if (fg6.a0) {
                f = 27.0f;
            } else {
                f = 12.0f;
            }
            int M = ul.M(f);
            int M2 = ul.M(6.0f);
            if (!fg6.a0) {
                f2 = 27.0f;
            }
            setPadding(M, M2, ul.M(f2), ul.M(6.0f));
            setBackground(jvb.d(0, jvb.b(1090519039), ul.M(32.0f)));
        } else {
            setPadding(ul.M(24.0f), ul.M(14.0f), ul.M(24.0f), ul.M(14.0f));
            setBackground(jvb.d(0, jvb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(2131232546);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
