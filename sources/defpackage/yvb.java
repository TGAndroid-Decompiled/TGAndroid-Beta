package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
public class yvb extends h74 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final wvb s0;
    public nqb t0;
    public int u0;
    public int v0;
    public int w0;
    public k48 x0;
    public int y0;
    public int z0;

    public yvb(Context context, PointF pointF, int i, CharSequence charSequence, nqb nqbVar, int i2) {
        super(context, pointF);
        this.x0 = k48.e;
        this.v0 = i;
        wvb wvbVar = new wvb(this, context);
        this.s0 = wvbVar;
        sv7.i(wvbVar);
        wvbVar.setGravity(19);
        wvbVar.setBackgroundColor(0);
        wvbVar.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        wvbVar.setClickable(false);
        wvbVar.setEnabled(false);
        wvbVar.setCursorColor(-1);
        wvbVar.setTextSize(0, this.v0);
        wvbVar.setCursorSize(bm.M(this.v0 * 0.4f));
        wvbVar.setText(charSequence);
        t();
        wvbVar.setTextColor(nqbVar.a);
        wvbVar.setTypeface(null, 1);
        wvbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            wvbVar.setImeOptions(285212672);
        } else {
            wvbVar.setImeOptions(268435456);
        }
        wvbVar.setFocusableInTouchMode(true);
        wvbVar.setInputType(16384);
        wvbVar.setSingleLine(false);
        addView(wvbVar, j3f.e(-2, -2, 51));
        if (i3 >= 29) {
            wvbVar.setBreakStrategy(0);
        } else {
            wvbVar.setBreakStrategy(0);
        }
        setSwatch(nqbVar);
        setType(i2);
        k();
        wvbVar.addTextChangedListener(new dz1(this));
    }

    @Override
    public final g74 a() {
        return new xvb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public nx3 getEditText() {
        return this.s0;
    }

    public View getFocusedView() {
        return this.s0;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return this.s0.getPaint().getFontMetricsInt();
    }

    public float getFontSize() {
        return this.s0.getTextSize();
    }

    @Override
    public bf9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (bm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = qs9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        wvb wvbVar = this.s0;
        return new bf9(e, (positionY - (((M2 - wvbVar.getExtendedPaddingTop()) - bm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - wvbVar.getExtendedPaddingBottom()) * scaleX);
    }

    public float getSelectionWidth() {
        return getMeasuredWidth();
    }

    @Override
    public float getStickyPaddingBottom() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.bottom;
    }

    @Override
    public float getStickyPaddingLeft() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override
    public float getStickyPaddingRight() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.right;
    }

    @Override
    public float getStickyPaddingTop() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.top;
    }

    public nqb getSwatch() {
        return this.t0;
    }

    public CharSequence getText() {
        return this.s0.getText();
    }

    public int getTextSize() {
        return (int) this.s0.getTextSize();
    }

    public int getType() {
        return this.u0;
    }

    public k48 getTypeface() {
        return this.x0;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public void q() {
        wvb wvbVar = this.s0;
        wvbVar.setEnabled(true);
        wvbVar.setClickable(true);
        wvbVar.requestFocus();
        wvbVar.setSelection(wvbVar.getText().length());
        bm.g3(new fub(this, (byte) 2), 300L);
    }

    public void r() {
        wvb wvbVar = this.s0;
        wvbVar.clearFocus();
        wvbVar.setEnabled(false);
        wvbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        wvb wvbVar = this.s0;
        wvbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            wvbVar.setFrameColor(i2);
            i2 = bm.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (bm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            wvbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (bm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            wvbVar.setFrameColor(i4);
        } else {
            wvbVar.setFrameColor(0);
        }
        wvbVar.setTextColor(i2);
        wvbVar.setCursorColor(i2);
        wvbVar.setHandlesColor(i2);
        wvbVar.setHighlightColor(eyb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        wvb wvbVar = this.s0;
        wvbVar.setTextSize(0, f);
        wvbVar.setCursorSize(bm.M(f * 0.4f));
        if (wvbVar.getText() != null) {
            Editable text = wvbVar.getText();
            oy3[] oy3VarArr = (oy3[]) text.getSpans(0, text.length(), oy3.class);
            for (int i2 = 0; i2 < oy3VarArr.length; i2++) {
                oy3 oy3Var = oy3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                oy3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(oy3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    oy3Var.c = abs;
                    if (abs == 0) {
                        oy3Var.c = bm.M(20.0f);
                    }
                }
                oy3VarArr[i2].b = 0.85f;
            }
            for (bn bnVar : (bn[]) text.getSpans(0, text.length(), bn.class)) {
                bnVar.replaceFontMetrics(getFontMetricsInt());
            }
            wvbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(nqb nqbVar) {
        this.t0 = new nqb(nqbVar.b, nqbVar.c, nqbVar.a);
        s();
    }

    public void setText(CharSequence charSequence) {
        this.s0.setText(charSequence);
        t();
    }

    public void setType(int i) {
        this.u0 = i;
        s();
    }

    public void setTypeface(String str) {
        Iterator it = k48.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            k48 k48Var = (k48) it.next();
            if (k48Var.a.equals(str)) {
                setTypeface(k48Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        wvb wvbVar = this.s0;
        if (wvbVar.getText().length() <= 0) {
            wvbVar.setHint(ii6.M0(2131743749, null));
            wvbVar.setHintTextColor(1627389951);
            return;
        }
        wvbVar.setHint((CharSequence) null);
    }

    public void setTypeface(k48 k48Var) {
        this.x0 = k48Var;
        if (k48Var != null) {
            this.s0.setTypeface(k48Var.b());
        }
        m();
    }

    public yvb(Context context, yvb yvbVar, PointF pointF) {
        this(context, pointF, yvbVar.v0, yvbVar.getText(), yvbVar.getSwatch(), yvbVar.u0);
        setRotation(yvbVar.getRotation());
        setScale(yvbVar.getScale());
        setTypeface(yvbVar.getTypeface());
        setAlign(yvbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = ii6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
