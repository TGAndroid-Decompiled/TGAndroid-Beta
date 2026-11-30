package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_iv;
public final class wmb extends View {
    public static final imb U = new imb((byte) 0);
    public static final imb V = new imb((byte) 1);
    public static final imb W = new imb((byte) 3);
    public static final imb a0 = new imb((byte) 4);
    public int E;
    public int F;
    public int[] G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    private Path M;
    private Path N;
    public final RectF O;
    public final float[] P;
    public final vmb Q;
    public final ArrayList R;
    public boolean S;
    public final umb T;
    public final ypb a;
    public int b;
    public final mmb c;
    public final mmb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public wmb(Context context, vmb vmbVar, ypb ypbVar) {
        super(context);
        this.c = new mmb(this, true);
        this.d = new mmb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = hl.M(8.0f);
        this.s = hl.M(9.0f);
        this.w = hl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = ypbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = vmbVar;
        umb umbVar = new umb(this, this);
        this.T = umbVar;
        hlc.l(this, umbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(rmb rmbVar, int i, int i2, int i3, int i4) {
        qmb qmbVar = new qmb(i, i2 + i);
        tmb tmbVar = rmbVar.a;
        rmbVar.a = new tmb(tmbVar.a, qmbVar, tmbVar.c, tmbVar.d);
        qmb qmbVar2 = new qmb(i3, i4 + i3);
        tmb tmbVar2 = rmbVar.b;
        rmbVar.b = new tmb(tmbVar2.a, qmbVar2, tmbVar2.c, tmbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        pmb pmbVar = new pmb(this, arrayList.size());
        rmb rmbVar = new rmb();
        qmb qmbVar = new qmb(i2, i4 + i2);
        imb imbVar = a0;
        rmbVar.a = new tmb(false, qmbVar, imbVar, 0.0f);
        rmbVar.b = new tmb(false, new qmb(i, i3 + i), imbVar, 0.0f);
        pmbVar.a = rmbVar;
        pmbVar.j = i2;
        arrayList.add(pmbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        pmb pmbVar = new pmb(this, arrayList.size());
        pmbVar.c = pagetablecell;
        rmb rmbVar = new rmb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        qmb qmbVar = new qmb(i2, i5 + i2);
        imb imbVar = a0;
        rmbVar.a = new tmb(false, qmbVar, imbVar, 0.0f);
        rmbVar.b = new tmb(false, new qmb(i, i3 + i), imbVar, 1.0f);
        pmbVar.a = rmbVar;
        pmbVar.j = i2;
        arrayList.add(pmbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        mmb mmbVar;
        tmb tmbVar;
        tmb tmbVar2;
        Throwable th;
        int i;
        int i2 = this.n;
        if (i2 == 0) {
            if (this.e == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                mmbVar = this.c;
            } else {
                mmbVar = this.d;
            }
            int i3 = mmbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    rmb rmbVar = e(i6).a;
                    if (z) {
                        tmbVar = rmbVar.a;
                    } else {
                        tmbVar = rmbVar.b;
                    }
                    qmb qmbVar = tmbVar.b;
                    boolean z2 = tmbVar.a;
                    int a = qmbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = qmbVar.a;
                        }
                        if (z) {
                            tmbVar2 = rmbVar.b;
                        } else {
                            tmbVar2 = rmbVar.a;
                        }
                        qmb qmbVar2 = tmbVar2.b;
                        int a2 = qmbVar2.a();
                        int i7 = qmbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (qmbVar2.a() <= 1024) {
                                boolean z3 = tmbVar2.a;
                                int a3 = qmbVar2.a();
                                if (i3 != 0) {
                                    if (z3) {
                                        i = Math.min(i7, i3);
                                    } else {
                                        i = 0;
                                    }
                                    a3 = Math.min(a3, i3 - i);
                                }
                                if (z3) {
                                    i5 = i7;
                                }
                                if (i3 != 0) {
                                    if (!z2 || !z3) {
                                        while (true) {
                                            int i8 = i5 + a3;
                                            if (i8 <= i3) {
                                                for (int i9 = i5; i9 < i8; i9++) {
                                                    if (iArr[i9] <= i4) {
                                                    }
                                                }
                                                break;
                                            }
                                            if (z3) {
                                                i4++;
                                            } else if (i8 <= i3) {
                                                i5++;
                                            } else {
                                                i4++;
                                                i5 = 0;
                                            }
                                        }
                                    }
                                    Arrays.fill(iArr, Math.min(i5, i3), Math.min(i5 + a3, i3), i4 + a);
                                }
                                if (z) {
                                    l(rmbVar, i4, a, i5, a3);
                                } else {
                                    l(rmbVar, i5, a3, i4, a);
                                }
                                i5 += a3;
                            }
                        } else {
                            th = null;
                        }
                        h("Table row or column span out of bounds");
                        throw th;
                    }
                    h("Table row or column span out of bounds");
                    throw null;
                }
                int childCount2 = getChildCount();
                int i10 = 1;
                for (int i11 = 0; i11 < childCount2; i11++) {
                    i10 = (i10 * 31) + e(i11).a.hashCode();
                }
                this.n = i10;
                return;
            }
            h("Table grid count out of bounds");
            throw null;
        }
        int childCount3 = getChildCount();
        int i12 = 1;
        for (int i13 = 0; i13 < childCount3; i13++) {
            i12 = (i12 * 31) + e(i13).a.hashCode();
        }
        if (i2 != i12) {
            i();
            d();
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        umb umbVar = this.T;
        if (umbVar != null && umbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final pmb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (pmb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(pmb pmbVar, boolean z, boolean z2) {
        mmb mmbVar;
        int[] iArr;
        tmb tmbVar;
        int i;
        if (this.h == 1) {
            return g(pmbVar, z, z2);
        }
        if (z) {
            mmbVar = this.c;
        } else {
            mmbVar = this.d;
        }
        if (z2) {
            if (mmbVar.j == null) {
                mmbVar.j = new int[mmbVar.e() + 1];
            }
            if (!mmbVar.k) {
                mmbVar.b(true);
                mmbVar.k = true;
            }
            iArr = mmbVar.j;
        } else {
            if (mmbVar.l == null) {
                mmbVar.l = new int[mmbVar.e() + 1];
            }
            if (!mmbVar.m) {
                mmbVar.b(false);
                mmbVar.m = true;
            }
            iArr = mmbVar.l;
        }
        rmb rmbVar = pmbVar.a;
        if (z) {
            tmbVar = rmbVar.b;
        } else {
            tmbVar = rmbVar.a;
        }
        qmb qmbVar = tmbVar.b;
        if (z2) {
            i = qmbVar.a;
        } else {
            i = qmbVar.b;
        }
        return iArr[i];
    }

    public final int g(pmb pmbVar, boolean z, boolean z2) {
        int i;
        tmb tmbVar;
        mmb mmbVar;
        boolean z3;
        rmb rmbVar = pmbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) rmbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) rmbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) rmbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) rmbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                tmbVar = rmbVar.b;
                mmbVar = this.c;
            } else {
                tmbVar = rmbVar.a;
                mmbVar = this.d;
            }
            qmb qmbVar = tmbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            mmbVar.e();
            return 0;
        }
        return i;
    }

    public int getAlignmentMode() {
        return this.h;
    }

    public int getChildCount() {
        return this.R.size();
    }

    public int getColumnCount() {
        return this.c.e();
    }

    public int getOrientation() {
        return this.e;
    }

    public int getRenderHeight() {
        return this.F;
    }

    public int getRowCount() {
        return this.d.e();
    }

    public boolean getUseDefaultMargins() {
        return this.f;
    }

    public final void i() {
        this.n = 0;
        mmb mmbVar = this.c;
        mmbVar.k();
        mmb mmbVar2 = this.d;
        mmbVar2.k();
        if (mmbVar != null && mmbVar2 != null) {
            mmbVar.l();
            mmbVar2.l();
        }
    }

    public final void j(pmb pmbVar, int i, int i2, boolean z) {
        pmbVar.d(f(pmbVar, true, false) + f(pmbVar, true, true) + i, f(pmbVar, false, false) + f(pmbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        tmb tmbVar;
        mmb mmbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        gmb gmbVar;
        vmb vmbVar = this.Q;
        int i7 = 0;
        if (z && this.S && this.e == 0) {
            int childCount = getChildCount();
            int size = View.MeasureSpec.getSize(i);
            int i8 = this.w << 1;
            if (this.b > 1) {
                i5 = Math.round(size * 0.8f);
            } else {
                i5 = size;
            }
            int max = Math.max(1, i5 - i8);
            ArrayList arrayList = new ArrayList(childCount);
            gmb[] gmbVarArr = new gmb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                pmb e = e(i9);
                rmb rmbVar = e.a;
                qmb qmbVar = rmbVar.b.b;
                e.e(vmbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) rmbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) rmbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) rmbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = qmbVar.a;
                        int a = qmbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) rmbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        gmbVar = obj;
                    } else {
                        Layout a2 = e.b.a();
                        if (a2 != null) {
                            CharSequence text = a2.getText();
                            textPaint = a2.getPaint();
                            charSequence = text;
                        } else {
                            textPaint = null;
                            charSequence = null;
                        }
                        gmbVar = k4f.b(charSequence, textPaint, qmbVar.a, qmbVar.a(), i8, max, e.e);
                    }
                    gmbVarArr[i9] = gmbVar;
                    arrayList.add(gmbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = k4f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                pmb e2 = e(i12);
                gmb gmbVar2 = gmbVarArr[i12];
                if (gmbVar2 != null) {
                    rmb rmbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = gmbVar2.e;
                        ((ViewGroup.MarginLayoutParams) rmbVar2).width = i6;
                    } else {
                        qmb qmbVar2 = rmbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, qmbVar2.a); max3 < Math.min(this.b, qmbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(vmbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) rmbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) rmbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) rmbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            pmb e3 = e(i14);
            rmb rmbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(vmbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) rmbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) rmbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) rmbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) rmbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) rmbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) rmbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    tmbVar = rmbVar3.b;
                } else {
                    tmbVar = rmbVar3.a;
                }
                tmb tmbVar2 = tmb.e;
                if (tmbVar.a(z2) == a0) {
                    qmb qmbVar3 = tmbVar.b;
                    if (z2) {
                        mmbVar = this.c;
                    } else {
                        mmbVar = this.d;
                    }
                    int[] g = mmbVar.g();
                    int f = (g[qmbVar3.b] - g[qmbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        omb ombVar = e3.b;
                        if (ombVar != null) {
                            i2 = ombVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) rmbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) rmbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) rmbVar3).width, f, false);
                    }
                }
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            e(i).a(canvas, this, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int f;
        int i6;
        wmb wmbVar = this;
        wmbVar.d();
        mmb mmbVar = wmbVar.d;
        mmb mmbVar2 = wmbVar.c;
        if (mmbVar2 != null && mmbVar != null) {
            mmbVar2.l();
            mmbVar.l();
        }
        wmbVar.b = 0;
        int childCount = wmbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            wmbVar.b = Math.max(wmbVar.b, wmbVar.e(i7).a.b.b.b);
        }
        wmbVar.k(i, true);
        if (wmbVar.e == 0) {
            i3 = mmbVar2.i(i);
            if (wmbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                mmbVar2.v.a = i3;
                mmbVar2.w.a = -i3;
                mmbVar2.q = false;
                mmbVar2.g();
            }
            wmbVar.k(i, false);
            i4 = mmbVar.i(i2);
        } else {
            int i8 = mmbVar.i(i2);
            wmbVar.k(i, false);
            i3 = mmbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, wmbVar.getSuggestedMinimumHeight());
        wmbVar.setMeasuredDimension(i3, max);
        mmbVar2.v.a = i3;
        mmbVar2.w.a = -i3;
        mmbVar2.q = false;
        mmbVar2.g();
        mmbVar.v.a = max;
        mmbVar.w.a = -max;
        mmbVar.q = false;
        mmbVar.g();
        int[] g = mmbVar2.g();
        int[] g2 = mmbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = wmbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = wmbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            pmb e = wmbVar.e(i11);
            rmb rmbVar = e.a;
            tmb tmbVar = rmbVar.b;
            tmb tmbVar2 = rmbVar.a;
            qmb qmbVar = tmbVar.b;
            qmb qmbVar2 = tmbVar2.b;
            int i12 = childCount2;
            int i13 = g[qmbVar.a];
            int i14 = g2[qmbVar2.a];
            int i15 = g[qmbVar.b] - i13;
            int i16 = g2[qmbVar2.b] - i14;
            int i17 = e.k;
            mmb mmbVar3 = mmbVar;
            int i18 = e.l;
            imb a = tmbVar.a(true);
            imb a2 = tmbVar2.a(false);
            er9 f2 = mmbVar2.f();
            nmb nmbVar = (nmb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            er9 f3 = mmbVar3.f();
            mmb mmbVar4 = mmbVar2;
            nmb nmbVar2 = (nmb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - nmbVar.d(true));
            int b2 = a2.b(e, i16 - nmbVar2.d(true));
            int f4 = wmbVar.f(e, true, true);
            int f5 = wmbVar.f(e, false, true);
            int f6 = wmbVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + wmbVar.f(e, false, false);
            int a3 = nmbVar.a(wmbVar, e, a, i17 + i19, true);
            wmbVar = this;
            int a4 = nmbVar2.a(wmbVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!wmbVar.J) {
                f = f4 + i20;
            } else {
                f = se4.f(i9, c, f6, i20);
            }
            int i21 = f;
            int i22 = i14 + b2 + a4 + f5;
            if (e.c != null) {
                if (c == e.k && c2 == e.l) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    e.d(c, c2, false);
                }
                int i23 = e.m;
                if (i23 != 0 && i23 != c2) {
                    qmb qmbVar3 = e.a.a.b;
                    if (qmbVar3.b - qmbVar3.a <= 1) {
                        ArrayList arrayList2 = wmbVar.L;
                        int size = arrayList2.size();
                        int i24 = i6;
                        while (true) {
                            if (i24 < size) {
                                PointF pointF = (PointF) arrayList2.get(i24);
                                float f8 = pointF.x;
                                float f9 = e.a.a.b.a;
                                if (f8 > f9 || pointF.y <= f9) {
                                    i24++;
                                }
                            } else {
                                arrayList.add(e);
                                break;
                            }
                        }
                    }
                }
            }
            e.p = i21;
            e.q = i22;
            i10 = i11 + 1;
            mmbVar = mmbVar3;
            childCount2 = i12;
            mmbVar2 = mmbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            pmb pmbVar = (pmb) arrayList.get(i25);
            int i26 = pmbVar.l;
            int i27 = pmbVar.d;
            int i28 = i26 - pmbVar.m;
            ArrayList arrayList3 = wmbVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                pmb pmbVar2 = (pmb) arrayList3.get(i29);
                if (pmbVar.a.a.b.a != pmbVar2.a.a.b.a) {
                    break;
                }
                int i30 = pmbVar.m;
                int i31 = pmbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = pmbVar2.l - i31;
                if (i32 > 0) {
                    i28 = Math.min(i28, i32);
                }
            }
            z = false;
            if (!z) {
                int i33 = i27 - 1;
                while (true) {
                    if (i33 < 0) {
                        break;
                    }
                    pmb pmbVar3 = (pmb) arrayList3.get(i33);
                    if (pmbVar.a.a.b.a != pmbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = pmbVar.m;
                    int i35 = pmbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = pmbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                pmbVar.l = pmbVar.m;
                pmbVar.g();
                max -= i28;
                int i37 = pmbVar.a.a.b.a;
                while (true) {
                    i37++;
                    if (i37 >= copyOf.length) {
                        break;
                    }
                    copyOf[i37] = copyOf[i37] - i28;
                }
                int size4 = arrayList3.size();
                int i38 = size2;
                int i39 = i25;
                int i40 = 0;
                while (i40 < size4) {
                    pmb pmbVar4 = (pmb) arrayList3.get(i40);
                    if (pmbVar == pmbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = pmbVar.a.a.b.a;
                        int i42 = pmbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (pmbVar4.m != pmbVar4.l) {
                                arrayList.remove(pmbVar4);
                                if (pmbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = pmbVar4.l - i28;
                            pmbVar4.l = i43;
                            i5 = i40;
                            pmbVar4.d(pmbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                pmbVar4.q -= i28;
                            }
                        }
                    }
                    i40 = i5 + 1;
                }
                i25 = i39;
                size2 = i38;
            }
            i25++;
        }
        int childCount3 = wmbVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            pmb e2 = wmbVar.e(i44);
            wmbVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        wmbVar.E = i9;
        wmbVar.F = max;
        wmbVar.G = copyOf;
        wmbVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        mmb mmbVar;
        super.requestLayout();
        mmb mmbVar2 = this.c;
        if (mmbVar2 != null && (mmbVar = this.d) != null) {
            mmbVar2.l();
            mmbVar.l();
        }
    }

    public void setAlignmentMode(int i) {
        this.h = i;
        requestLayout();
    }

    public void setBalancedColumns(boolean z) {
        if (this.S == z) {
            return;
        }
        this.S = z;
        requestLayout();
    }

    public void setColumnCount(int i) {
        this.c.n(i);
        i();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z) {
        mmb mmbVar = this.c;
        mmbVar.u = z;
        mmbVar.k();
        i();
        requestLayout();
    }

    public void setDrawLines(boolean z) {
        this.H = z;
    }

    public void setFillWidth(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        requestLayout();
    }

    public void setMinimumCellHeight(int i) {
        this.x = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        if (this.e != i) {
            this.e = i;
            i();
            requestLayout();
        }
    }

    public void setRenderWidth(int i) {
        int i2;
        int i3;
        int measuredWidth = getMeasuredWidth();
        this.E = Math.max(measuredWidth, i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            pmb e = e(i4);
            if (measuredWidth > 0 && (i3 = this.E) != measuredWidth) {
                float f = measuredWidth;
                int round = Math.round((e.n * i3) / f);
                int round2 = Math.round(((e.n + e.o) * this.E) / f);
                e.p = round;
                e.k = Math.max(0, round2 - round);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            } else {
                int i5 = e.n;
                e.p = i5;
                e.k = Math.max(0, (e.o + i5) - i5);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            }
        }
        int[] iArr = this.G;
        if (iArr.length < 2) {
            this.F = getMeasuredHeight();
        } else {
            int length = iArr.length;
            int i6 = length - 1;
            int[] iArr2 = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int[] iArr3 = this.G;
                int i8 = i7 + 1;
                iArr2[i7] = iArr3[i8] - iArr3[i7];
                i7 = i8;
            }
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                pmb e2 = e(i9);
                omb ombVar = e2.b;
                if (ombVar != null) {
                    i2 = ombVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    qmb qmbVar = e2.a.a.b;
                    int max = Math.max(0, qmbVar.a);
                    int min = Math.min(i6, qmbVar.b);
                    if (max < min) {
                        int i10 = 0;
                        for (int i11 = max; i11 < min; i11++) {
                            i10 += iArr2[i11];
                        }
                        int max2 = Math.max(1, Math.round(e2.k / i2)) - i10;
                        while (max < min && max2 > 0) {
                            int i12 = min - max;
                            int i13 = ((max2 + i12) - 1) / i12;
                            iArr2[max] = iArr2[max] + i13;
                            max2 -= i13;
                            max++;
                        }
                    }
                }
            }
            int[] iArr4 = new int[length];
            int i14 = 0;
            while (i14 < i6) {
                int i15 = i14 + 1;
                iArr4[i15] = iArr4[i14] + iArr2[i14];
                i14 = i15;
            }
            this.F = iArr4[i6];
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                pmb e3 = e(i16);
                qmb qmbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, qmbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, qmbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.j(e3.b, e3.c());
            }
        }
        invalidate();
    }

    public void setRowCount(int i) {
        this.d.n(i);
        i();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z) {
        mmb mmbVar = this.d;
        mmbVar.u = z;
        mmbVar.k();
        i();
        requestLayout();
    }

    public void setRtl(boolean z) {
        this.J = z;
    }

    public void setStriped(boolean z) {
        this.I = z;
    }

    public void setUseDefaultMargins(boolean z) {
        this.f = z;
        requestLayout();
    }
}
