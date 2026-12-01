package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class yqb implements Runnable {
    public final byte a;
    public final nrb b;

    public yqb(nrb nrbVar, byte b) {
        this.a = b;
        this.b = nrbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        nrb nrbVar = this.b;
        switch (b) {
            case 0:
                if (nrbVar.N && nrbVar.E != null) {
                    if (nrbVar.Z && nrbVar.W == null) {
                        l = gl.M(8.0f);
                    } else if (nrbVar.W != null) {
                        l = nrbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!nrbVar.Z && !nrbVar.j0) {
                        boolean z = nrbVar.O;
                        irb irbVar = nrbVar.W;
                        if (z) {
                            if (irbVar.getBottom() - l < nrbVar.F.getMeasuredHeight() - nrbVar.n()) {
                                i = nrbVar.W.getBottom() - nrbVar.F.getMeasuredHeight();
                                o = nrbVar.n();
                                l = i + o;
                            }
                        } else if (irbVar.getTop() + l > nrbVar.o()) {
                            i = -nrbVar.W.getTop();
                            o = nrbVar.o();
                            l = i + o;
                        }
                    }
                    qb9 qb9Var = nrbVar.E;
                    if (qb9Var != null) {
                        if (!nrbVar.O) {
                            l = -l;
                        }
                        qb9Var.scrollBy(0, l);
                    }
                    gl.d3(this);
                    return;
                }
                return;
            case 1:
                nrb nrbVar2 = this.b;
                lbb lbbVar = nrbVar2.m0;
                Rect rect = nrbVar2.B;
                fk2 fk2Var = nrbVar2.a0;
                irb irbVar2 = nrbVar2.X;
                if (irbVar2 != null && nrbVar2.C != null) {
                    irb irbVar3 = nrbVar2.W;
                    CharSequence r = nrbVar2.r(irbVar2, true);
                    qb9 qb9Var2 = nrbVar2.E;
                    if (qb9Var2 != null) {
                        qb9Var2.M0(false);
                    }
                    int i2 = nrbVar2.s;
                    int i3 = nrbVar2.t;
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
                    int j = nrbVar2.j(i2, i3, nrbVar2.c, nrbVar2.d, irbVar2, true);
                    if (j >= r.length()) {
                        nrbVar2.h(j, fk2Var, true);
                        Layout layout = (Layout) fk2Var.d;
                        if (layout == null) {
                            nrbVar2.v = -1;
                            nrbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - nrbVar2.c;
                        if (f < ((Layout) fk2Var.d).getLineRight(lineCount) + gl.M(4.0f) && f > ((Layout) fk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = nrbVar2.c;
                        int i9 = nrbVar2.d;
                        nrbVar2.e(false);
                        nrbVar2.C.setVisibility(0);
                        nrbVar2.K(irbVar2, irbVar3);
                        nrbVar2.u = j;
                        nrbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            vw3[] vw3VarArr = (vw3[]) spanned.getSpans(0, r.length(), vw3.class);
                            int length = vw3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    vw3 vw3Var = vw3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(vw3Var);
                                    int spanEnd = spanned.getSpanEnd(vw3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        nrbVar2.u = spanStart;
                                        nrbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    gm[] gmVarArr = (gm[]) spanned.getSpans(0, r.length(), gm.class);
                                    int length2 = gmVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            gm gmVar = gmVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(gmVar);
                                            int spanEnd2 = spanned.getSpanEnd(gmVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                nrbVar2.u = spanStart2;
                                                nrbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (nrbVar2.u == nrbVar2.v) {
                            while (true) {
                                int i12 = nrbVar2.u;
                                if (i12 > 0 && nrb.x(r.charAt(i12 - 1))) {
                                    nrbVar2.u--;
                                }
                            }
                            while (nrbVar2.v < r.length() && nrb.x(r.charAt(nrbVar2.v))) {
                                nrbVar2.v++;
                            }
                        }
                        nrbVar2.a = i8;
                        nrbVar2.b = i9;
                        nrbVar2.W = irbVar2;
                        try {
                            nrbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        gl.r(lbbVar);
                        gl.d3(lbbVar);
                        nrbVar2.S();
                        nrbVar2.v();
                        if (irbVar3 != null) {
                            irbVar3.invalidate();
                        }
                        s5f s5fVar = nrbVar2.D;
                        if (s5fVar != null) {
                            s5fVar.a(true);
                        }
                        nrbVar2.i = true;
                        nrbVar2.R = true;
                        nrbVar2.k = true;
                        nrbVar2.g = 0.0f;
                        nrbVar2.f = 0.0f;
                        nrbVar2.E();
                    }
                    nrbVar2.z = false;
                    nrbVar2.e = false;
                    return;
                }
                return;
            default:
                an4 an4Var = nrbVar.Y;
                if (an4Var != null && !nrbVar.P) {
                    an4Var.hide(Long.MAX_VALUE);
                    gl.e3(nrbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
