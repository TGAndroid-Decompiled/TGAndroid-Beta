package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class vvb implements Runnable {
    public final byte a;
    public final kwb b;

    public vvb(kwb kwbVar, byte b) {
        this.a = b;
        this.b = kwbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        kwb kwbVar = this.b;
        switch (b) {
            case 0:
                if (kwbVar.N && kwbVar.E != null) {
                    if (kwbVar.Z && kwbVar.W == null) {
                        l = bm.M(8.0f);
                    } else if (kwbVar.W != null) {
                        l = kwbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!kwbVar.Z && !kwbVar.j0) {
                        boolean z = kwbVar.O;
                        fwb fwbVar = kwbVar.W;
                        if (z) {
                            if (fwbVar.getBottom() - l < kwbVar.F.getMeasuredHeight() - kwbVar.n()) {
                                i = kwbVar.W.getBottom() - kwbVar.F.getMeasuredHeight();
                                o = kwbVar.n();
                                l = i + o;
                            }
                        } else if (fwbVar.getTop() + l > kwbVar.o()) {
                            i = -kwbVar.W.getTop();
                            o = kwbVar.o();
                            l = i + o;
                        }
                    }
                    ag9 ag9Var = kwbVar.E;
                    if (ag9Var != null) {
                        if (!kwbVar.O) {
                            l = -l;
                        }
                        ag9Var.scrollBy(0, l);
                    }
                    bm.f3(this);
                    return;
                }
                return;
            case 1:
                kwb kwbVar2 = this.b;
                vtb vtbVar = kwbVar2.m0;
                Rect rect = kwbVar2.B;
                nl2 nl2Var = kwbVar2.a0;
                fwb fwbVar2 = kwbVar2.X;
                if (fwbVar2 != null && kwbVar2.C != null) {
                    fwb fwbVar3 = kwbVar2.W;
                    CharSequence r = kwbVar2.r(fwbVar2, true);
                    ag9 ag9Var2 = kwbVar2.E;
                    if (ag9Var2 != null) {
                        ag9Var2.O0(false);
                    }
                    int i2 = kwbVar2.s;
                    int i3 = kwbVar2.t;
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
                    int j = kwbVar2.j(i2, i3, kwbVar2.c, kwbVar2.d, fwbVar2, true);
                    if (j >= r.length()) {
                        kwbVar2.h(j, nl2Var, true);
                        Layout layout = (Layout) nl2Var.d;
                        if (layout == null) {
                            kwbVar2.v = -1;
                            kwbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - kwbVar2.c;
                        if (f < ((Layout) nl2Var.d).getLineRight(lineCount) + bm.M(4.0f) && f > ((Layout) nl2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = kwbVar2.c;
                        int i9 = kwbVar2.d;
                        kwbVar2.e(false);
                        kwbVar2.C.setVisibility(0);
                        kwbVar2.K(fwbVar2, fwbVar3);
                        kwbVar2.u = j;
                        kwbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            ly3[] ly3VarArr = (ly3[]) spanned.getSpans(0, r.length(), ly3.class);
                            int length = ly3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    ly3 ly3Var = ly3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(ly3Var);
                                    int spanEnd = spanned.getSpanEnd(ly3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        kwbVar2.u = spanStart;
                                        kwbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    bn[] bnVarArr = (bn[]) spanned.getSpans(0, r.length(), bn.class);
                                    int length2 = bnVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            bn bnVar = bnVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(bnVar);
                                            int spanEnd2 = spanned.getSpanEnd(bnVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                kwbVar2.u = spanStart2;
                                                kwbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (kwbVar2.u == kwbVar2.v) {
                            while (true) {
                                int i12 = kwbVar2.u;
                                if (i12 > 0 && kwb.x(r.charAt(i12 - 1))) {
                                    kwbVar2.u--;
                                }
                            }
                            while (kwbVar2.v < r.length() && kwb.x(r.charAt(kwbVar2.v))) {
                                kwbVar2.v++;
                            }
                        }
                        kwbVar2.a = i8;
                        kwbVar2.b = i9;
                        kwbVar2.W = fwbVar2;
                        try {
                            kwbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        bm.r(vtbVar);
                        bm.f3(vtbVar);
                        kwbVar2.S();
                        kwbVar2.v();
                        if (fwbVar3 != null) {
                            fwbVar3.invalidate();
                        }
                        bbf bbfVar = kwbVar2.D;
                        if (bbfVar != null) {
                            bbfVar.a(true);
                        }
                        kwbVar2.i = true;
                        kwbVar2.R = true;
                        kwbVar2.k = true;
                        kwbVar2.g = 0.0f;
                        kwbVar2.f = 0.0f;
                        kwbVar2.E();
                    }
                    kwbVar2.z = false;
                    kwbVar2.e = false;
                    return;
                }
                return;
            default:
                xo4 xo4Var = kwbVar.Y;
                if (xo4Var != null && !kwbVar.P) {
                    xo4Var.hide(Long.MAX_VALUE);
                    bm.g3(kwbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
