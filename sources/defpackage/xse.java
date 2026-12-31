package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class xse implements Runnable {
    public final byte a;
    public final mte b;

    public xse(mte mteVar, byte b) {
        this.a = b;
        this.b = mteVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        mte mteVar = this.b;
        switch (b) {
            case 0:
                if (mteVar.N && mteVar.E != null) {
                    if (mteVar.Z && mteVar.W == null) {
                        l = pm.M(8.0f);
                    } else if (mteVar.W != null) {
                        l = mteVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!mteVar.Z && !mteVar.j0) {
                        boolean z = mteVar.O;
                        hte hteVar = mteVar.W;
                        if (z) {
                            if (hteVar.getBottom() - l < mteVar.F.getMeasuredHeight() - mteVar.n()) {
                                i = mteVar.W.getBottom() - mteVar.F.getMeasuredHeight();
                                o = mteVar.n();
                                l = i + o;
                            }
                        } else if (hteVar.getTop() + l > mteVar.o()) {
                            i = -mteVar.W.getTop();
                            o = mteVar.o();
                            l = i + o;
                        }
                    }
                    rb9 rb9Var = mteVar.E;
                    if (rb9Var != null) {
                        if (!mteVar.O) {
                            l = -l;
                        }
                        rb9Var.scrollBy(0, l);
                    }
                    pm.h3(this);
                    return;
                }
                return;
            case 1:
                mte mteVar2 = this.b;
                ocb ocbVar = mteVar2.m0;
                Rect rect = mteVar2.B;
                kj2 kj2Var = mteVar2.a0;
                hte hteVar2 = mteVar2.X;
                if (hteVar2 != null && mteVar2.C != null) {
                    hte hteVar3 = mteVar2.W;
                    CharSequence r = mteVar2.r(hteVar2, true);
                    rb9 rb9Var2 = mteVar2.E;
                    if (rb9Var2 != null) {
                        rb9Var2.P0(false);
                    }
                    int i2 = mteVar2.s;
                    int i3 = mteVar2.t;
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
                    int j = mteVar2.j(i2, i3, mteVar2.c, mteVar2.d, hteVar2, true);
                    if (j >= r.length()) {
                        mteVar2.h(j, kj2Var, true);
                        Layout layout = (Layout) kj2Var.d;
                        if (layout == null) {
                            mteVar2.v = -1;
                            mteVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - mteVar2.c;
                        if (f < ((Layout) kj2Var.d).getLineRight(lineCount) + pm.M(4.0f) && f > ((Layout) kj2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = mteVar2.c;
                        int i9 = mteVar2.d;
                        mteVar2.e(false);
                        mteVar2.C.setVisibility(0);
                        mteVar2.K(hteVar2, hteVar3);
                        mteVar2.u = j;
                        mteVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            tx3[] tx3VarArr = (tx3[]) spanned.getSpans(0, r.length(), tx3.class);
                            int length = tx3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    tx3 tx3Var = tx3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(tx3Var);
                                    int spanEnd = spanned.getSpanEnd(tx3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        mteVar2.u = spanStart;
                                        mteVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    pn[] pnVarArr = (pn[]) spanned.getSpans(0, r.length(), pn.class);
                                    int length2 = pnVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            pn pnVar = pnVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(pnVar);
                                            int spanEnd2 = spanned.getSpanEnd(pnVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                mteVar2.u = spanStart2;
                                                mteVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (mteVar2.u == mteVar2.v) {
                            while (true) {
                                int i12 = mteVar2.u;
                                if (i12 > 0 && mte.x(r.charAt(i12 - 1))) {
                                    mteVar2.u--;
                                }
                            }
                            while (mteVar2.v < r.length() && mte.x(r.charAt(mteVar2.v))) {
                                mteVar2.v++;
                            }
                        }
                        mteVar2.a = i8;
                        mteVar2.b = i9;
                        mteVar2.W = hteVar2;
                        try {
                            mteVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        pm.r(ocbVar);
                        pm.h3(ocbVar);
                        mteVar2.S();
                        mteVar2.v();
                        if (hteVar3 != null) {
                            hteVar3.invalidate();
                        }
                        oci ociVar = mteVar2.D;
                        if (ociVar != null) {
                            ociVar.a(true);
                        }
                        mteVar2.i = true;
                        mteVar2.R = true;
                        mteVar2.k = true;
                        mteVar2.g = 0.0f;
                        mteVar2.f = 0.0f;
                        mteVar2.E();
                    }
                    mteVar2.z = false;
                    mteVar2.e = false;
                    return;
                }
                return;
            default:
                in4 in4Var = mteVar.Y;
                if (in4Var != null && !mteVar.P) {
                    in4Var.hide(Long.MAX_VALUE);
                    pm.i3(mteVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
