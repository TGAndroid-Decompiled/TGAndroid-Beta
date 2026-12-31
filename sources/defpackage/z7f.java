package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class z7f extends FrameLayout implements ss7, ka4, tue {
    public final y7f H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final q7f N;
    public long O;
    public long P;
    public final zn0 Q;
    public cn0 R;
    public cn0 S;
    public float T;
    public float U;
    public tp1 V;
    public boolean W;
    public final zn0 a;
    public boolean a0;
    public final zn0 b;
    public float b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final int e;
    public int e0;
    public final long f;
    public int f0;
    public Boolean g0;
    public final wue h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public rjf k0;
    public Runnable l0;
    public rjf m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final wu1 s;
    public final boolean w;
    public final FrameLayout x;
    public final o7f y;

    public z7f(Activity activity, wu1 wu1Var, int i, long j, boolean z, wue wueVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 380L, true);
        this.b = new zn0(1, this, t43Var, 380L, false);
        this.Q = new zn0(0, new h7f(this), t43Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = wu1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = wueVar;
        long j2 = -j;
        this.n = gd2.p0(gg7.w1(i).O0(Long.valueOf(j2)));
        boolean x = iif.x(gg7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        this.w = !zo6.y("topics_end_reached_", j2, zhf.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, g2i.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.M = frameLayout3;
        addView(frameLayout3, g2i.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        o7f o7fVar = new o7f(this, activity, i, new rjf(this) {
            public final z7f b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                r5f r5fVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                z7f z7fVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        boolean z11 = z7fVar.r;
                        int i5 = z7fVar.e;
                        gg7 w1 = gg7.w1(i5);
                        long j8 = z7fVar.f;
                        long j9 = -j8;
                        iqb O0 = w1.O0(Long.valueOf(j9));
                        s8d b2 = gg7.w1(i5).b2(Long.valueOf(j8));
                        r5f r5fVar2 = gg7.w1(i5).m4;
                        ArrayList m = r5fVar2.m(j9);
                        boolean z12 = z7fVar.n;
                        int i6 = t7f.b;
                        aff M = aff.M(t7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (z7fVar.i0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = m.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                fyb fybVar = (fyb) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (fybVar.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!fybVar.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((aff) c50.g(1, arrayList)).z |= 8;
                                            }
                                            kgfVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        kgfVar.M();
                                        z5 = true;
                                    }
                                    aff M2 = aff.M(t7f.class);
                                    M2.y = j8;
                                    M2.d = fybVar.id;
                                    M2.H = fybVar;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = nth.n(fybVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z7fVar.i0;
                                    if (z12) {
                                        r5fVar = r5fVar2;
                                        j4 = nth.n(fybVar.from_id);
                                    } else {
                                        r5fVar = r5fVar2;
                                        j4 = fybVar.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    r5fVar2 = r5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        r5f r5fVar3 = r5fVar2;
                        if (z5) {
                            kgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !r5fVar3.f(j9) && z7fVar.w) {
                            aff M3 = aff.M(t7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            aff M4 = aff.M(t7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            aff M5 = aff.M(t7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && gd2.w(15, O0)) || iif.x(b2)) {
                                aff M6 = aff.M(t7f.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = z7fVar.f;
                        r5f r5fVar4 = gg7.w1(z7fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = zo6.h(((aff) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        r5fVar4.x(arrayList3, j12);
                        r5fVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kgf kgfVar2 = (kgf) obj2;
                        boolean z14 = z7fVar.n;
                        int i11 = z7fVar.e;
                        gg7 w12 = gg7.w1(i11);
                        long j13 = z7fVar.f;
                        long j14 = -j13;
                        iqb O02 = w12.O0(Long.valueOf(j14));
                        s8d b22 = gg7.w1(i11).b2(Long.valueOf(j13));
                        r5f r5fVar5 = gg7.w1(i11).m4;
                        ArrayList m2 = r5fVar5.m(j14);
                        boolean z15 = z7fVar.r;
                        if (!z15) {
                            int i12 = x7f.b;
                            aff M7 = aff.M(x7f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (z7fVar.i0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = m2.get(i13);
                                i13++;
                                fyb fybVar2 = (fyb) obj4;
                                s8d s8dVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (fybVar2.id == 1) {
                                        b22 = s8dVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar2.id))) {
                                    b22 = s8dVar;
                                    size2 = i4;
                                } else {
                                    if (!fybVar2.pinned) {
                                        if (z8) {
                                            kgfVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        kgfVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = x7f.b;
                                    aff M8 = aff.M(x7f.class);
                                    M8.y = j13;
                                    M8.d = fybVar2.id;
                                    M8.H = fybVar2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = nth.n(fybVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z7fVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = nth.n(fybVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = fybVar2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    b22 = s8dVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        s8d s8dVar2 = b22;
                        if (z8) {
                            kgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !r5fVar5.f(j14) && z7fVar.w) {
                            int i15 = x7f.b;
                            aff M9 = aff.M(x7f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            aff M10 = aff.M(x7f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            aff M11 = aff.M(x7f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && gd2.w(15, O02)) || iif.x(s8dVar2)) {
                                int i16 = x7f.b;
                                aff M12 = aff.M(x7f.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new h7f(this), new h7f(this), wueVar);
        this.y = o7fVar;
        o7fVar.N1(new rjf(this) {
            public final z7f b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                r5f r5fVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                z7f z7fVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        boolean z11 = z7fVar.r;
                        int i5 = z7fVar.e;
                        gg7 w1 = gg7.w1(i5);
                        long j8 = z7fVar.f;
                        long j9 = -j8;
                        iqb O0 = w1.O0(Long.valueOf(j9));
                        s8d b2 = gg7.w1(i5).b2(Long.valueOf(j8));
                        r5f r5fVar2 = gg7.w1(i5).m4;
                        ArrayList m = r5fVar2.m(j9);
                        boolean z12 = z7fVar.n;
                        int i6 = t7f.b;
                        aff M = aff.M(t7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (z7fVar.i0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = m.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                fyb fybVar = (fyb) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (fybVar.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!fybVar.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((aff) c50.g(1, arrayList)).z |= 8;
                                            }
                                            kgfVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        kgfVar.M();
                                        z5 = true;
                                    }
                                    aff M2 = aff.M(t7f.class);
                                    M2.y = j8;
                                    M2.d = fybVar.id;
                                    M2.H = fybVar;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = nth.n(fybVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z7fVar.i0;
                                    if (z12) {
                                        r5fVar = r5fVar2;
                                        j4 = nth.n(fybVar.from_id);
                                    } else {
                                        r5fVar = r5fVar2;
                                        j4 = fybVar.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    r5fVar2 = r5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        r5f r5fVar3 = r5fVar2;
                        if (z5) {
                            kgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !r5fVar3.f(j9) && z7fVar.w) {
                            aff M3 = aff.M(t7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            aff M4 = aff.M(t7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            aff M5 = aff.M(t7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && gd2.w(15, O0)) || iif.x(b2)) {
                                aff M6 = aff.M(t7f.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = z7fVar.f;
                        r5f r5fVar4 = gg7.w1(z7fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = zo6.h(((aff) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        r5fVar4.x(arrayList3, j12);
                        r5fVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kgf kgfVar2 = (kgf) obj2;
                        boolean z14 = z7fVar.n;
                        int i11 = z7fVar.e;
                        gg7 w12 = gg7.w1(i11);
                        long j13 = z7fVar.f;
                        long j14 = -j13;
                        iqb O02 = w12.O0(Long.valueOf(j14));
                        s8d b22 = gg7.w1(i11).b2(Long.valueOf(j13));
                        r5f r5fVar5 = gg7.w1(i11).m4;
                        ArrayList m2 = r5fVar5.m(j14);
                        boolean z15 = z7fVar.r;
                        if (!z15) {
                            int i12 = x7f.b;
                            aff M7 = aff.M(x7f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (z7fVar.i0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = m2.get(i13);
                                i13++;
                                fyb fybVar2 = (fyb) obj4;
                                s8d s8dVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (fybVar2.id == 1) {
                                        b22 = s8dVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar2.id))) {
                                    b22 = s8dVar;
                                    size2 = i4;
                                } else {
                                    if (!fybVar2.pinned) {
                                        if (z8) {
                                            kgfVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        kgfVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = x7f.b;
                                    aff M8 = aff.M(x7f.class);
                                    M8.y = j13;
                                    M8.d = fybVar2.id;
                                    M8.H = fybVar2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = nth.n(fybVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z7fVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = nth.n(fybVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = fybVar2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    b22 = s8dVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        s8d s8dVar2 = b22;
                        if (z8) {
                            kgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !r5fVar5.f(j14) && z7fVar.w) {
                            int i15 = x7f.b;
                            aff M9 = aff.M(x7f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            aff M10 = aff.M(x7f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            aff M11 = aff.M(x7f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && gd2.w(15, O02)) || iif.x(s8dVar2)) {
                                int i16 = x7f.b;
                                aff M12 = aff.M(x7f.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        o7fVar.setWillNotDraw(false);
        o7fVar.j3.r = false;
        o7fVar.getContext();
        wf2 wf2Var = new wf2((ViewGroup) o7fVar, (byte) 8);
        o7fVar.i3 = wf2Var;
        o7fVar.setLayoutManager(wf2Var);
        frameLayout2.addView(o7fVar, g2i.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        o7fVar.l(new p7f(this, (byte) 0));
        if (x) {
            y7f y7fVar = new y7f(i, wueVar, activity);
            this.H = y7fVar;
            if (this.i0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            y7fVar.c(true, false, z2);
            y7fVar.setOnClickListener(new View.OnClickListener(this) {
                public final z7f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.l7f.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(y7fVar, g2i.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.H = null;
        }
        ViewGroup viewGroup = frameLayout;
        q7f q7fVar = new q7f(activity, i, new rjf(this) {
            public final z7f b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                r5f r5fVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                z7f z7fVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        boolean z11 = z7fVar.r;
                        int i5 = z7fVar.e;
                        gg7 w1 = gg7.w1(i5);
                        long j8 = z7fVar.f;
                        long j9 = -j8;
                        iqb O0 = w1.O0(Long.valueOf(j9));
                        s8d b2 = gg7.w1(i5).b2(Long.valueOf(j8));
                        r5f r5fVar2 = gg7.w1(i5).m4;
                        ArrayList m = r5fVar2.m(j9);
                        boolean z12 = z7fVar.n;
                        int i6 = t7f.b;
                        aff M = aff.M(t7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (z7fVar.i0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = m.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                fyb fybVar = (fyb) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (fybVar.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!fybVar.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((aff) c50.g(1, arrayList)).z |= 8;
                                            }
                                            kgfVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        kgfVar.M();
                                        z5 = true;
                                    }
                                    aff M2 = aff.M(t7f.class);
                                    M2.y = j8;
                                    M2.d = fybVar.id;
                                    M2.H = fybVar;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = nth.n(fybVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z7fVar.i0;
                                    if (z12) {
                                        r5fVar = r5fVar2;
                                        j4 = nth.n(fybVar.from_id);
                                    } else {
                                        r5fVar = r5fVar2;
                                        j4 = fybVar.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    r5fVar2 = r5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        r5f r5fVar3 = r5fVar2;
                        if (z5) {
                            kgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !r5fVar3.f(j9) && z7fVar.w) {
                            aff M3 = aff.M(t7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            aff M4 = aff.M(t7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            aff M5 = aff.M(t7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && gd2.w(15, O0)) || iif.x(b2)) {
                                aff M6 = aff.M(t7f.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = z7fVar.f;
                        r5f r5fVar4 = gg7.w1(z7fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = zo6.h(((aff) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        r5fVar4.x(arrayList3, j12);
                        r5fVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kgf kgfVar2 = (kgf) obj2;
                        boolean z14 = z7fVar.n;
                        int i11 = z7fVar.e;
                        gg7 w12 = gg7.w1(i11);
                        long j13 = z7fVar.f;
                        long j14 = -j13;
                        iqb O02 = w12.O0(Long.valueOf(j14));
                        s8d b22 = gg7.w1(i11).b2(Long.valueOf(j13));
                        r5f r5fVar5 = gg7.w1(i11).m4;
                        ArrayList m2 = r5fVar5.m(j14);
                        boolean z15 = z7fVar.r;
                        if (!z15) {
                            int i12 = x7f.b;
                            aff M7 = aff.M(x7f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (z7fVar.i0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = m2.get(i13);
                                i13++;
                                fyb fybVar2 = (fyb) obj4;
                                s8d s8dVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (fybVar2.id == 1) {
                                        b22 = s8dVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar2.id))) {
                                    b22 = s8dVar;
                                    size2 = i4;
                                } else {
                                    if (!fybVar2.pinned) {
                                        if (z8) {
                                            kgfVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        kgfVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = x7f.b;
                                    aff M8 = aff.M(x7f.class);
                                    M8.y = j13;
                                    M8.d = fybVar2.id;
                                    M8.H = fybVar2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = nth.n(fybVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z7fVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = nth.n(fybVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = fybVar2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    b22 = s8dVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        s8d s8dVar2 = b22;
                        if (z8) {
                            kgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !r5fVar5.f(j14) && z7fVar.w) {
                            int i15 = x7f.b;
                            aff M9 = aff.M(x7f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            aff M10 = aff.M(x7f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            aff M11 = aff.M(x7f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && gd2.w(15, O02)) || iif.x(s8dVar2)) {
                                int i16 = x7f.b;
                                aff M12 = aff.M(x7f.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new h7f(this), new h7f(this), wueVar);
        this.N = q7fVar;
        q7fVar.N1(new rjf(this) {
            public final z7f b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                r5f r5fVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                z7f z7fVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        boolean z11 = z7fVar.r;
                        int i5 = z7fVar.e;
                        gg7 w1 = gg7.w1(i5);
                        long j8 = z7fVar.f;
                        long j9 = -j8;
                        iqb O0 = w1.O0(Long.valueOf(j9));
                        s8d b2 = gg7.w1(i5).b2(Long.valueOf(j8));
                        r5f r5fVar2 = gg7.w1(i5).m4;
                        ArrayList m = r5fVar2.m(j9);
                        boolean z12 = z7fVar.n;
                        int i6 = t7f.b;
                        aff M = aff.M(t7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (z7fVar.i0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = m.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                fyb fybVar = (fyb) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (fybVar.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!fybVar.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((aff) c50.g(1, arrayList)).z |= 8;
                                            }
                                            kgfVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        kgfVar.M();
                                        z5 = true;
                                    }
                                    aff M2 = aff.M(t7f.class);
                                    M2.y = j8;
                                    M2.d = fybVar.id;
                                    M2.H = fybVar;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = nth.n(fybVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = z7fVar.i0;
                                    if (z12) {
                                        r5fVar = r5fVar2;
                                        j4 = nth.n(fybVar.from_id);
                                    } else {
                                        r5fVar = r5fVar2;
                                        j4 = fybVar.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    r5fVar2 = r5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        r5f r5fVar3 = r5fVar2;
                        if (z5) {
                            kgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !r5fVar3.f(j9) && z7fVar.w) {
                            aff M3 = aff.M(t7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            aff M4 = aff.M(t7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            aff M5 = aff.M(t7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && gd2.w(15, O0)) || iif.x(b2)) {
                                aff M6 = aff.M(t7f.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = z7fVar.f;
                        r5f r5fVar4 = gg7.w1(z7fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = zo6.h(((aff) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        r5fVar4.x(arrayList3, j12);
                        r5fVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kgf kgfVar2 = (kgf) obj2;
                        boolean z14 = z7fVar.n;
                        int i11 = z7fVar.e;
                        gg7 w12 = gg7.w1(i11);
                        long j13 = z7fVar.f;
                        long j14 = -j13;
                        iqb O02 = w12.O0(Long.valueOf(j14));
                        s8d b22 = gg7.w1(i11).b2(Long.valueOf(j13));
                        r5f r5fVar5 = gg7.w1(i11).m4;
                        ArrayList m2 = r5fVar5.m(j14);
                        boolean z15 = z7fVar.r;
                        if (!z15) {
                            int i12 = x7f.b;
                            aff M7 = aff.M(x7f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (z7fVar.i0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = m2.get(i13);
                                i13++;
                                fyb fybVar2 = (fyb) obj4;
                                s8d s8dVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (fybVar2.id == 1) {
                                        b22 = s8dVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (z7fVar.o0.contains(Integer.valueOf(fybVar2.id))) {
                                    b22 = s8dVar;
                                    size2 = i4;
                                } else {
                                    if (!fybVar2.pinned) {
                                        if (z8) {
                                            kgfVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        kgfVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = x7f.b;
                                    aff M8 = aff.M(x7f.class);
                                    M8.y = j13;
                                    M8.d = fybVar2.id;
                                    M8.H = fybVar2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = nth.n(fybVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = z7fVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = nth.n(fybVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = fybVar2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    b22 = s8dVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        s8d s8dVar2 = b22;
                        if (z8) {
                            kgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !r5fVar5.f(j14) && z7fVar.w) {
                            int i15 = x7f.b;
                            aff M9 = aff.M(x7f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            aff M10 = aff.M(x7f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            aff M11 = aff.M(x7f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && gd2.w(15, O02)) || iif.x(s8dVar2)) {
                                int i16 = x7f.b;
                                aff M12 = aff.M(x7f.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        q7fVar.j3.r = false;
        q7fVar.setClipToPadding(false);
        q7fVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(q7fVar, g2i.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        q7fVar.l(new p7f(this, (byte) 1));
        ImageView g = g(activity, 2131231897, new View.OnClickListener(this) {
            public final z7f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.l7f.onClick(android.view.View):void");
            }
        });
        this.K = g;
        ImageView g2 = g(activity, 2131231897, new View.OnClickListener(this) {
            public final z7f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.l7f.onClick(android.view.View):void");
            }
        });
        this.L = g2;
        frameLayout2.addView(g, g2i.e(44, 36, 51));
        viewGroup.addView(g2, g2i.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final z7f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.l7f.onClick(android.view.View):void");
            }
        });
        this.I = g3;
        ImageView g4 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final z7f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.l7f.onClick(android.view.View):void");
            }
        });
        this.J = g4;
        frameLayout2.addView(g3, g2i.e(44, 36, 51));
        viewGroup.addView(g4, g2i.e(64, 48, 51));
        gg7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = gg7.w1(i).d4;
        if (z && zo6.y("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z3 = (z && zo6.y("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
        this.W = z3;
        if (z3) {
            i2 = 2131231899;
        } else {
            i2 = 2131231896;
        }
        g2.setImageResource(i2);
        o(false);
        if (!this.W) {
            i3 = 2131231897;
        } else {
            i3 = 2131231899;
        }
        g.setImageResource(i3);
        d(false);
        e();
        m();
        n();
    }

    public static ImageView g(Activity activity, int i, View.OnClickListener onClickListener) {
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(i);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setOnClickListener(onClickListener);
        u8i.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = 0;
        int i2 = ws7.z5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            ws7.f(i3).b(this, i2);
            ws7.f(i3).b(this, 2);
            r5f r5fVar = gg7.w1(i3).m4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = r5fVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            r5fVar.z(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = gg7.w1(i3).m4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        ws7.f(i3).n(this, i2);
        ws7.f(i3).n(this, 2);
    }

    @Override
    public final void G0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(2131231897);
            this.L.setImageResource(2131231896);
            SharedPreferences.Editor edit = gg7.w1(this.e).d4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        m();
    }

    public final void a(boolean z) {
        float f;
        if (this.a0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.c0) {
                this.g0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.W = !this.W;
        }
        this.a0 = z;
        this.c0 = true;
        float f2 = this.b0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new fbb(this, (byte) 16));
        this.h0.addListener(new gka(this, z, (byte) 7));
        this.h0.setInterpolator(jb2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t6));
    }

    public final void b() {
        int i = ave.t6;
        wue wueVar = this.h;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.xi, wueVar);
        int f = en2.f(1.0f - this.b0, u0, u02);
        int f2 = en2.f(this.b0, u0, u02);
        boolean z = this.d0;
        this.d0 = true;
        ImageView imageView = this.K;
        if (imageView != null && (!z || f != this.e0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.e0 = f;
        ImageView imageView2 = this.L;
        if (imageView2 != null && (!z || f2 != this.f0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.f0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.M;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.T + this.U);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        boolean z2;
        ArrayList m = gg7.w1(this.e).m4.m(-this.f);
        if (m != null && !m.isEmpty() && !this.n0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = gg7.A5;
            if ((intValue & 512) > 0) {
                gg7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + pm.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + pm.M(50.0f)));
            this.S.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.M) {
            canvas.clipPath(this.R.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.S.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        int i;
        int i2;
        int i3;
        zn0 zn0Var = this.Q;
        float f = zn0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(pm.V1(0.4f, 1.0f, f));
        imageView.setScaleY(pm.V1(0.4f, 1.0f, f));
        int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        int i5 = 8;
        if (i4 > 0) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(pm.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(pm.V1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - zn0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(pm.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(pm.V1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(pm.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(pm.V1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float V1 = pm.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        if ((1.0f - this.b.e) * (1.0f - this.b0) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - pm.M(50.0f)) - this.T) + pm.Y1(h(v7f.c), pm.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.U + pm.Y1(h(v7f.a), -pm.M(43.0f), 0));
    }

    public v7f getCurrentTabsPosition() {
        if (this.a0) {
            return v7f.b;
        }
        if (this.W) {
            return v7f.c;
        }
        return v7f.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(v7f v7fVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (v7fVar == v7f.b) {
            return this.b0 * f;
        }
        if ((v7fVar == v7f.a && !this.W) || (v7fVar == v7f.c && this.W)) {
            return (1.0f - this.b0) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.b0 > 0.5f) {
            int i = 0;
            while (true) {
                q7f q7fVar = this.N;
                if (i >= q7fVar.getChildCount()) {
                    break;
                }
                aff G = q7fVar.j3.G(RecyclerView.U(q7fVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                o7f o7fVar = this.y;
                if (i2 >= o7fVar.getChildCount()) {
                    break;
                }
                aff G2 = o7fVar.j3.G(RecyclerView.U(o7fVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        r5f r5fVar = gg7.w1(this.e).m4;
        long j = this.f;
        if (!r5fVar.f(-j)) {
            r5fVar.p(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            rjf rjfVar = this.m0;
            if (rjfVar != null) {
                rjfVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        rjf rjfVar2 = this.k0;
        if (rjfVar2 != null) {
            rjfVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final fyb fybVar, View view, boolean z) {
        iqb iqbVar;
        s8d s8dVar;
        int i;
        int i2;
        wu1 wu1Var;
        iqb iqbVar2;
        final z7f z7fVar;
        z7f z7fVar2;
        fyb fybVar2;
        ?? r15;
        String M0;
        int i3;
        final z7f z7fVar3;
        final wx5 wx5Var;
        String M02;
        int i4;
        int i5 = this.e;
        final gg7 w1 = gg7.w1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            iqbVar = w1.O0(Long.valueOf(-j));
        } else {
            iqbVar = null;
        }
        if (i6 > 0) {
            s8dVar = w1.b2(Long.valueOf(j));
        } else {
            s8dVar = null;
        }
        wu1 wu1Var2 = this.s;
        final wx5 L = wx5.L(wu1Var2, view);
        if (gd2.p0(iqbVar)) {
            long n = nth.n(fybVar.from_id);
            if (n == 0 || !gd2.A(i5, iqbVar, 24)) {
                return false;
            }
            iqb iqbVar3 = iqbVar;
            wx5Var = L;
            wx5Var.b(2131232107, rf6.M0(2131752012, null), new a69(this, wx5Var, n, iqbVar3, (byte) 17), false);
            long j2 = iqbVar3.id;
            if (gd2.p0(iqbVar3) && gd2.A(i5, iqbVar3, 24)) {
                long j3 = iqbVar3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            iqb O0 = gg7.w1(i5).O0(Long.valueOf(j2));
            s8d b2 = gg7.w1(i5).b2(Long.valueOf(n));
            if (b2 != null && gd2.w(2, O0)) {
                wx5Var.b(2131232343, rf6.M0(2131753680, null), null, false);
                c8 B = wx5Var.B();
                B.setVisibility(8);
                gg7 w12 = gg7.w1(i5);
                ew5 ew5Var = new ew5(this, B, wx5Var, j2, b2, O0, (byte) 3);
                wx5Var = wx5Var;
                w12.M0(O0, b2, ew5Var);
            }
            z7fVar3 = this;
            r15 = 1;
        } else {
            iqb iqbVar4 = iqbVar;
            if (!gd2.y(15, iqbVar4) && !iif.x(s8dVar)) {
                z7fVar = this;
                wu1Var = wu1Var2;
                iqbVar2 = iqbVar4;
            } else {
                if (fybVar.pinned) {
                    i = 2131232428;
                    i2 = 2131751375;
                } else {
                    i = 2131232308;
                    i2 = 2131751376;
                }
                int i7 = i;
                wu1Var = wu1Var2;
                iqbVar2 = iqbVar4;
                z7fVar = this;
                L.b(i7, rf6.M0(i2, null), new Runnable(z7fVar) {
                    public final z7f b;

                    {
                        this.b = z7fVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = L;
                        z7f z7fVar4 = this.b;
                        switch (b) {
                            case 0:
                                wx5Var2.v();
                                w1.m4.u(-z7fVar4.f, fybVar3.id, !fybVar3.pinned, z7fVar4.s);
                                return;
                            default:
                                wx5Var2.v();
                                long j4 = z7fVar4.f;
                                gg7 gg7Var = w1;
                                gg7Var.z3(j4, fybVar3.id);
                                long j5 = z7fVar4.f;
                                int i9 = fybVar3.top_message;
                                fac facVar = fybVar3.topMessage;
                                if (facVar != null) {
                                    i8 = facVar.date;
                                } else {
                                    i8 = 0;
                                }
                                gg7Var.u3(j5, i9, 0, i8, false, fybVar3.id, 0, true, 0);
                                wi7.c0(z7fVar4.e).l2(fybVar3.top_message, 0, -j4, fybVar3.id);
                                return;
                        }
                    }
                }, false);
                if (fybVar.pinned && !z) {
                    L.b(2131232813, rf6.M0(2131750628, null), new i7f(z7fVar, (byte) 1), false);
                }
            }
            if (gd2.y(15, iqbVar2) || iif.x(s8dVar)) {
                L.b(2131232523, rf6.M0(2131751139, null), new Runnable(z7fVar) {
                    public final z7f b;

                    {
                        this.b = z7fVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        z7f z7fVar4 = this.b;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = L;
                        switch (b) {
                            case 0:
                                wx5Var2.v();
                                z7fVar4.s.presentFragment(y4f.m0(-z7fVar4.f, fybVar3.id));
                                return;
                            case 1:
                                wx5Var2.v();
                                gg7.w1(z7fVar4.e).m4.A(fybVar3.id, -z7fVar4.f, !fybVar3.closed);
                                return;
                            default:
                                wx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(fybVar3.id));
                                ud udVar = new ud((byte) 10);
                                z7f z7fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z7fVar5.getContext());
                                String J0 = rf6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = z7fVar5.i0;
                                if (hashSet.size() == 1) {
                                    bfVar.X = rf6.a0(null, null, 2131751421, gg7.w1(z7fVar5.e).m4.g(-z7fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    bfVar.X = rf6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new jp1(z7fVar5, arrayList, j4, hashSet, udVar));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), new une((byte) 28));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (fybVar.unread_count != 0) {
                String M03 = rf6.M0(2131748287, null);
                Runnable runnable = new Runnable(z7fVar) {
                    public final z7f b;

                    {
                        this.b = z7fVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = L;
                        z7f z7fVar4 = this.b;
                        switch (b) {
                            case 0:
                                wx5Var2.v();
                                w1.m4.u(-z7fVar4.f, fybVar3.id, !fybVar3.pinned, z7fVar4.s);
                                return;
                            default:
                                wx5Var2.v();
                                long j4 = z7fVar4.f;
                                gg7 gg7Var = w1;
                                gg7Var.z3(j4, fybVar3.id);
                                long j5 = z7fVar4.f;
                                int i9 = fybVar3.top_message;
                                fac facVar = fybVar3.topMessage;
                                if (facVar != null) {
                                    i8 = facVar.date;
                                } else {
                                    i8 = 0;
                                }
                                gg7Var.u3(j5, i9, 0, i8, false, fybVar3.id, 0, true, 0);
                                wi7.c0(z7fVar4.e).l2(fybVar3.top_message, 0, -j4, fybVar3.id);
                                return;
                        }
                    }
                };
                z7fVar2 = z7fVar;
                fybVar2 = fybVar;
                L.b(2131232230, M03, runnable, false);
            } else {
                z7fVar2 = z7fVar;
                fybVar2 = fybVar;
            }
            long j4 = fybVar2.id;
            int currentAccount = wu1Var.getCurrentAccount();
            wue resourceProvider = wu1Var.getResourceProvider();
            long j5 = z7fVar2.f;
            rc2 rc2Var = new rc2(L, currentAccount, j5, j4, wu1Var, resourceProvider);
            wx5 M = L.M();
            M.b(2131232072, rf6.M0(2131753710, null), new po1(L, (byte) 0), false);
            wu1 wu1Var3 = wu1Var;
            M.b(2131232418, rf6.M0(2131744767, null), new pd7(L, currentAccount, j5, j4, M, wu1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232273, rf6.M0(2131747909, null), new jt6(L, resourceProvider, currentAccount, rc2Var, (byte) 16), false);
            M.b(2131232121, rf6.M0(2131747449, null), new ky4(L, j5, j4, wu1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new sc2(L, currentAccount, j5, j4, wu1Var3, resourceProvider), false);
            new tc2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(z7fVar2.f, fybVar2.id, null)) {
                M0 = rf6.M0(2131743262, null);
                i3 = 2131232427;
            } else {
                M0 = rf6.M0(2131747915, null);
                i3 = 2131232271;
            }
            iqb iqbVar5 = iqbVar2;
            int i8 = i3;
            z7fVar3 = this;
            wx5Var = L;
            wx5Var.b(i8, M0, new iza(z7fVar3, w1, fybVar, L, M, (byte) 10), false);
            if (gd2.i(i5, iqbVar5, fybVar) && !iif.w(s8dVar)) {
                if (fybVar.closed) {
                    M02 = rf6.M0(2131745612, null);
                    i4 = 2131232421;
                } else {
                    M02 = rf6.M0(2131751962, null);
                    i4 = 2131232419;
                }
                wx5Var.b(i4, M02, new Runnable(z7fVar3) {
                    public final z7f b;

                    {
                        this.b = z7fVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        z7f z7fVar4 = this.b;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = wx5Var;
                        switch (b) {
                            case 0:
                                wx5Var2.v();
                                z7fVar4.s.presentFragment(y4f.m0(-z7fVar4.f, fybVar3.id));
                                return;
                            case 1:
                                wx5Var2.v();
                                gg7.w1(z7fVar4.e).m4.A(fybVar3.id, -z7fVar4.f, !fybVar3.closed);
                                return;
                            default:
                                wx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(fybVar3.id));
                                ud udVar = new ud((byte) 10);
                                z7f z7fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z7fVar5.getContext());
                                String J0 = rf6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = z7fVar5.i0;
                                if (hashSet.size() == 1) {
                                    bfVar.X = rf6.a0(null, null, 2131751421, gg7.w1(z7fVar5.e).m4.g(-z7fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    bfVar.X = rf6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new jp1(z7fVar5, arrayList, j42, hashSet, udVar));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), new une((byte) 28));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (gd2.e(i5, iqbVar5, fybVar)) {
                wx5Var.b(2131232123, rf6.J0(1, "DeleteTopics"), new Runnable(z7fVar3) {
                    public final z7f b;

                    {
                        this.b = z7fVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        z7f z7fVar4 = this.b;
                        fyb fybVar3 = fybVar;
                        wx5 wx5Var2 = wx5Var;
                        switch (b) {
                            case 0:
                                wx5Var2.v();
                                z7fVar4.s.presentFragment(y4f.m0(-z7fVar4.f, fybVar3.id));
                                return;
                            case 1:
                                wx5Var2.v();
                                gg7.w1(z7fVar4.e).m4.A(fybVar3.id, -z7fVar4.f, !fybVar3.closed);
                                return;
                            default:
                                wx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(fybVar3.id));
                                ud udVar = new ud((byte) 10);
                                z7f z7fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z7fVar5.getContext());
                                String J0 = rf6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = z7fVar5.i0;
                                if (hashSet.size() == 1) {
                                    bfVar.X = rf6.a0(null, null, 2131751421, gg7.w1(z7fVar5.e).m4.g(-z7fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    bfVar.X = rf6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new jp1(z7fVar5, arrayList, j42, hashSet, udVar));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), new une((byte) 28));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof u7f;
        wue wueVar = z7fVar3.h;
        if (z2) {
            al3 al3Var = new al3((byte) 3);
            Paint paint = new Paint((int) r15);
            al3Var.b = paint;
            al3Var.c = new RectF();
            paint.setColor(ave.u0(ave.A8, wueVar));
            wx5Var.Z(al3Var);
            wx5Var.d0(pm.M(16.0f), 0.0f);
        } else if (z) {
            wx5Var.Z(ave.Z(pm.M(16.0f), ave.u0(ave.X5, wueVar)));
            wx5Var.Y(5);
        } else {
            int M2 = pm.M(5.0f);
            int M3 = pm.M(5.0f);
            int u0 = ave.u0(ave.X5, wueVar);
            float f = M2;
            float f2 = M3;
            float[] fArr = new float[8];
            fArr[0] = 0.0f;
            fArr[r15] = 0.0f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(u0);
            wx5Var.Z(shapeDrawable);
        }
        wx5Var.c0();
        return r15;
    }

    public final void m() {
        tp1 tp1Var = this.V;
        if (tp1Var != null) {
            tp1Var.run();
        }
        f();
        float h = h(v7f.b);
        int i = 0;
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(pm.Y1(h, -pm.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = ave.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        wue wueVar = this.h;
        bwe.s(imageView, i2, wueVar, mode);
        bwe.s(this.J, i2, wueVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        o7f o7fVar = this.y;
        boolean canScrollHorizontally = o7fVar.canScrollHorizontally(-1);
        o7fVar.j3.O(true);
        if (!canScrollHorizontally) {
            o7fVar.B0(0);
        }
        q7f q7fVar = this.N;
        boolean canScrollVertically = q7fVar.canScrollVertically(-1);
        q7fVar.j3.O(true);
        if (!canScrollVertically) {
            q7fVar.B0(0);
        }
        pm.h3(new i7f(this, (byte) 0));
    }

    public final void o(boolean z) {
        boolean z2;
        if (this.c && !this.d) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.b.a(z2, z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
    }

    public void setAllTopicsHidden(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        boolean z;
        this.i0 = j;
        o7f o7fVar = this.y;
        o7fVar.j3.O(true);
        o7fVar.invalidate();
        this.N.j3.O(true);
        y7f y7fVar = this.H;
        if (y7fVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            y7fVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(rjf rjfVar) {
        this.m0 = rjfVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(rjf rjfVar) {
        this.k0 = rjfVar;
    }

    public void setSideMenuBackgroundDrawable(cn0 cn0Var) {
        this.R = cn0Var;
        cn0Var.s(pm.M(16.0f));
        this.R.r(pm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.T = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.U = f;
        this.M.setTranslationY(f);
        f();
        c();
        invalidate();
    }

    public void setTabsEnabled(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        if (!z) {
            a(false);
        }
        o(true);
    }

    public void setTopMenuBackgroundDrawable(cn0 cn0Var) {
        this.S = cn0Var;
        cn0Var.s(pm.M(18.0f));
        this.S.r(pm.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
