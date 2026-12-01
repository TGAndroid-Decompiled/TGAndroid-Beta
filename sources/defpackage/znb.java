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
public final class znb extends View {
    public static final lnb U = new lnb((byte) 0);
    public static final lnb V = new lnb((byte) 1);
    public static final lnb W = new lnb((byte) 3);
    public static final lnb a0 = new lnb((byte) 4);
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
    public final ynb Q;
    public final ArrayList R;
    public boolean S;
    public final xnb T;
    public final brb a;
    public int b;
    public final pnb c;
    public final pnb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public znb(Context context, ynb ynbVar, brb brbVar) {
        super(context);
        this.c = new pnb(this, true);
        this.d = new pnb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = gl.M(8.0f);
        this.s = gl.M(9.0f);
        this.w = gl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = brbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = ynbVar;
        xnb xnbVar = new xnb(this, this);
        this.T = xnbVar;
        imc.l(this, xnbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(unb unbVar, int i, int i2, int i3, int i4) {
        tnb tnbVar = new tnb(i, i2 + i);
        wnb wnbVar = unbVar.a;
        unbVar.a = new wnb(wnbVar.a, tnbVar, wnbVar.c, wnbVar.d);
        tnb tnbVar2 = new tnb(i3, i4 + i3);
        wnb wnbVar2 = unbVar.b;
        unbVar.b = new wnb(wnbVar2.a, tnbVar2, wnbVar2.c, wnbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        snb snbVar = new snb(this, arrayList.size());
        unb unbVar = new unb();
        tnb tnbVar = new tnb(i2, i4 + i2);
        lnb lnbVar = a0;
        unbVar.a = new wnb(false, tnbVar, lnbVar, 0.0f);
        unbVar.b = new wnb(false, new tnb(i, i3 + i), lnbVar, 0.0f);
        snbVar.a = unbVar;
        snbVar.j = i2;
        arrayList.add(snbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        snb snbVar = new snb(this, arrayList.size());
        snbVar.c = pagetablecell;
        unb unbVar = new unb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        tnb tnbVar = new tnb(i2, i5 + i2);
        lnb lnbVar = a0;
        unbVar.a = new wnb(false, tnbVar, lnbVar, 0.0f);
        unbVar.b = new wnb(false, new tnb(i, i3 + i), lnbVar, 1.0f);
        snbVar.a = unbVar;
        snbVar.j = i2;
        arrayList.add(snbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        pnb pnbVar;
        wnb wnbVar;
        wnb wnbVar2;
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
                pnbVar = this.c;
            } else {
                pnbVar = this.d;
            }
            int i3 = pnbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    unb unbVar = e(i6).a;
                    if (z) {
                        wnbVar = unbVar.a;
                    } else {
                        wnbVar = unbVar.b;
                    }
                    tnb tnbVar = wnbVar.b;
                    boolean z2 = wnbVar.a;
                    int a = tnbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = tnbVar.a;
                        }
                        if (z) {
                            wnbVar2 = unbVar.b;
                        } else {
                            wnbVar2 = unbVar.a;
                        }
                        tnb tnbVar2 = wnbVar2.b;
                        int a2 = tnbVar2.a();
                        int i7 = tnbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (tnbVar2.a() <= 1024) {
                                boolean z3 = wnbVar2.a;
                                int a3 = tnbVar2.a();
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
                                    l(unbVar, i4, a, i5, a3);
                                } else {
                                    l(unbVar, i5, a3, i4, a);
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
        xnb xnbVar = this.T;
        if (xnbVar != null && xnbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final snb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (snb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(snb snbVar, boolean z, boolean z2) {
        pnb pnbVar;
        int[] iArr;
        wnb wnbVar;
        int i;
        if (this.h == 1) {
            return g(snbVar, z, z2);
        }
        if (z) {
            pnbVar = this.c;
        } else {
            pnbVar = this.d;
        }
        if (z2) {
            if (pnbVar.j == null) {
                pnbVar.j = new int[pnbVar.e() + 1];
            }
            if (!pnbVar.k) {
                pnbVar.b(true);
                pnbVar.k = true;
            }
            iArr = pnbVar.j;
        } else {
            if (pnbVar.l == null) {
                pnbVar.l = new int[pnbVar.e() + 1];
            }
            if (!pnbVar.m) {
                pnbVar.b(false);
                pnbVar.m = true;
            }
            iArr = pnbVar.l;
        }
        unb unbVar = snbVar.a;
        if (z) {
            wnbVar = unbVar.b;
        } else {
            wnbVar = unbVar.a;
        }
        tnb tnbVar = wnbVar.b;
        if (z2) {
            i = tnbVar.a;
        } else {
            i = tnbVar.b;
        }
        return iArr[i];
    }

    public final int g(snb snbVar, boolean z, boolean z2) {
        int i;
        wnb wnbVar;
        pnb pnbVar;
        boolean z3;
        unb unbVar = snbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) unbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) unbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) unbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) unbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                wnbVar = unbVar.b;
                pnbVar = this.c;
            } else {
                wnbVar = unbVar.a;
                pnbVar = this.d;
            }
            tnb tnbVar = wnbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            pnbVar.e();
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
        pnb pnbVar = this.c;
        pnbVar.k();
        pnb pnbVar2 = this.d;
        pnbVar2.k();
        if (pnbVar != null && pnbVar2 != null) {
            pnbVar.l();
            pnbVar2.l();
        }
    }

    public final void j(snb snbVar, int i, int i2, boolean z) {
        snbVar.d(f(snbVar, true, false) + f(snbVar, true, true) + i, f(snbVar, false, false) + f(snbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        wnb wnbVar;
        pnb pnbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        jnb jnbVar;
        ynb ynbVar = this.Q;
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
            jnb[] jnbVarArr = new jnb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                snb e = e(i9);
                unb unbVar = e.a;
                tnb tnbVar = unbVar.b.b;
                e.e(ynbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) unbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) unbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) unbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = tnbVar.a;
                        int a = tnbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) unbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        jnbVar = obj;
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
                        jnbVar = k5f.b(charSequence, textPaint, tnbVar.a, tnbVar.a(), i8, max, e.e);
                    }
                    jnbVarArr[i9] = jnbVar;
                    arrayList.add(jnbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = k5f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                snb e2 = e(i12);
                jnb jnbVar2 = jnbVarArr[i12];
                if (jnbVar2 != null) {
                    unb unbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = jnbVar2.e;
                        ((ViewGroup.MarginLayoutParams) unbVar2).width = i6;
                    } else {
                        tnb tnbVar2 = unbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, tnbVar2.a); max3 < Math.min(this.b, tnbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(ynbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) unbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) unbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) unbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            snb e3 = e(i14);
            unb unbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(ynbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) unbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) unbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) unbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) unbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) unbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) unbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    wnbVar = unbVar3.b;
                } else {
                    wnbVar = unbVar3.a;
                }
                wnb wnbVar2 = wnb.e;
                if (wnbVar.a(z2) == a0) {
                    tnb tnbVar3 = wnbVar.b;
                    if (z2) {
                        pnbVar = this.c;
                    } else {
                        pnbVar = this.d;
                    }
                    int[] g = pnbVar.g();
                    int f = (g[tnbVar3.b] - g[tnbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        rnb rnbVar = e3.b;
                        if (rnbVar != null) {
                            i2 = rnbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) unbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) unbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) unbVar3).width, f, false);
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
        znb znbVar = this;
        znbVar.d();
        pnb pnbVar = znbVar.d;
        pnb pnbVar2 = znbVar.c;
        if (pnbVar2 != null && pnbVar != null) {
            pnbVar2.l();
            pnbVar.l();
        }
        znbVar.b = 0;
        int childCount = znbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            znbVar.b = Math.max(znbVar.b, znbVar.e(i7).a.b.b.b);
        }
        znbVar.k(i, true);
        if (znbVar.e == 0) {
            i3 = pnbVar2.i(i);
            if (znbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                pnbVar2.v.a = i3;
                pnbVar2.w.a = -i3;
                pnbVar2.q = false;
                pnbVar2.g();
            }
            znbVar.k(i, false);
            i4 = pnbVar.i(i2);
        } else {
            int i8 = pnbVar.i(i2);
            znbVar.k(i, false);
            i3 = pnbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, znbVar.getSuggestedMinimumHeight());
        znbVar.setMeasuredDimension(i3, max);
        pnbVar2.v.a = i3;
        pnbVar2.w.a = -i3;
        pnbVar2.q = false;
        pnbVar2.g();
        pnbVar.v.a = max;
        pnbVar.w.a = -max;
        pnbVar.q = false;
        pnbVar.g();
        int[] g = pnbVar2.g();
        int[] g2 = pnbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = znbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = znbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            snb e = znbVar.e(i11);
            unb unbVar = e.a;
            wnb wnbVar = unbVar.b;
            wnb wnbVar2 = unbVar.a;
            tnb tnbVar = wnbVar.b;
            tnb tnbVar2 = wnbVar2.b;
            int i12 = childCount2;
            int i13 = g[tnbVar.a];
            int i14 = g2[tnbVar2.a];
            int i15 = g[tnbVar.b] - i13;
            int i16 = g2[tnbVar2.b] - i14;
            int i17 = e.k;
            pnb pnbVar3 = pnbVar;
            int i18 = e.l;
            lnb a = wnbVar.a(true);
            lnb a2 = wnbVar2.a(false);
            ds9 f2 = pnbVar2.f();
            qnb qnbVar = (qnb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            ds9 f3 = pnbVar3.f();
            pnb pnbVar4 = pnbVar2;
            qnb qnbVar2 = (qnb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - qnbVar.d(true));
            int b2 = a2.b(e, i16 - qnbVar2.d(true));
            int f4 = znbVar.f(e, true, true);
            int f5 = znbVar.f(e, false, true);
            int f6 = znbVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + znbVar.f(e, false, false);
            int a3 = qnbVar.a(znbVar, e, a, i17 + i19, true);
            znbVar = this;
            int a4 = qnbVar2.a(znbVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!znbVar.J) {
                f = f4 + i20;
            } else {
                f = nf4.f(i9, c, f6, i20);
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
                    tnb tnbVar3 = e.a.a.b;
                    if (tnbVar3.b - tnbVar3.a <= 1) {
                        ArrayList arrayList2 = znbVar.L;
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
            pnbVar = pnbVar3;
            childCount2 = i12;
            pnbVar2 = pnbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            snb snbVar = (snb) arrayList.get(i25);
            int i26 = snbVar.l;
            int i27 = snbVar.d;
            int i28 = i26 - snbVar.m;
            ArrayList arrayList3 = znbVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                snb snbVar2 = (snb) arrayList3.get(i29);
                if (snbVar.a.a.b.a != snbVar2.a.a.b.a) {
                    break;
                }
                int i30 = snbVar.m;
                int i31 = snbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = snbVar2.l - i31;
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
                    snb snbVar3 = (snb) arrayList3.get(i33);
                    if (snbVar.a.a.b.a != snbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = snbVar.m;
                    int i35 = snbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = snbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                snbVar.l = snbVar.m;
                snbVar.g();
                max -= i28;
                int i37 = snbVar.a.a.b.a;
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
                    snb snbVar4 = (snb) arrayList3.get(i40);
                    if (snbVar == snbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = snbVar.a.a.b.a;
                        int i42 = snbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (snbVar4.m != snbVar4.l) {
                                arrayList.remove(snbVar4);
                                if (snbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = snbVar4.l - i28;
                            snbVar4.l = i43;
                            i5 = i40;
                            snbVar4.d(snbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                snbVar4.q -= i28;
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
        int childCount3 = znbVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            snb e2 = znbVar.e(i44);
            znbVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        znbVar.E = i9;
        znbVar.F = max;
        znbVar.G = copyOf;
        znbVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        pnb pnbVar;
        super.requestLayout();
        pnb pnbVar2 = this.c;
        if (pnbVar2 != null && (pnbVar = this.d) != null) {
            pnbVar2.l();
            pnbVar.l();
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
        pnb pnbVar = this.c;
        pnbVar.u = z;
        pnbVar.k();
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
            snb e = e(i4);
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
                snb e2 = e(i9);
                rnb rnbVar = e2.b;
                if (rnbVar != null) {
                    i2 = rnbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    tnb tnbVar = e2.a.a.b;
                    int max = Math.max(0, tnbVar.a);
                    int min = Math.min(i6, tnbVar.b);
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
                snb e3 = e(i16);
                tnb tnbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, tnbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, tnbVar2.b));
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
        pnb pnbVar = this.d;
        pnbVar.u = z;
        pnbVar.k();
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
