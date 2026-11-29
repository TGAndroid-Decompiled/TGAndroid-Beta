package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class zob implements Runnable {
    public final byte a;
    public final opb b;

    public zob(opb opbVar, byte b) {
        this.a = b;
        this.b = opbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        opb opbVar = this.b;
        switch (b) {
            case 0:
                if (opbVar.N && opbVar.E != null) {
                    if (opbVar.Z && opbVar.W == null) {
                        l = hm.L(8.0f);
                    } else if (opbVar.W != null) {
                        l = opbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!opbVar.Z && !opbVar.j0) {
                        boolean z = opbVar.O;
                        jpb jpbVar = opbVar.W;
                        if (z) {
                            if (jpbVar.getBottom() - l < opbVar.F.getMeasuredHeight() - opbVar.n()) {
                                i = opbVar.W.getBottom() - opbVar.F.getMeasuredHeight();
                                o = opbVar.n();
                                l = i + o;
                            }
                        } else if (jpbVar.getTop() + l > opbVar.o()) {
                            i = -opbVar.W.getTop();
                            o = opbVar.o();
                            l = i + o;
                        }
                    }
                    u99 u99Var = opbVar.E;
                    if (u99Var != null) {
                        if (!opbVar.O) {
                            l = -l;
                        }
                        u99Var.scrollBy(0, l);
                    }
                    hm.c3(this);
                    return;
                }
                return;
            case 1:
                opb opbVar2 = this.b;
                bab babVar = opbVar2.m0;
                Rect rect = opbVar2.B;
                kk2 kk2Var = opbVar2.a0;
                jpb jpbVar2 = opbVar2.X;
                if (jpbVar2 != null && opbVar2.C != null) {
                    jpb jpbVar3 = opbVar2.W;
                    CharSequence r = opbVar2.r(jpbVar2, true);
                    u99 u99Var2 = opbVar2.E;
                    if (u99Var2 != null) {
                        u99Var2.K0(false);
                    }
                    int i2 = opbVar2.s;
                    int i3 = opbVar2.t;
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
                    int j = opbVar2.j(i2, i3, opbVar2.c, opbVar2.d, jpbVar2, true);
                    if (j >= r.length()) {
                        opbVar2.h(j, kk2Var, true);
                        Layout layout = (Layout) kk2Var.d;
                        if (layout == null) {
                            opbVar2.v = -1;
                            opbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - opbVar2.c;
                        if (f < ((Layout) kk2Var.d).getLineRight(lineCount) + hm.L(4.0f) && f > ((Layout) kk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = opbVar2.c;
                        int i9 = opbVar2.d;
                        opbVar2.e(false);
                        opbVar2.C.setVisibility(0);
                        opbVar2.K(jpbVar2, jpbVar3);
                        opbVar2.u = j;
                        opbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            rw3[] rw3VarArr = (rw3[]) spanned.getSpans(0, r.length(), rw3.class);
                            int length = rw3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    rw3 rw3Var = rw3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(rw3Var);
                                    int spanEnd = spanned.getSpanEnd(rw3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        opbVar2.u = spanStart;
                                        opbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    hn[] hnVarArr = (hn[]) spanned.getSpans(0, r.length(), hn.class);
                                    int length2 = hnVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            hn hnVar = hnVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(hnVar);
                                            int spanEnd2 = spanned.getSpanEnd(hnVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                opbVar2.u = spanStart2;
                                                opbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (opbVar2.u == opbVar2.v) {
                            while (true) {
                                int i12 = opbVar2.u;
                                if (i12 > 0 && opb.x(r.charAt(i12 - 1))) {
                                    opbVar2.u--;
                                }
                            }
                            while (opbVar2.v < r.length() && opb.x(r.charAt(opbVar2.v))) {
                                opbVar2.v++;
                            }
                        }
                        opbVar2.a = i8;
                        opbVar2.b = i9;
                        opbVar2.W = jpbVar2;
                        try {
                            opbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        hm.r(babVar);
                        hm.c3(babVar);
                        opbVar2.S();
                        opbVar2.v();
                        if (jpbVar3 != null) {
                            jpbVar3.invalidate();
                        }
                        l3f l3fVar = opbVar2.D;
                        if (l3fVar != null) {
                            l3fVar.a(true);
                        }
                        opbVar2.i = true;
                        opbVar2.R = true;
                        opbVar2.k = true;
                        opbVar2.g = 0.0f;
                        opbVar2.f = 0.0f;
                        opbVar2.E();
                    }
                    opbVar2.z = false;
                    opbVar2.e = false;
                    return;
                }
                return;
            default:
                gm4 gm4Var = opbVar.Y;
                if (gm4Var != null && !opbVar.P) {
                    gm4Var.hide(Long.MAX_VALUE);
                    hm.d3(opbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
