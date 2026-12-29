package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class xm8 extends qza {
    public final hke b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public jn f0;
    public boolean g0;
    public uh6 h0;
    public Layout i0;
    private Path j0;

    public xm8(Context context, vm8 vm8Var, hke hkeVar, final nbf nbfVar, final pbf pbfVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new nd6(this) {
            public final xm8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = nbfVar;
                xm8 xm8Var = this.b;
                switch (b) {
                    case 0:
                        ((nbf) obj).a(clickableSpan, xm8Var);
                        return;
                    default:
                        ((pbf) obj).a(clickableSpan, xm8Var, new zh8(xm8Var, (byte) 13));
                        return;
                }
            }
        };
        this.K = new nd6(this) {
            public final xm8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = pbfVar;
                xm8 xm8Var = this.b;
                switch (b) {
                    case 0:
                        ((nbf) obj).a(clickableSpan, xm8Var);
                        return;
                    default:
                        ((pbf) obj).a(clickableSpan, xm8Var, new zh8(xm8Var, (byte) 13));
                        return;
                }
            }
        };
        this.b0 = hkeVar;
        l5i.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(euh.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new cr6(vm8Var, (byte) 22));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nn.release(this, this.f0);
        this.c0 = yb9.g(null, this.c0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hke hkeVar = this.b0;
        if (hkeVar != null && hkeVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && hkeVar.p0 == this) {
                hkeVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.f0 = nn.update(0, this, this.f0, getLayout());
            this.c0 = yb9.g(getLayout(), this.c0);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((xb9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), xb9.class)).length <= 0) {
                z = false;
            }
            this.d0 = z;
            if (z) {
                i = 32;
            }
            l5i.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = nn.update(0, this, this.f0, getLayout());
        this.c0 = yb9.g(getLayout(), this.c0);
    }

    public void setLoading(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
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
        if (drawable != this.h0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
