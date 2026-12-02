package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class wrb implements Runnable {
    public final byte a;
    public final lsb b;

    public wrb(lsb lsbVar, byte b) {
        this.a = b;
        this.b = lsbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        lsb lsbVar = this.b;
        switch (b) {
            case 0:
                if (lsbVar.N && lsbVar.E != null) {
                    if (lsbVar.Z && lsbVar.W == null) {
                        l = ol.M(8.0f);
                    } else if (lsbVar.W != null) {
                        l = lsbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!lsbVar.Z && !lsbVar.j0) {
                        boolean z = lsbVar.O;
                        gsb gsbVar = lsbVar.W;
                        if (z) {
                            if (gsbVar.getBottom() - l < lsbVar.F.getMeasuredHeight() - lsbVar.n()) {
                                i = lsbVar.W.getBottom() - lsbVar.F.getMeasuredHeight();
                                o = lsbVar.n();
                                l = i + o;
                            }
                        } else if (gsbVar.getTop() + l > lsbVar.o()) {
                            i = -lsbVar.W.getTop();
                            o = lsbVar.o();
                            l = i + o;
                        }
                    }
                    mc9 mc9Var = lsbVar.E;
                    if (mc9Var != null) {
                        if (!lsbVar.O) {
                            l = -l;
                        }
                        mc9Var.scrollBy(0, l);
                    }
                    ol.d3(this);
                    return;
                }
                return;
            case 1:
                lsb lsbVar2 = this.b;
                ocb ocbVar = lsbVar2.m0;
                Rect rect = lsbVar2.B;
                sk2 sk2Var = lsbVar2.a0;
                gsb gsbVar2 = lsbVar2.X;
                if (gsbVar2 != null && lsbVar2.C != null) {
                    gsb gsbVar3 = lsbVar2.W;
                    CharSequence r = lsbVar2.r(gsbVar2, true);
                    mc9 mc9Var2 = lsbVar2.E;
                    if (mc9Var2 != null) {
                        mc9Var2.M0(false);
                    }
                    int i2 = lsbVar2.s;
                    int i3 = lsbVar2.t;
                    if (!rect.isEmpty()) {
                        int i4 = rect.right;
                        if (i2 > i4) {
                            i2 = i4 - 1;
                        }
                        int i5 = rect.left;
                        if (i2 < i5) {
                            i2 = i5 + 1;
                        }
                        int i6 = rect.top;
                        if (i3 < i6) {
                            i3 = i6 + 1;
                        }
                        int i7 = rect.bottom;
                        if (i3 > i7) {
                            i3 = i7 - 1;
                        }
                    }
                    int j = lsbVar2.j(i2, i3, lsbVar2.c, lsbVar2.d, gsbVar2, true);
                    if (j >= r.length()) {
                        lsbVar2.h(j, sk2Var, true);
                        Layout layout = (Layout) sk2Var.d;
                        if (layout == null) {
                            lsbVar2.v = -1;
                            lsbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - lsbVar2.c;
                        if (f < ((Layout) sk2Var.d).getLineRight(lineCount) + ol.M(4.0f) && f > ((Layout) sk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = lsbVar2.c;
                        int i9 = lsbVar2.d;
                        lsbVar2.e(false);
                        lsbVar2.C.setVisibility(0);
                        lsbVar2.K(gsbVar2, gsbVar3);
                        lsbVar2.u = j;
                        lsbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            px3[] px3VarArr = (px3[]) spanned.getSpans(0, r.length(), px3.class);
                            int length = px3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    px3 px3Var = px3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(px3Var);
                                    int spanEnd = spanned.getSpanEnd(px3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        lsbVar2.u = spanStart;
                                        lsbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    om[] omVarArr = (om[]) spanned.getSpans(0, r.length(), om.class);
                                    int length2 = omVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            om omVar = omVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(omVar);
                                            int spanEnd2 = spanned.getSpanEnd(omVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                lsbVar2.u = spanStart2;
                                                lsbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (lsbVar2.u == lsbVar2.v) {
                            while (true) {
                                int i12 = lsbVar2.u;
                                if (i12 > 0 && lsb.x(r.charAt(i12 - 1))) {
                                    lsbVar2.u--;
                                }
                            }
                            while (lsbVar2.v < r.length() && lsb.x(r.charAt(lsbVar2.v))) {
                                lsbVar2.v++;
                            }
                        }
                        lsbVar2.a = i8;
                        lsbVar2.b = i9;
                        lsbVar2.W = gsbVar2;
                        try {
                            lsbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        ol.r(ocbVar);
                        ol.d3(ocbVar);
                        lsbVar2.S();
                        lsbVar2.v();
                        if (gsbVar3 != null) {
                            gsbVar3.invalidate();
                        }
                        v6f v6fVar = lsbVar2.D;
                        if (v6fVar != null) {
                            v6fVar.a(true);
                        }
                        lsbVar2.i = true;
                        lsbVar2.R = true;
                        lsbVar2.k = true;
                        lsbVar2.g = 0.0f;
                        lsbVar2.f = 0.0f;
                        lsbVar2.E();
                    }
                    lsbVar2.z = false;
                    lsbVar2.e = false;
                    return;
                }
                return;
            default:
                un4 un4Var = lsbVar.Y;
                if (un4Var != null && !lsbVar.P) {
                    un4Var.hide(Long.MAX_VALUE);
                    ol.e3(lsbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
