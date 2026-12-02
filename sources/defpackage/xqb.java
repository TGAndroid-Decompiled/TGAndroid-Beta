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
public class xqb extends o54 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final vqb s0;
    public llb t0;
    public int u0;
    public int v0;
    public int w0;
    public e08 x0;
    public int y0;
    public int z0;

    public xqb(Context context, PointF pointF, int i, CharSequence charSequence, llb llbVar, int i2) {
        super(context, pointF);
        this.x0 = e08.e;
        this.v0 = i;
        vqb vqbVar = new vqb(this, context);
        this.s0 = vqbVar;
        or7.i(vqbVar);
        vqbVar.setGravity(19);
        vqbVar.setBackgroundColor(0);
        vqbVar.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        vqbVar.setClickable(false);
        vqbVar.setEnabled(false);
        vqbVar.setCursorColor(-1);
        vqbVar.setTextSize(0, this.v0);
        vqbVar.setCursorSize(gl.M(this.v0 * 0.4f));
        vqbVar.setText(charSequence);
        t();
        vqbVar.setTextColor(llbVar.a);
        vqbVar.setTypeface(null, 1);
        vqbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            vqbVar.setImeOptions(285212672);
        } else {
            vqbVar.setImeOptions(268435456);
        }
        vqbVar.setFocusableInTouchMode(true);
        vqbVar.setInputType(16384);
        vqbVar.setSingleLine(false);
        addView(vqbVar, vxe.e(-2, -2, 51));
        if (i3 >= 29) {
            vqbVar.setBreakStrategy(0);
        } else {
            vqbVar.setBreakStrategy(0);
        }
        setSwatch(llbVar);
        setType(i2);
        k();
        vqbVar.addTextChangedListener(new ly1(this, (byte) 3));
    }

    @Override
    public final n54 a() {
        return new wqb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public uv3 getEditText() {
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
    public ra9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (gl.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (gl.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = nm9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        vqb vqbVar = this.s0;
        return new ra9(e, (positionY - (((M2 - vqbVar.getExtendedPaddingTop()) - gl.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - vqbVar.getExtendedPaddingBottom()) * scaleX);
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

    public llb getSwatch() {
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

    public e08 getTypeface() {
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
        vqb vqbVar = this.s0;
        vqbVar.setEnabled(true);
        vqbVar.setClickable(true);
        vqbVar.requestFocus();
        vqbVar.setSelection(vqbVar.getText().length());
        gl.e3(new pbb(this, (byte) 21), 300L);
    }

    public void r() {
        vqb vqbVar = this.s0;
        vqbVar.clearFocus();
        vqbVar.setEnabled(false);
        vqbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        vqb vqbVar = this.s0;
        vqbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            vqbVar.setFrameColor(i2);
            i2 = gl.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (gl.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            vqbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (gl.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            vqbVar.setFrameColor(i4);
        } else {
            vqbVar.setFrameColor(0);
        }
        vqbVar.setTextColor(i2);
        vqbVar.setCursorColor(i2);
        vqbVar.setHandlesColor(i2);
        vqbVar.setHighlightColor(etb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        vqb vqbVar = this.s0;
        vqbVar.setTextSize(0, f);
        vqbVar.setCursorSize(gl.M(f * 0.4f));
        if (vqbVar.getText() != null) {
            Editable text = vqbVar.getText();
            vw3[] vw3VarArr = (vw3[]) text.getSpans(0, text.length(), vw3.class);
            for (int i2 = 0; i2 < vw3VarArr.length; i2++) {
                vw3 vw3Var = vw3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                vw3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(vw3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    vw3Var.c = abs;
                    if (abs == 0) {
                        vw3Var.c = gl.M(20.0f);
                    }
                }
                vw3VarArr[i2].b = 0.85f;
            }
            for (gm gmVar : (gm[]) text.getSpans(0, text.length(), gm.class)) {
                gmVar.replaceFontMetrics(getFontMetricsInt());
            }
            vqbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(llb llbVar) {
        this.t0 = new llb(llbVar.b, llbVar.c, llbVar.a);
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
        Iterator it = e08.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            e08 e08Var = (e08) it.next();
            if (e08Var.a.equals(str)) {
                setTypeface(e08Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        vqb vqbVar = this.s0;
        if (vqbVar.getText().length() <= 0) {
            vqbVar.setHint(ue6.M0(2131743833, null));
            vqbVar.setHintTextColor(1627389951);
            return;
        }
        vqbVar.setHint((CharSequence) null);
    }

    public void setTypeface(e08 e08Var) {
        this.x0 = e08Var;
        if (e08Var != null) {
            this.s0.setTypeface(e08Var.b());
        }
        m();
    }

    public xqb(Context context, xqb xqbVar, PointF pointF) {
        this(context, pointF, xqbVar.v0, xqbVar.getText(), xqbVar.getSwatch(), xqbVar.u0);
        setRotation(xqbVar.getRotation());
        setScale(xqbVar.getScale());
        setTypeface(xqbVar.getTypeface());
        setAlign(xqbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = ue6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
