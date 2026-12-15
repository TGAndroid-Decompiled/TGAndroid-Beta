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
public class wvb extends g74 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final uvb s0;
    public jqb t0;
    public int u0;
    public int v0;
    public int w0;
    public j48 x0;
    public int y0;
    public int z0;

    public wvb(Context context, PointF pointF, int i, CharSequence charSequence, jqb jqbVar, int i2) {
        super(context, pointF);
        this.x0 = j48.e;
        this.v0 = i;
        uvb uvbVar = new uvb(this, context);
        this.s0 = uvbVar;
        rv7.i(uvbVar);
        uvbVar.setGravity(19);
        uvbVar.setBackgroundColor(0);
        uvbVar.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        uvbVar.setClickable(false);
        uvbVar.setEnabled(false);
        uvbVar.setCursorColor(-1);
        uvbVar.setTextSize(0, this.v0);
        uvbVar.setCursorSize(bm.M(this.v0 * 0.4f));
        uvbVar.setText(charSequence);
        t();
        uvbVar.setTextColor(jqbVar.a);
        uvbVar.setTypeface(null, 1);
        uvbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            uvbVar.setImeOptions(285212672);
        } else {
            uvbVar.setImeOptions(268435456);
        }
        uvbVar.setFocusableInTouchMode(true);
        uvbVar.setInputType(16384);
        uvbVar.setSingleLine(false);
        addView(uvbVar, h3f.e(-2, -2, 51));
        if (i3 >= 29) {
            uvbVar.setBreakStrategy(0);
        } else {
            uvbVar.setBreakStrategy(0);
        }
        setSwatch(jqbVar);
        setType(i2);
        k();
        uvbVar.addTextChangedListener(new dz1(this));
    }

    @Override
    public final f74 a() {
        return new vvb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public mx3 getEditText() {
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
    public af9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (bm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ps9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        uvb uvbVar = this.s0;
        return new af9(e, (positionY - (((M2 - uvbVar.getExtendedPaddingTop()) - bm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - uvbVar.getExtendedPaddingBottom()) * scaleX);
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

    public jqb getSwatch() {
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

    public j48 getTypeface() {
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
        uvb uvbVar = this.s0;
        uvbVar.setEnabled(true);
        uvbVar.setClickable(true);
        uvbVar.requestFocus();
        uvbVar.setSelection(uvbVar.getText().length());
        bm.g3(new cub(this, (byte) 2), 300L);
    }

    public void r() {
        uvb uvbVar = this.s0;
        uvbVar.clearFocus();
        uvbVar.setEnabled(false);
        uvbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        uvb uvbVar = this.s0;
        uvbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            uvbVar.setFrameColor(i2);
            i2 = bm.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (bm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            uvbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (bm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            uvbVar.setFrameColor(i4);
        } else {
            uvbVar.setFrameColor(0);
        }
        uvbVar.setTextColor(i2);
        uvbVar.setCursorColor(i2);
        uvbVar.setHandlesColor(i2);
        uvbVar.setHighlightColor(cyb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        uvb uvbVar = this.s0;
        uvbVar.setTextSize(0, f);
        uvbVar.setCursorSize(bm.M(f * 0.4f));
        if (uvbVar.getText() != null) {
            Editable text = uvbVar.getText();
            ny3[] ny3VarArr = (ny3[]) text.getSpans(0, text.length(), ny3.class);
            for (int i2 = 0; i2 < ny3VarArr.length; i2++) {
                ny3 ny3Var = ny3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                ny3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(ny3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    ny3Var.c = abs;
                    if (abs == 0) {
                        ny3Var.c = bm.M(20.0f);
                    }
                }
                ny3VarArr[i2].b = 0.85f;
            }
            for (bn bnVar : (bn[]) text.getSpans(0, text.length(), bn.class)) {
                bnVar.replaceFontMetrics(getFontMetricsInt());
            }
            uvbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(jqb jqbVar) {
        this.t0 = new jqb(jqbVar.b, jqbVar.c, jqbVar.a);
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
        Iterator it = j48.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            j48 j48Var = (j48) it.next();
            if (j48Var.a.equals(str)) {
                setTypeface(j48Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        uvb uvbVar = this.s0;
        if (uvbVar.getText().length() <= 0) {
            uvbVar.setHint(hi6.M0(2131743749, null));
            uvbVar.setHintTextColor(1627389951);
            return;
        }
        uvbVar.setHint((CharSequence) null);
    }

    public void setTypeface(j48 j48Var) {
        this.x0 = j48Var;
        if (j48Var != null) {
            this.s0.setTypeface(j48Var.b());
        }
        m();
    }

    public wvb(Context context, wvb wvbVar, PointF pointF) {
        this(context, pointF, wvbVar.v0, wvbVar.getText(), wvbVar.getSwatch(), wvbVar.u0);
        setRotation(wvbVar.getRotation());
        setScale(wvbVar.getScale());
        setTypeface(wvbVar.getTypeface());
        setAlign(wvbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = hi6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
