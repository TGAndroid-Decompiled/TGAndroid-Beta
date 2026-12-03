package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class xh8 extends kva {
    public final hsb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public km c0;
    public boolean d0;
    public ue6 e0;
    public Layout f0;
    private Path g0;

    public xh8(Context context, vh8 vh8Var, hsb hsbVar, final iic iicVar, final kic kicVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new la6(this) {
            public final xh8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = iicVar;
                xh8 xh8Var = this.b;
                switch (b) {
                    case 0:
                        ((iic) obj).a(clickableSpan, xh8Var);
                        return;
                    default:
                        ((kic) obj).a(clickableSpan, xh8Var, new u58(xh8Var, (byte) 22));
                        return;
                }
            }
        };
        this.H = new la6(this) {
            public final xh8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = kicVar;
                xh8 xh8Var = this.b;
                switch (b) {
                    case 0:
                        ((iic) obj).a(clickableSpan, xh8Var);
                        return;
                    default:
                        ((kic) obj).a(clickableSpan, xh8Var, new u58(xh8Var, (byte) 22));
                        return;
                }
            }
        };
        this.V = hsbVar;
        i9f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(sye.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new nv7(vh8Var, (byte) 15));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om.release(this, this.c0);
        this.W = a79.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hsb hsbVar = this.V;
        if (hsbVar != null && hsbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && hsbVar.p0 == this) {
                hsbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = om.update(0, this, this.c0, getLayout());
            this.W = a79.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((z69[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), z69.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            i9f.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = om.update(0, this, this.c0, getLayout());
        this.W = a79.g(getLayout(), this.W);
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
