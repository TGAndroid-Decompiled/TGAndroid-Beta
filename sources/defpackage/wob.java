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
public final class wob extends View {
    public static final iob U = new iob((byte) 0);
    public static final iob V = new iob((byte) 1);
    public static final iob W = new iob((byte) 3);
    public static final iob a0 = new iob((byte) 4);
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
    public final vob Q;
    public final ArrayList R;
    public boolean S;
    public final uob T;
    public final zrb a;
    public int b;
    public final mob c;
    public final mob d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public wob(Context context, vob vobVar, zrb zrbVar) {
        super(context);
        this.c = new mob(this, true);
        this.d = new mob(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = pl.M(8.0f);
        this.s = pl.M(9.0f);
        this.w = pl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = zrbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = vobVar;
        uob uobVar = new uob(this, this);
        this.T = uobVar;
        knc.l(this, uobVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(rob robVar, int i, int i2, int i3, int i4) {
        qob qobVar = new qob(i, i2 + i);
        tob tobVar = robVar.a;
        robVar.a = new tob(tobVar.a, qobVar, tobVar.c, tobVar.d);
        qob qobVar2 = new qob(i3, i4 + i3);
        tob tobVar2 = robVar.b;
        robVar.b = new tob(tobVar2.a, qobVar2, tobVar2.c, tobVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        pob pobVar = new pob(this, arrayList.size());
        rob robVar = new rob();
        qob qobVar = new qob(i2, i4 + i2);
        iob iobVar = a0;
        robVar.a = new tob(false, qobVar, iobVar, 0.0f);
        robVar.b = new tob(false, new qob(i, i3 + i), iobVar, 0.0f);
        pobVar.a = robVar;
        pobVar.j = i2;
        arrayList.add(pobVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        pob pobVar = new pob(this, arrayList.size());
        pobVar.c = pagetablecell;
        rob robVar = new rob();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        qob qobVar = new qob(i2, i5 + i2);
        iob iobVar = a0;
        robVar.a = new tob(false, qobVar, iobVar, 0.0f);
        robVar.b = new tob(false, new qob(i, i3 + i), iobVar, 1.0f);
        pobVar.a = robVar;
        pobVar.j = i2;
        arrayList.add(pobVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        mob mobVar;
        tob tobVar;
        tob tobVar2;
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
                mobVar = this.c;
            } else {
                mobVar = this.d;
            }
            int i3 = mobVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    rob robVar = e(i6).a;
                    if (z) {
                        tobVar = robVar.a;
                    } else {
                        tobVar = robVar.b;
                    }
                    qob qobVar = tobVar.b;
                    boolean z2 = tobVar.a;
                    int a = qobVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = qobVar.a;
                        }
                        if (z) {
                            tobVar2 = robVar.b;
                        } else {
                            tobVar2 = robVar.a;
                        }
                        qob qobVar2 = tobVar2.b;
                        int a2 = qobVar2.a();
                        int i7 = qobVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (qobVar2.a() <= 1024) {
                                boolean z3 = tobVar2.a;
                                int a3 = qobVar2.a();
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
                                    l(robVar, i4, a, i5, a3);
                                } else {
                                    l(robVar, i5, a3, i4, a);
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
        uob uobVar = this.T;
        if (uobVar != null && uobVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final pob e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (pob) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(pob pobVar, boolean z, boolean z2) {
        mob mobVar;
        int[] iArr;
        tob tobVar;
        int i;
        if (this.h == 1) {
            return g(pobVar, z, z2);
        }
        if (z) {
            mobVar = this.c;
        } else {
            mobVar = this.d;
        }
        if (z2) {
            if (mobVar.j == null) {
                mobVar.j = new int[mobVar.e() + 1];
            }
            if (!mobVar.k) {
                mobVar.b(true);
                mobVar.k = true;
            }
            iArr = mobVar.j;
        } else {
            if (mobVar.l == null) {
                mobVar.l = new int[mobVar.e() + 1];
            }
            if (!mobVar.m) {
                mobVar.b(false);
                mobVar.m = true;
            }
            iArr = mobVar.l;
        }
        rob robVar = pobVar.a;
        if (z) {
            tobVar = robVar.b;
        } else {
            tobVar = robVar.a;
        }
        qob qobVar = tobVar.b;
        if (z2) {
            i = qobVar.a;
        } else {
            i = qobVar.b;
        }
        return iArr[i];
    }

    public final int g(pob pobVar, boolean z, boolean z2) {
        int i;
        tob tobVar;
        mob mobVar;
        boolean z3;
        rob robVar = pobVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) robVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) robVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) robVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) robVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                tobVar = robVar.b;
                mobVar = this.c;
            } else {
                tobVar = robVar.a;
                mobVar = this.d;
            }
            qob qobVar = tobVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            mobVar.e();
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
        mob mobVar = this.c;
        mobVar.k();
        mob mobVar2 = this.d;
        mobVar2.k();
        if (mobVar != null && mobVar2 != null) {
            mobVar.l();
            mobVar2.l();
        }
    }

    public final void j(pob pobVar, int i, int i2, boolean z) {
        pobVar.d(f(pobVar, true, false) + f(pobVar, true, true) + i, f(pobVar, false, false) + f(pobVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        tob tobVar;
        mob mobVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        gob gobVar;
        vob vobVar = this.Q;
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
            gob[] gobVarArr = new gob[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                pob e = e(i9);
                rob robVar = e.a;
                qob qobVar = robVar.b.b;
                e.e(vobVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) robVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) robVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) robVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = qobVar.a;
                        int a = qobVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) robVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        gobVar = obj;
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
                        gobVar = m6f.b(charSequence, textPaint, qobVar.a, qobVar.a(), i8, max, e.e);
                    }
                    gobVarArr[i9] = gobVar;
                    arrayList.add(gobVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = m6f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                pob e2 = e(i12);
                gob gobVar2 = gobVarArr[i12];
                if (gobVar2 != null) {
                    rob robVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = gobVar2.e;
                        ((ViewGroup.MarginLayoutParams) robVar2).width = i6;
                    } else {
                        qob qobVar2 = robVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, qobVar2.a); max3 < Math.min(this.b, qobVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(vobVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) robVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) robVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) robVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            pob e3 = e(i14);
            rob robVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(vobVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) robVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) robVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) robVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) robVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) robVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) robVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    tobVar = robVar3.b;
                } else {
                    tobVar = robVar3.a;
                }
                tob tobVar2 = tob.e;
                if (tobVar.a(z2) == a0) {
                    qob qobVar3 = tobVar.b;
                    if (z2) {
                        mobVar = this.c;
                    } else {
                        mobVar = this.d;
                    }
                    int[] g = mobVar.g();
                    int f = (g[qobVar3.b] - g[qobVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        oob oobVar = e3.b;
                        if (oobVar != null) {
                            i2 = oobVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) robVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) robVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) robVar3).width, f, false);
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
        wob wobVar = this;
        wobVar.d();
        mob mobVar = wobVar.d;
        mob mobVar2 = wobVar.c;
        if (mobVar2 != null && mobVar != null) {
            mobVar2.l();
            mobVar.l();
        }
        wobVar.b = 0;
        int childCount = wobVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            wobVar.b = Math.max(wobVar.b, wobVar.e(i7).a.b.b.b);
        }
        wobVar.k(i, true);
        if (wobVar.e == 0) {
            i3 = mobVar2.i(i);
            if (wobVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                mobVar2.v.a = i3;
                mobVar2.w.a = -i3;
                mobVar2.q = false;
                mobVar2.g();
            }
            wobVar.k(i, false);
            i4 = mobVar.i(i2);
        } else {
            int i8 = mobVar.i(i2);
            wobVar.k(i, false);
            i3 = mobVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, wobVar.getSuggestedMinimumHeight());
        wobVar.setMeasuredDimension(i3, max);
        mobVar2.v.a = i3;
        mobVar2.w.a = -i3;
        mobVar2.q = false;
        mobVar2.g();
        mobVar.v.a = max;
        mobVar.w.a = -max;
        mobVar.q = false;
        mobVar.g();
        int[] g = mobVar2.g();
        int[] g2 = mobVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = wobVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = wobVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            pob e = wobVar.e(i11);
            rob robVar = e.a;
            tob tobVar = robVar.b;
            tob tobVar2 = robVar.a;
            qob qobVar = tobVar.b;
            qob qobVar2 = tobVar2.b;
            int i12 = childCount2;
            int i13 = g[qobVar.a];
            int i14 = g2[qobVar2.a];
            int i15 = g[qobVar.b] - i13;
            int i16 = g2[qobVar2.b] - i14;
            int i17 = e.k;
            mob mobVar3 = mobVar;
            int i18 = e.l;
            iob a = tobVar.a(true);
            iob a2 = tobVar2.a(false);
            ys9 f2 = mobVar2.f();
            nob nobVar = (nob) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            ys9 f3 = mobVar3.f();
            mob mobVar4 = mobVar2;
            nob nobVar2 = (nob) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - nobVar.d(true));
            int b2 = a2.b(e, i16 - nobVar2.d(true));
            int f4 = wobVar.f(e, true, true);
            int f5 = wobVar.f(e, false, true);
            int f6 = wobVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + wobVar.f(e, false, false);
            int a3 = nobVar.a(wobVar, e, a, i17 + i19, true);
            wobVar = this;
            int a4 = nobVar2.a(wobVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!wobVar.J) {
                f = f4 + i20;
            } else {
                f = en4.f(i9, c, f6, i20);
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
                    qob qobVar3 = e.a.a.b;
                    if (qobVar3.b - qobVar3.a <= 1) {
                        ArrayList arrayList2 = wobVar.L;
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
            mobVar = mobVar3;
            childCount2 = i12;
            mobVar2 = mobVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            pob pobVar = (pob) arrayList.get(i25);
            int i26 = pobVar.l;
            int i27 = pobVar.d;
            int i28 = i26 - pobVar.m;
            ArrayList arrayList3 = wobVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                pob pobVar2 = (pob) arrayList3.get(i29);
                if (pobVar.a.a.b.a != pobVar2.a.a.b.a) {
                    break;
                }
                int i30 = pobVar.m;
                int i31 = pobVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = pobVar2.l - i31;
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
                    pob pobVar3 = (pob) arrayList3.get(i33);
                    if (pobVar.a.a.b.a != pobVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = pobVar.m;
                    int i35 = pobVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = pobVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                pobVar.l = pobVar.m;
                pobVar.g();
                max -= i28;
                int i37 = pobVar.a.a.b.a;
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
                    pob pobVar4 = (pob) arrayList3.get(i40);
                    if (pobVar == pobVar4) {
                        i5 = i40;
                    } else {
                        int i41 = pobVar.a.a.b.a;
                        int i42 = pobVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (pobVar4.m != pobVar4.l) {
                                arrayList.remove(pobVar4);
                                if (pobVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = pobVar4.l - i28;
                            pobVar4.l = i43;
                            i5 = i40;
                            pobVar4.d(pobVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                pobVar4.q -= i28;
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
        int childCount3 = wobVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            pob e2 = wobVar.e(i44);
            wobVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        wobVar.E = i9;
        wobVar.F = max;
        wobVar.G = copyOf;
        wobVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        mob mobVar;
        super.requestLayout();
        mob mobVar2 = this.c;
        if (mobVar2 != null && (mobVar = this.d) != null) {
            mobVar2.l();
            mobVar.l();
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
        mob mobVar = this.c;
        mobVar.u = z;
        mobVar.k();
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
            pob e = e(i4);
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
                pob e2 = e(i9);
                oob oobVar = e2.b;
                if (oobVar != null) {
                    i2 = oobVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    qob qobVar = e2.a.a.b;
                    int max = Math.max(0, qobVar.a);
                    int min = Math.min(i6, qobVar.b);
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
                pob e3 = e(i16);
                qob qobVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, qobVar2.a));
                int max4 = Math.max(max3, Math.min(i6, qobVar2.b));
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
        mob mobVar = this.d;
        mobVar.u = z;
        mobVar.k();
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
