package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class zge implements Runnable {
    public final byte a;
    public final ohe b;

    public zge(ohe oheVar, byte b) {
        this.a = b;
        this.b = oheVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        ohe oheVar = this.b;
        switch (b) {
            case 0:
                if (oheVar.N && oheVar.E != null) {
                    if (oheVar.Z && oheVar.W == null) {
                        l = nm.M(8.0f);
                    } else if (oheVar.W != null) {
                        l = oheVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!oheVar.Z && !oheVar.j0) {
                        boolean z = oheVar.O;
                        jhe jheVar = oheVar.W;
                        if (z) {
                            if (jheVar.getBottom() - l < oheVar.F.getMeasuredHeight() - oheVar.n()) {
                                i = oheVar.W.getBottom() - oheVar.F.getMeasuredHeight();
                                o = oheVar.n();
                                l = i + o;
                            }
                        } else if (jheVar.getTop() + l > oheVar.o()) {
                            i = -oheVar.W.getTop();
                            o = oheVar.o();
                            l = i + o;
                        }
                    }
                    kf9 kf9Var = oheVar.E;
                    if (kf9Var != null) {
                        if (!oheVar.O) {
                            l = -l;
                        }
                        kf9Var.scrollBy(0, l);
                    }
                    nm.h3(this);
                    return;
                }
                return;
            case 1:
                ohe oheVar2 = this.b;
                ghb ghbVar = oheVar2.m0;
                Rect rect = oheVar2.B;
                vk2 vk2Var = oheVar2.a0;
                jhe jheVar2 = oheVar2.X;
                if (jheVar2 != null && oheVar2.C != null) {
                    jhe jheVar3 = oheVar2.W;
                    CharSequence r = oheVar2.r(jheVar2, true);
                    kf9 kf9Var2 = oheVar2.E;
                    if (kf9Var2 != null) {
                        kf9Var2.P0(false);
                    }
                    int i2 = oheVar2.s;
                    int i3 = oheVar2.t;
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
                    int j = oheVar2.j(i2, i3, oheVar2.c, oheVar2.d, jheVar2, true);
                    if (j >= r.length()) {
                        oheVar2.h(j, vk2Var, true);
                        Layout layout = (Layout) vk2Var.d;
                        if (layout == null) {
                            oheVar2.v = -1;
                            oheVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - oheVar2.c;
                        if (f < ((Layout) vk2Var.d).getLineRight(lineCount) + nm.M(4.0f) && f > ((Layout) vk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = oheVar2.c;
                        int i9 = oheVar2.d;
                        oheVar2.e(false);
                        oheVar2.C.setVisibility(0);
                        oheVar2.K(jheVar2, jheVar3);
                        oheVar2.u = j;
                        oheVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            kz3[] kz3VarArr = (kz3[]) spanned.getSpans(0, r.length(), kz3.class);
                            int length = kz3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    kz3 kz3Var = kz3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(kz3Var);
                                    int spanEnd = spanned.getSpanEnd(kz3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        oheVar2.u = spanStart;
                                        oheVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    nn[] nnVarArr = (nn[]) spanned.getSpans(0, r.length(), nn.class);
                                    int length2 = nnVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            nn nnVar = nnVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(nnVar);
                                            int spanEnd2 = spanned.getSpanEnd(nnVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                oheVar2.u = spanStart2;
                                                oheVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (oheVar2.u == oheVar2.v) {
                            while (true) {
                                int i12 = oheVar2.u;
                                if (i12 > 0 && ohe.x(r.charAt(i12 - 1))) {
                                    oheVar2.u--;
                                }
                            }
                            while (oheVar2.v < r.length() && ohe.x(r.charAt(oheVar2.v))) {
                                oheVar2.v++;
                            }
                        }
                        oheVar2.a = i8;
                        oheVar2.b = i9;
                        oheVar2.W = jheVar2;
                        try {
                            oheVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        nm.r(ghbVar);
                        nm.h3(ghbVar);
                        oheVar2.S();
                        oheVar2.v();
                        if (jheVar3 != null) {
                            jheVar3.invalidate();
                        }
                        d0i d0iVar = oheVar2.D;
                        if (d0iVar != null) {
                            d0iVar.a(true);
                        }
                        oheVar2.i = true;
                        oheVar2.R = true;
                        oheVar2.k = true;
                        oheVar2.g = 0.0f;
                        oheVar2.f = 0.0f;
                        oheVar2.E();
                    }
                    oheVar2.z = false;
                    oheVar2.e = false;
                    return;
                }
                return;
            default:
                tp4 tp4Var = oheVar.Y;
                if (tp4Var != null && !oheVar.P) {
                    tp4Var.hide(Long.MAX_VALUE);
                    nm.i3(oheVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
