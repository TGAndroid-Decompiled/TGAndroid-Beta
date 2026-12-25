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
public class w4c extends hb4 {
    public ob8 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final u4c v0;
    public lzb w0;
    public int x0;
    public int y0;
    public int z0;

    public w4c(Context context, PointF pointF, int i, CharSequence charSequence, lzb lzbVar, int i2) {
        super(context, pointF);
        this.A0 = ob8.e;
        this.y0 = i;
        u4c u4cVar = new u4c(this, context);
        this.v0 = u4cVar;
        v28.i(u4cVar);
        u4cVar.setGravity(19);
        u4cVar.setBackgroundColor(0);
        u4cVar.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        u4cVar.setClickable(false);
        u4cVar.setEnabled(false);
        u4cVar.setCursorColor(-1);
        u4cVar.setTextSize(0, this.y0);
        u4cVar.setCursorSize(cn.M(this.y0 * 0.4f));
        u4cVar.setText(charSequence);
        t();
        u4cVar.setTextColor(lzbVar.a);
        u4cVar.setTypeface(null, 1);
        u4cVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            u4cVar.setImeOptions(285212672);
        } else {
            u4cVar.setImeOptions(268435456);
        }
        u4cVar.setFocusableInTouchMode(true);
        u4cVar.setInputType(16384);
        u4cVar.setSingleLine(false);
        addView(u4cVar, eff.e(-2, -2, 51));
        if (i3 >= 29) {
            u4cVar.setBreakStrategy(0);
        } else {
            u4cVar.setBreakStrategy(0);
        }
        setSwatch(lzbVar);
        setType(i2);
        k();
        u4cVar.addTextChangedListener(new x02(this));
    }

    @Override
    public final gb4 a() {
        return new v4c(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public f14 getEditText() {
        return this.v0;
    }

    public View getFocusedView() {
        return this.v0;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return this.v0.getPaint().getFontMetricsInt();
    }

    public float getFontSize() {
        return this.v0.getTextSize();
    }

    @Override
    public sm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (cn.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (cn.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = hd9.u(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        u4c u4cVar = this.v0;
        return new sm9(u, (positionY - (((M2 - u4cVar.getExtendedPaddingTop()) - cn.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + u) - u, (M2 - u4cVar.getExtendedPaddingBottom()) * scaleX);
    }

    public float getSelectionWidth() {
        return getMeasuredWidth();
    }

    @Override
    public float getStickyPaddingBottom() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.bottom;
    }

    @Override
    public float getStickyPaddingLeft() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override
    public float getStickyPaddingRight() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.right;
    }

    @Override
    public float getStickyPaddingTop() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.top;
    }

    public lzb getSwatch() {
        return this.w0;
    }

    public CharSequence getText() {
        return this.v0.getText();
    }

    public int getTextSize() {
        return (int) this.v0.getTextSize();
    }

    public int getType() {
        return this.x0;
    }

    public ob8 getTypeface() {
        return this.A0;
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
        u4c u4cVar = this.v0;
        u4cVar.setEnabled(true);
        u4cVar.setClickable(true);
        u4cVar.requestFocus();
        u4cVar.setSelection(u4cVar.getText().length());
        cn.h3(new tsb(this, (byte) 13), 300L);
    }

    public void r() {
        u4c u4cVar = this.v0;
        u4cVar.clearFocus();
        u4cVar.setEnabled(false);
        u4cVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        u4c u4cVar = this.v0;
        u4cVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.w0.a;
        int i3 = this.x0;
        int i4 = -1;
        if (i3 == 0) {
            u4cVar.setFrameColor(i2);
            i2 = cn.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (cn.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            u4cVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (cn.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            u4cVar.setFrameColor(i4);
        } else {
            u4cVar.setFrameColor(0);
        }
        u4cVar.setTextColor(i2);
        u4cVar.setCursorColor(i2);
        u4cVar.setHandlesColor(i2);
        u4cVar.setHighlightColor(d7c.q1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        u4c u4cVar = this.v0;
        u4cVar.setTextSize(0, f);
        u4cVar.setCursorSize(cn.M(f * 0.4f));
        if (u4cVar.getText() != null) {
            Editable text = u4cVar.getText();
            p24[] p24VarArr = (p24[]) text.getSpans(0, text.length(), p24.class);
            for (int i2 = 0; i2 < p24VarArr.length; i2++) {
                p24 p24Var = p24VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                p24Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(p24Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    p24Var.c = abs;
                    if (abs == 0) {
                        p24Var.c = cn.M(20.0f);
                    }
                }
                p24VarArr[i2].b = 0.85f;
            }
            for (co coVar : (co[]) text.getSpans(0, text.length(), co.class)) {
                coVar.replaceFontMetrics(getFontMetricsInt());
            }
            u4cVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(lzb lzbVar) {
        this.w0 = new lzb(lzbVar.b, lzbVar.c, lzbVar.a);
        s();
    }

    public void setText(CharSequence charSequence) {
        this.v0.setText(charSequence);
        t();
    }

    public void setType(int i) {
        this.x0 = i;
        s();
    }

    public void setTypeface(String str) {
        Iterator it = ob8.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ob8 ob8Var = (ob8) it.next();
            if (ob8Var.a.equals(str)) {
                setTypeface(ob8Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        u4c u4cVar = this.v0;
        if (u4cVar.getText().length() <= 0) {
            u4cVar.setHint(uo6.M0(2131743642, null));
            u4cVar.setHintTextColor(1627389951);
            return;
        }
        u4cVar.setHint((CharSequence) null);
    }

    public void setTypeface(ob8 ob8Var) {
        this.A0 = ob8Var;
        if (ob8Var != null) {
            this.v0.setTypeface(ob8Var.b());
        }
        m();
    }

    public w4c(Context context, w4c w4cVar, PointF pointF) {
        this(context, pointF, w4cVar.y0, w4cVar.getText(), w4cVar.getSwatch(), w4cVar.x0);
        setRotation(w4cVar.getRotation());
        setScale(w4cVar.getScale());
        setTypeface(w4cVar.getTypeface());
        setAlign(w4cVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = uo6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
