package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class yh8 extends lva {
    public final isb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public km c0;
    public boolean d0;
    public ve6 e0;
    public Layout f0;
    private Path g0;

    public yh8(Context context, wh8 wh8Var, isb isbVar, final jic jicVar, final lic licVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new ma6(this) {
            public final yh8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = jicVar;
                yh8 yh8Var = this.b;
                switch (b) {
                    case 0:
                        ((jic) obj).a(clickableSpan, yh8Var);
                        return;
                    default:
                        ((lic) obj).a(clickableSpan, yh8Var, new v58(yh8Var, (byte) 22));
                        return;
                }
            }
        };
        this.H = new ma6(this) {
            public final yh8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = licVar;
                yh8 yh8Var = this.b;
                switch (b) {
                    case 0:
                        ((jic) obj).a(clickableSpan, yh8Var);
                        return;
                    default:
                        ((lic) obj).a(clickableSpan, yh8Var, new v58(yh8Var, (byte) 22));
                        return;
                }
            }
        };
        this.V = isbVar;
        j9f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(tye.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new ov7(wh8Var, (byte) 15));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om.release(this, this.c0);
        this.W = b79.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        isb isbVar = this.V;
        if (isbVar != null && isbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && isbVar.p0 == this) {
                isbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = om.update(0, this, this.c0, getLayout());
            this.W = b79.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((a79[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), a79.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            j9f.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = om.update(0, this, this.c0, getLayout());
        this.W = b79.g(getLayout(), this.W);
    }

    public void setLoading(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        invalidate();
    }

    @Override
    public void setPressed(boolean z) {
        boolean z2;
        if (z != isPressed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.setPressed(z);
        if (z2) {
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
