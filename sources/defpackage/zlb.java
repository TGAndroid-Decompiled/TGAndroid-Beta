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
public final class zlb extends View {
    public static final llb U = new llb((byte) 0);
    public static final llb V = new llb((byte) 1);
    public static final llb W = new llb((byte) 3);
    public static final llb a0 = new llb((byte) 4);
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
    public final ylb Q;
    public final ArrayList R;
    public boolean S;
    public final xlb T;
    public final cpb a;
    public int b;
    public final plb c;
    public final plb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public zlb(Context context, ylb ylbVar, cpb cpbVar) {
        super(context);
        this.c = new plb(this, true);
        this.d = new plb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = hm.L(8.0f);
        this.s = hm.L(9.0f);
        this.w = hm.L(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = cpbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = ylbVar;
        xlb xlbVar = new xlb(this, this);
        this.T = xlbVar;
        lkc.l(this, xlbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(ulb ulbVar, int i, int i2, int i3, int i4) {
        tlb tlbVar = new tlb(i, i2 + i);
        wlb wlbVar = ulbVar.a;
        ulbVar.a = new wlb(wlbVar.a, tlbVar, wlbVar.c, wlbVar.d);
        tlb tlbVar2 = new tlb(i3, i4 + i3);
        wlb wlbVar2 = ulbVar.b;
        ulbVar.b = new wlb(wlbVar2.a, tlbVar2, wlbVar2.c, wlbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        slb slbVar = new slb(this, arrayList.size());
        ulb ulbVar = new ulb();
        tlb tlbVar = new tlb(i2, i4 + i2);
        llb llbVar = a0;
        ulbVar.a = new wlb(false, tlbVar, llbVar, 0.0f);
        ulbVar.b = new wlb(false, new tlb(i, i3 + i), llbVar, 0.0f);
        slbVar.a = ulbVar;
        slbVar.j = i2;
        arrayList.add(slbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        slb slbVar = new slb(this, arrayList.size());
        slbVar.c = pagetablecell;
        ulb ulbVar = new ulb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        tlb tlbVar = new tlb(i2, i5 + i2);
        llb llbVar = a0;
        ulbVar.a = new wlb(false, tlbVar, llbVar, 0.0f);
        ulbVar.b = new wlb(false, new tlb(i, i3 + i), llbVar, 1.0f);
        slbVar.a = ulbVar;
        slbVar.j = i2;
        arrayList.add(slbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        plb plbVar;
        wlb wlbVar;
        wlb wlbVar2;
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
                plbVar = this.c;
            } else {
                plbVar = this.d;
            }
            int i3 = plbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    ulb ulbVar = e(i6).a;
                    if (z) {
                        wlbVar = ulbVar.a;
                    } else {
                        wlbVar = ulbVar.b;
                    }
                    tlb tlbVar = wlbVar.b;
                    boolean z2 = wlbVar.a;
                    int a = tlbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = tlbVar.a;
                        }
                        if (z) {
                            wlbVar2 = ulbVar.b;
                        } else {
                            wlbVar2 = ulbVar.a;
                        }
                        tlb tlbVar2 = wlbVar2.b;
                        int a2 = tlbVar2.a();
                        int i7 = tlbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (tlbVar2.a() <= 1024) {
                                boolean z3 = wlbVar2.a;
                                int a3 = tlbVar2.a();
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
                                    l(ulbVar, i4, a, i5, a3);
                                } else {
                                    l(ulbVar, i5, a3, i4, a);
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
        xlb xlbVar = this.T;
        if (xlbVar != null && xlbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final slb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (slb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(slb slbVar, boolean z, boolean z2) {
        plb plbVar;
        int[] iArr;
        wlb wlbVar;
        int i;
        if (this.h == 1) {
            return g(slbVar, z, z2);
        }
        if (z) {
            plbVar = this.c;
        } else {
            plbVar = this.d;
        }
        if (z2) {
            if (plbVar.j == null) {
                plbVar.j = new int[plbVar.e() + 1];
            }
            if (!plbVar.k) {
                plbVar.b(true);
                plbVar.k = true;
            }
            iArr = plbVar.j;
        } else {
            if (plbVar.l == null) {
                plbVar.l = new int[plbVar.e() + 1];
            }
            if (!plbVar.m) {
                plbVar.b(false);
                plbVar.m = true;
            }
            iArr = plbVar.l;
        }
        ulb ulbVar = slbVar.a;
        if (z) {
            wlbVar = ulbVar.b;
        } else {
            wlbVar = ulbVar.a;
        }
        tlb tlbVar = wlbVar.b;
        if (z2) {
            i = tlbVar.a;
        } else {
            i = tlbVar.b;
        }
        return iArr[i];
    }

    public final int g(slb slbVar, boolean z, boolean z2) {
        int i;
        wlb wlbVar;
        plb plbVar;
        boolean z3;
        ulb ulbVar = slbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) ulbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) ulbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) ulbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) ulbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                wlbVar = ulbVar.b;
                plbVar = this.c;
            } else {
                wlbVar = ulbVar.a;
                plbVar = this.d;
            }
            tlb tlbVar = wlbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            plbVar.e();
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
        plb plbVar = this.c;
        plbVar.k();
        plb plbVar2 = this.d;
        plbVar2.k();
        if (plbVar != null && plbVar2 != null) {
            plbVar.l();
            plbVar2.l();
        }
    }

    public final void j(slb slbVar, int i, int i2, boolean z) {
        slbVar.d(f(slbVar, true, false) + f(slbVar, true, true) + i, f(slbVar, false, false) + f(slbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        wlb wlbVar;
        plb plbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        jlb jlbVar;
        ylb ylbVar = this.Q;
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
            jlb[] jlbVarArr = new jlb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                slb e = e(i9);
                ulb ulbVar = e.a;
                tlb tlbVar = ulbVar.b.b;
                e.e(ylbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) ulbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) ulbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) ulbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = tlbVar.a;
                        int a = tlbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) ulbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        jlbVar = obj;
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
                        jlbVar = c3f.b(charSequence, textPaint, tlbVar.a, tlbVar.a(), i8, max, e.e);
                    }
                    jlbVarArr[i9] = jlbVar;
                    arrayList.add(jlbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = c3f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                slb e2 = e(i12);
                jlb jlbVar2 = jlbVarArr[i12];
                if (jlbVar2 != null) {
                    ulb ulbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = jlbVar2.e;
                        ((ViewGroup.MarginLayoutParams) ulbVar2).width = i6;
                    } else {
                        tlb tlbVar2 = ulbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, tlbVar2.a); max3 < Math.min(this.b, tlbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(ylbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) ulbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) ulbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) ulbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            slb e3 = e(i14);
            ulb ulbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(ylbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) ulbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) ulbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) ulbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) ulbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) ulbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) ulbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    wlbVar = ulbVar3.b;
                } else {
                    wlbVar = ulbVar3.a;
                }
                wlb wlbVar2 = wlb.e;
                if (wlbVar.a(z2) == a0) {
                    tlb tlbVar3 = wlbVar.b;
                    if (z2) {
                        plbVar = this.c;
                    } else {
                        plbVar = this.d;
                    }
                    int[] g = plbVar.g();
                    int f = (g[tlbVar3.b] - g[tlbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        rlb rlbVar = e3.b;
                        if (rlbVar != null) {
                            i2 = rlbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) ulbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) ulbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) ulbVar3).width, f, false);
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
        zlb zlbVar = this;
        zlbVar.d();
        plb plbVar = zlbVar.d;
        plb plbVar2 = zlbVar.c;
        if (plbVar2 != null && plbVar != null) {
            plbVar2.l();
            plbVar.l();
        }
        zlbVar.b = 0;
        int childCount = zlbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            zlbVar.b = Math.max(zlbVar.b, zlbVar.e(i7).a.b.b.b);
        }
        zlbVar.k(i, true);
        if (zlbVar.e == 0) {
            i3 = plbVar2.i(i);
            if (zlbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                plbVar2.v.a = i3;
                plbVar2.w.a = -i3;
                plbVar2.q = false;
                plbVar2.g();
            }
            zlbVar.k(i, false);
            i4 = plbVar.i(i2);
        } else {
            int i8 = plbVar.i(i2);
            zlbVar.k(i, false);
            i3 = plbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, zlbVar.getSuggestedMinimumHeight());
        zlbVar.setMeasuredDimension(i3, max);
        plbVar2.v.a = i3;
        plbVar2.w.a = -i3;
        plbVar2.q = false;
        plbVar2.g();
        plbVar.v.a = max;
        plbVar.w.a = -max;
        plbVar.q = false;
        plbVar.g();
        int[] g = plbVar2.g();
        int[] g2 = plbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = zlbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = zlbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            slb e = zlbVar.e(i11);
            ulb ulbVar = e.a;
            wlb wlbVar = ulbVar.b;
            wlb wlbVar2 = ulbVar.a;
            tlb tlbVar = wlbVar.b;
            tlb tlbVar2 = wlbVar2.b;
            int i12 = childCount2;
            int i13 = g[tlbVar.a];
            int i14 = g2[tlbVar2.a];
            int i15 = g[tlbVar.b] - i13;
            int i16 = g2[tlbVar2.b] - i14;
            int i17 = e.k;
            plb plbVar3 = plbVar;
            int i18 = e.l;
            llb a = wlbVar.a(true);
            llb a2 = wlbVar2.a(false);
            gq9 f2 = plbVar2.f();
            qlb qlbVar = (qlb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            gq9 f3 = plbVar3.f();
            plb plbVar4 = plbVar2;
            qlb qlbVar2 = (qlb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - qlbVar.d(true));
            int b2 = a2.b(e, i16 - qlbVar2.d(true));
            int f4 = zlbVar.f(e, true, true);
            int f5 = zlbVar.f(e, false, true);
            int f6 = zlbVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + zlbVar.f(e, false, false);
            int a3 = qlbVar.a(zlbVar, e, a, i17 + i19, true);
            zlbVar = this;
            int a4 = qlbVar2.a(zlbVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!zlbVar.J) {
                f = f4 + i20;
            } else {
                f = te4.f(i9, c, f6, i20);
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
                    tlb tlbVar3 = e.a.a.b;
                    if (tlbVar3.b - tlbVar3.a <= 1) {
                        ArrayList arrayList2 = zlbVar.L;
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
            plbVar = plbVar3;
            childCount2 = i12;
            plbVar2 = plbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            slb slbVar = (slb) arrayList.get(i25);
            int i26 = slbVar.l;
            int i27 = slbVar.d;
            int i28 = i26 - slbVar.m;
            ArrayList arrayList3 = zlbVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                slb slbVar2 = (slb) arrayList3.get(i29);
                if (slbVar.a.a.b.a != slbVar2.a.a.b.a) {
                    break;
                }
                int i30 = slbVar.m;
                int i31 = slbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = slbVar2.l - i31;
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
                    slb slbVar3 = (slb) arrayList3.get(i33);
                    if (slbVar.a.a.b.a != slbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = slbVar.m;
                    int i35 = slbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = slbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                slbVar.l = slbVar.m;
                slbVar.g();
                max -= i28;
                int i37 = slbVar.a.a.b.a;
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
                    slb slbVar4 = (slb) arrayList3.get(i40);
                    if (slbVar == slbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = slbVar.a.a.b.a;
                        int i42 = slbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (slbVar4.m != slbVar4.l) {
                                arrayList.remove(slbVar4);
                                if (slbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = slbVar4.l - i28;
                            slbVar4.l = i43;
                            i5 = i40;
                            slbVar4.d(slbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                slbVar4.q -= i28;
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
        int childCount3 = zlbVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            slb e2 = zlbVar.e(i44);
            zlbVar.Q.g(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        zlbVar.E = i9;
        zlbVar.F = max;
        zlbVar.G = copyOf;
        zlbVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        plb plbVar;
        super.requestLayout();
        plb plbVar2 = this.c;
        if (plbVar2 != null && (plbVar = this.d) != null) {
            plbVar2.l();
            plbVar.l();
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
        plb plbVar = this.c;
        plbVar.u = z;
        plbVar.k();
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
            slb e = e(i4);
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
                slb e2 = e(i9);
                rlb rlbVar = e2.b;
                if (rlbVar != null) {
                    i2 = rlbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    tlb tlbVar = e2.a.a.b;
                    int max = Math.max(0, tlbVar.a);
                    int min = Math.min(i6, tlbVar.b);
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
                slb e3 = e(i16);
                tlb tlbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, tlbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, tlbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.g(e3.b, e3.c());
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
        plb plbVar = this.d;
        plbVar.u = z;
        plbVar.k();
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
