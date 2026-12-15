package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;
public final class zt9 extends MetricAffectingSpan {
    public final cu9 a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public zt9(cu9 cu9Var, int i, boolean z) {
        this.a = cu9Var;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        boolean z;
        Typeface typeface;
        int M;
        int i;
        int u0;
        int i2;
        int i3;
        int i4 = this.b;
        int i5 = i4 & 15;
        if (i5 == 8) {
            typeface = Typeface.MONOSPACE;
        } else if (i5 == 11) {
            typeface = bm.o();
        } else if (i5 >= 1 && i5 <= 6) {
            if (TLObject.hasFlag(i4, 32)) {
                typeface = bm.q1("fonts/rmediumitalic.ttf");
            } else {
                typeface = bm.o();
            }
        } else if (TLObject.hasFlag(i4, 256)) {
            typeface = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i4, 16);
            if (!TLObject.hasFlag(i4, 32) && i5 != 12) {
                z = false;
            } else {
                z = true;
            }
            if (hasFlag) {
                if (z) {
                    typeface = bm.q1("fonts/rmediumitalic.ttf");
                } else {
                    typeface = bm.o();
                }
            } else if (z) {
                typeface = bm.q1("fonts/ritalic.ttf");
            } else {
                typeface = null;
            }
        }
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        int i6 = goa.S0;
        if (i5 == 14 && this.d) {
            M = bm.M(i6);
        } else {
            switch (i5) {
                case 1:
                    M = bm.M(i6 + 4);
                    break;
                case 2:
                    M = bm.M(i6 + 2);
                    break;
                case 3:
                    M = bm.M(i6 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = bm.M(i6);
                    break;
                case 7:
                case 13:
                    M = bm.M(i6 - 2);
                    break;
                case 8:
                    int i7 = i6 - 2;
                    M = bm.M(Math.max(Math.min(10, i7), i7 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = bm.M(i6 - 2);
                    break;
                case 10:
                    M = bm.M(i6 - 2);
                    break;
                case 14:
                    M = bm.M(Math.max(8, i6 - 2));
                    break;
                case 15:
                    M = bm.M(i6 - 2);
                    break;
                default:
                    M = bm.M(i6);
                    break;
            }
        }
        if (TLObject.hasFlag(i4, 6144)) {
            M -= bm.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i4, 64)), 16, TLObject.hasFlag(i4, 128)));
            if (i5 != 8) {
                cu9 cu9Var = this.a;
                if (i5 == 11) {
                    if (cu9Var.D()) {
                        i3 = cyb.Nb;
                    } else {
                        i3 = cyb.Hd;
                    }
                    u0 = cyb.u0(i3, cu9Var.D);
                } else if (i5 == 10) {
                    if (cu9Var.D()) {
                        i2 = cyb.Qc;
                    } else {
                        i2 = cyb.Pc;
                    }
                    u0 = cyb.p1(0.5f, cyb.u0(i2, cu9Var.D));
                } else {
                    if (cu9Var.D()) {
                        i = cyb.Qc;
                    } else {
                        i = cyb.Pc;
                    }
                    u0 = cyb.u0(i, cu9Var.D);
                }
                textPaint.setColor(u0);
            }
        }
        if (TLObject.hasFlag(i4, 4096)) {
            textPaint.baselineShift -= bm.M(6.0f);
        } else if (TLObject.hasFlag(i4, 2048)) {
            textPaint.baselineShift = bm.M(2.0f) + textPaint.baselineShift;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
