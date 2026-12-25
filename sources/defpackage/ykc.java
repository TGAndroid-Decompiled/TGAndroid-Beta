package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ykc extends FrameLayout implements r28, fg4, w6c {
    public final xkc H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final okc N;
    public long O;
    public long P;
    public final ep0 Q;
    public ho0 R;
    public ho0 S;
    public float T;
    public float U;
    public zr1 V;
    public boolean W;
    public final ep0 a;
    public boolean a0;
    public final ep0 b;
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
    public final z6c h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public vwc k0;
    public Runnable l0;
    public vwc m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final wx1 s;
    public final boolean w;
    public final FrameLayout x;
    public final mkc y;

    public ykc(Activity activity, wx1 wx1Var, int i, long j, boolean z, z6c z6cVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 380L, true);
        this.b = new ep0(1, this, k93Var, 380L, false);
        this.Q = new ep0(0, new fkc(this), k93Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = wx1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = z6cVar;
        long j2 = -j;
        this.n = fh2.p0(cq7.w1(i).O0(Long.valueOf(j2)));
        boolean x = lvc.x(cq7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        this.w = !jz6.x("topics_end_reached_", j2, yuc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, eff.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.M = frameLayout3;
        addView(frameLayout3, eff.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        mkc mkcVar = new mkc(this, activity, i, new vwc(this) {
            public final ykc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                gic gicVar;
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
                ykc ykcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jtc jtcVar = (jtc) obj2;
                        boolean z11 = ykcVar.r;
                        int i5 = ykcVar.e;
                        cq7 w1 = cq7.w1(i5);
                        long j8 = ykcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(j8));
                        gic gicVar2 = cq7.w1(i5).m4;
                        ArrayList m = gicVar2.m(j9);
                        boolean z12 = ykcVar.n;
                        int i6 = skc.b;
                        yrc M = yrc.M(skc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (ykcVar.i0 == 0) {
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
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((yrc) y50.g(1, arrayList)).z |= 8;
                                            }
                                            jtcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        jtcVar.M();
                                        z5 = true;
                                    }
                                    yrc M2 = yrc.M(skc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = im3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ykcVar.i0;
                                    if (z12) {
                                        gicVar = gicVar2;
                                        j4 = im3.n(tL_forumTopic.from_id);
                                    } else {
                                        gicVar = gicVar2;
                                        j4 = tL_forumTopic.id;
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
                                    gicVar2 = gicVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        gic gicVar3 = gicVar2;
                        if (z5) {
                            jtcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !gicVar3.f(j9) && ykcVar.w) {
                            yrc M3 = yrc.M(skc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            yrc M4 = yrc.M(skc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            yrc M5 = yrc.M(skc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && fh2.w(15, O0)) || lvc.x(b2)) {
                                yrc M6 = yrc.M(skc.class);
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
                        long j11 = ykcVar.f;
                        gic gicVar4 = cq7.w1(ykcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = jz6.f(((yrc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        gicVar4.x(arrayList3, j12);
                        gicVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jtc jtcVar2 = (jtc) obj2;
                        boolean z14 = ykcVar.n;
                        int i11 = ykcVar.e;
                        cq7 w12 = cq7.w1(i11);
                        long j13 = ykcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b22 = cq7.w1(i11).b2(Long.valueOf(j13));
                        gic gicVar5 = cq7.w1(i11).m4;
                        ArrayList m2 = gicVar5.m(j14);
                        boolean z15 = ykcVar.r;
                        if (!z15) {
                            int i12 = wkc.b;
                            yrc M7 = yrc.M(wkc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (ykcVar.i0 == 0) {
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
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            jtcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        jtcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = wkc.b;
                                    yrc M8 = yrc.M(wkc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = im3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ykcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = im3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    b22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = b22;
                        if (z8) {
                            jtcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !gicVar5.f(j14) && ykcVar.w) {
                            int i15 = wkc.b;
                            yrc M9 = yrc.M(wkc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            yrc M10 = yrc.M(wkc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            yrc M11 = yrc.M(wkc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && fh2.w(15, O02)) || lvc.x(user2)) {
                                int i16 = wkc.b;
                                yrc M12 = yrc.M(wkc.class);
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
        }, new fkc(this), new fkc(this), z6cVar);
        this.y = mkcVar;
        mkcVar.N1(new vwc(this) {
            public final ykc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                gic gicVar;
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
                ykc ykcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jtc jtcVar = (jtc) obj2;
                        boolean z11 = ykcVar.r;
                        int i5 = ykcVar.e;
                        cq7 w1 = cq7.w1(i5);
                        long j8 = ykcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(j8));
                        gic gicVar2 = cq7.w1(i5).m4;
                        ArrayList m = gicVar2.m(j9);
                        boolean z12 = ykcVar.n;
                        int i6 = skc.b;
                        yrc M = yrc.M(skc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (ykcVar.i0 == 0) {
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
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((yrc) y50.g(1, arrayList)).z |= 8;
                                            }
                                            jtcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        jtcVar.M();
                                        z5 = true;
                                    }
                                    yrc M2 = yrc.M(skc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = im3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ykcVar.i0;
                                    if (z12) {
                                        gicVar = gicVar2;
                                        j4 = im3.n(tL_forumTopic.from_id);
                                    } else {
                                        gicVar = gicVar2;
                                        j4 = tL_forumTopic.id;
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
                                    gicVar2 = gicVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        gic gicVar3 = gicVar2;
                        if (z5) {
                            jtcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !gicVar3.f(j9) && ykcVar.w) {
                            yrc M3 = yrc.M(skc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            yrc M4 = yrc.M(skc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            yrc M5 = yrc.M(skc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && fh2.w(15, O0)) || lvc.x(b2)) {
                                yrc M6 = yrc.M(skc.class);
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
                        long j11 = ykcVar.f;
                        gic gicVar4 = cq7.w1(ykcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = jz6.f(((yrc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        gicVar4.x(arrayList3, j12);
                        gicVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jtc jtcVar2 = (jtc) obj2;
                        boolean z14 = ykcVar.n;
                        int i11 = ykcVar.e;
                        cq7 w12 = cq7.w1(i11);
                        long j13 = ykcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b22 = cq7.w1(i11).b2(Long.valueOf(j13));
                        gic gicVar5 = cq7.w1(i11).m4;
                        ArrayList m2 = gicVar5.m(j14);
                        boolean z15 = ykcVar.r;
                        if (!z15) {
                            int i12 = wkc.b;
                            yrc M7 = yrc.M(wkc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (ykcVar.i0 == 0) {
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
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            jtcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        jtcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = wkc.b;
                                    yrc M8 = yrc.M(wkc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = im3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ykcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = im3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    b22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = b22;
                        if (z8) {
                            jtcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !gicVar5.f(j14) && ykcVar.w) {
                            int i15 = wkc.b;
                            yrc M9 = yrc.M(wkc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            yrc M10 = yrc.M(wkc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            yrc M11 = yrc.M(wkc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && fh2.w(15, O02)) || lvc.x(user2)) {
                                int i16 = wkc.b;
                                yrc M12 = yrc.M(wkc.class);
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
        mkcVar.setWillNotDraw(false);
        mkcVar.j3.r = false;
        mkcVar.getContext();
        bk2 bk2Var = new bk2((ViewGroup) mkcVar, (byte) 8);
        mkcVar.i3 = bk2Var;
        mkcVar.setLayoutManager(bk2Var);
        frameLayout2.addView(mkcVar, eff.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        mkcVar.l(new nkc(this, (byte) 0));
        if (x) {
            xkc xkcVar = new xkc(i, z6cVar, activity);
            this.H = xkcVar;
            if (this.i0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            xkcVar.c(true, false, z2);
            xkcVar.setOnClickListener(new View.OnClickListener(this) {
                public final ykc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.jkc.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(xkcVar, eff.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.H = null;
        }
        ViewGroup viewGroup = frameLayout;
        okc okcVar = new okc(activity, i, new vwc(this) {
            public final ykc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                gic gicVar;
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
                ykc ykcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jtc jtcVar = (jtc) obj2;
                        boolean z11 = ykcVar.r;
                        int i5 = ykcVar.e;
                        cq7 w1 = cq7.w1(i5);
                        long j8 = ykcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(j8));
                        gic gicVar2 = cq7.w1(i5).m4;
                        ArrayList m = gicVar2.m(j9);
                        boolean z12 = ykcVar.n;
                        int i6 = skc.b;
                        yrc M = yrc.M(skc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (ykcVar.i0 == 0) {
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
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((yrc) y50.g(1, arrayList)).z |= 8;
                                            }
                                            jtcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        jtcVar.M();
                                        z5 = true;
                                    }
                                    yrc M2 = yrc.M(skc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = im3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ykcVar.i0;
                                    if (z12) {
                                        gicVar = gicVar2;
                                        j4 = im3.n(tL_forumTopic.from_id);
                                    } else {
                                        gicVar = gicVar2;
                                        j4 = tL_forumTopic.id;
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
                                    gicVar2 = gicVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        gic gicVar3 = gicVar2;
                        if (z5) {
                            jtcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !gicVar3.f(j9) && ykcVar.w) {
                            yrc M3 = yrc.M(skc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            yrc M4 = yrc.M(skc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            yrc M5 = yrc.M(skc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && fh2.w(15, O0)) || lvc.x(b2)) {
                                yrc M6 = yrc.M(skc.class);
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
                        long j11 = ykcVar.f;
                        gic gicVar4 = cq7.w1(ykcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = jz6.f(((yrc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        gicVar4.x(arrayList3, j12);
                        gicVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jtc jtcVar2 = (jtc) obj2;
                        boolean z14 = ykcVar.n;
                        int i11 = ykcVar.e;
                        cq7 w12 = cq7.w1(i11);
                        long j13 = ykcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b22 = cq7.w1(i11).b2(Long.valueOf(j13));
                        gic gicVar5 = cq7.w1(i11).m4;
                        ArrayList m2 = gicVar5.m(j14);
                        boolean z15 = ykcVar.r;
                        if (!z15) {
                            int i12 = wkc.b;
                            yrc M7 = yrc.M(wkc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (ykcVar.i0 == 0) {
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
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            jtcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        jtcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = wkc.b;
                                    yrc M8 = yrc.M(wkc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = im3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ykcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = im3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    b22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = b22;
                        if (z8) {
                            jtcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !gicVar5.f(j14) && ykcVar.w) {
                            int i15 = wkc.b;
                            yrc M9 = yrc.M(wkc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            yrc M10 = yrc.M(wkc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            yrc M11 = yrc.M(wkc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && fh2.w(15, O02)) || lvc.x(user2)) {
                                int i16 = wkc.b;
                                yrc M12 = yrc.M(wkc.class);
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
        }, new fkc(this), new fkc(this), z6cVar);
        this.N = okcVar;
        okcVar.N1(new vwc(this) {
            public final ykc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                gic gicVar;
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
                ykc ykcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jtc jtcVar = (jtc) obj2;
                        boolean z11 = ykcVar.r;
                        int i5 = ykcVar.e;
                        cq7 w1 = cq7.w1(i5);
                        long j8 = ykcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(j8));
                        gic gicVar2 = cq7.w1(i5).m4;
                        ArrayList m = gicVar2.m(j9);
                        boolean z12 = ykcVar.n;
                        int i6 = skc.b;
                        yrc M = yrc.M(skc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (ykcVar.i0 == 0) {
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
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((yrc) y50.g(1, arrayList)).z |= 8;
                                            }
                                            jtcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        jtcVar.M();
                                        z5 = true;
                                    }
                                    yrc M2 = yrc.M(skc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = im3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ykcVar.i0;
                                    if (z12) {
                                        gicVar = gicVar2;
                                        j4 = im3.n(tL_forumTopic.from_id);
                                    } else {
                                        gicVar = gicVar2;
                                        j4 = tL_forumTopic.id;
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
                                    gicVar2 = gicVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        gic gicVar3 = gicVar2;
                        if (z5) {
                            jtcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !gicVar3.f(j9) && ykcVar.w) {
                            yrc M3 = yrc.M(skc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            yrc M4 = yrc.M(skc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            yrc M5 = yrc.M(skc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && fh2.w(15, O0)) || lvc.x(b2)) {
                                yrc M6 = yrc.M(skc.class);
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
                        long j11 = ykcVar.f;
                        gic gicVar4 = cq7.w1(ykcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = jz6.f(((yrc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        gicVar4.x(arrayList3, j12);
                        gicVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jtc jtcVar2 = (jtc) obj2;
                        boolean z14 = ykcVar.n;
                        int i11 = ykcVar.e;
                        cq7 w12 = cq7.w1(i11);
                        long j13 = ykcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b22 = cq7.w1(i11).b2(Long.valueOf(j13));
                        gic gicVar5 = cq7.w1(i11).m4;
                        ArrayList m2 = gicVar5.m(j14);
                        boolean z15 = ykcVar.r;
                        if (!z15) {
                            int i12 = wkc.b;
                            yrc M7 = yrc.M(wkc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (ykcVar.i0 == 0) {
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
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (ykcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            jtcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        jtcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = wkc.b;
                                    yrc M8 = yrc.M(wkc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = im3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ykcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = im3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    b22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = b22;
                        if (z8) {
                            jtcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !gicVar5.f(j14) && ykcVar.w) {
                            int i15 = wkc.b;
                            yrc M9 = yrc.M(wkc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            yrc M10 = yrc.M(wkc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            yrc M11 = yrc.M(wkc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && fh2.w(15, O02)) || lvc.x(user2)) {
                                int i16 = wkc.b;
                                yrc M12 = yrc.M(wkc.class);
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
        okcVar.j3.r = false;
        okcVar.setClipToPadding(false);
        okcVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(okcVar, eff.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        okcVar.l(new nkc(this, (byte) 1));
        ImageView g = g(activity, 2131231897, new View.OnClickListener(this) {
            public final ykc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jkc.onClick(android.view.View):void");
            }
        });
        this.K = g;
        ImageView g2 = g(activity, 2131231897, new View.OnClickListener(this) {
            public final ykc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jkc.onClick(android.view.View):void");
            }
        });
        this.L = g2;
        frameLayout2.addView(g, eff.e(44, 36, 51));
        viewGroup.addView(g2, eff.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final ykc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jkc.onClick(android.view.View):void");
            }
        });
        this.I = g3;
        ImageView g4 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final ykc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jkc.onClick(android.view.View):void");
            }
        });
        this.J = g4;
        frameLayout2.addView(g3, eff.e(44, 36, 51));
        viewGroup.addView(g4, eff.e(64, 48, 51));
        cq7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = cq7.w1(i).d4;
        if (z && jz6.x("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z3 = (z && jz6.x("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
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
        slf.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = 0;
        int i2 = v28.z5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            v28.f(i3).b(this, i2);
            v28.f(i3).b(this, 2);
            gic gicVar = cq7.w1(i3).m4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = gicVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            gicVar.z(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = cq7.w1(i3).m4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        v28.f(i3).n(this, i2);
        v28.f(i3).n(this, 2);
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
        ofFloat.addUpdateListener(new grb(this, (byte) 16));
        this.h0.addListener(new kta((byte) 8, this, z));
        this.h0.setInterpolator(ff2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t6));
    }

    public final void b() {
        int i = d7c.t6;
        z6c z6cVar = this.h;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.xi, z6cVar);
        int f = mr2.f(1.0f - this.b0, u0, u02);
        int f2 = mr2.f(this.b0, u0, u02);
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
        ArrayList m = cq7.w1(this.e).m4.m(-this.f);
        if (m != null && !m.isEmpty() && !this.n0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = cq7.A5;
            if ((intValue & 512) > 0) {
                cq7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + cn.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + cn.M(50.0f)));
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
        ep0 ep0Var = this.Q;
        float f = ep0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(cn.V1(0.4f, 1.0f, f));
        imageView.setScaleY(cn.V1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(cn.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(cn.V1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - ep0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(cn.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(cn.V1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(cn.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(cn.V1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float V1 = cn.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        if ((1.0f - this.b.e) * (1.0f - this.b0) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - cn.M(50.0f)) - this.T) + cn.Y1(h(ukc.c), cn.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.U + cn.Y1(h(ukc.a), -cn.M(43.0f), 0));
    }

    public ukc getCurrentTabsPosition() {
        if (this.a0) {
            return ukc.b;
        }
        if (this.W) {
            return ukc.c;
        }
        return ukc.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(ukc ukcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (ukcVar == ukc.b) {
            return this.b0 * f;
        }
        if ((ukcVar == ukc.a && !this.W) || (ukcVar == ukc.c && this.W)) {
            return (1.0f - this.b0) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.b0 > 0.5f) {
            int i = 0;
            while (true) {
                okc okcVar = this.N;
                if (i >= okcVar.getChildCount()) {
                    break;
                }
                yrc G = okcVar.j3.G(RecyclerView.U(okcVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                mkc mkcVar = this.y;
                if (i2 >= mkcVar.getChildCount()) {
                    break;
                }
                yrc G2 = mkcVar.j3.G(RecyclerView.U(mkcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        gic gicVar = cq7.w1(this.e).m4;
        long j = this.f;
        if (!gicVar.f(-j)) {
            gicVar.p(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            vwc vwcVar = this.m0;
            if (vwcVar != null) {
                vwcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        vwc vwcVar2 = this.k0;
        if (vwcVar2 != null) {
            vwcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        wx1 wx1Var;
        TLRPC.Chat chat2;
        final ykc ykcVar;
        ykc ykcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final ykc ykcVar3;
        String M02;
        int i4;
        d76 d76Var;
        int i5 = this.e;
        final cq7 w1 = cq7.w1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            chat = w1.O0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i6 > 0) {
            user = w1.b2(Long.valueOf(j));
        } else {
            user = null;
        }
        wx1 wx1Var2 = this.s;
        final d76 L = d76.L(wx1Var2, view);
        if (fh2.p0(chat)) {
            long n = im3.n(tL_forumTopic.from_id);
            if (n == 0 || !fh2.A(i5, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat3 = chat;
            d76 d76Var2 = L;
            d76Var2.b(2131232107, uo6.M0(2131752012, null), new th9(this, d76Var2, n, chat3, (byte) 17), false);
            long j2 = chat3.id;
            if (fh2.p0(chat3) && fh2.A(i5, chat3, 24)) {
                long j3 = chat3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat O0 = cq7.w1(i5).O0(Long.valueOf(j2));
            TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(n));
            d76 d76Var3 = d76Var2;
            if (b2 != null) {
                d76Var3 = d76Var2;
                if (fh2.w(2, O0)) {
                    d76Var2.b(2131232343, uo6.M0(2131753680, null), null, false);
                    c8 B = d76Var2.B();
                    B.setVisibility(8);
                    cq7 w12 = cq7.w1(i5);
                    g56 g56Var = new g56(this, B, d76Var2, j2, b2, O0, (byte) 3);
                    d76Var3 = d76Var2;
                    w12.M0(O0, b2, g56Var);
                }
            }
            ykcVar3 = this;
            r15 = 1;
            d76Var = d76Var3;
        } else {
            TLRPC.Chat chat4 = chat;
            if (!fh2.y(15, chat4) && !lvc.x(user)) {
                ykcVar = this;
                wx1Var = wx1Var2;
                chat2 = chat4;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232428;
                    i2 = 2131751375;
                } else {
                    i = 2131232308;
                    i2 = 2131751376;
                }
                int i7 = i;
                wx1Var = wx1Var2;
                chat2 = chat4;
                ykcVar = this;
                L.b(i7, uo6.M0(i2, null), new Runnable(ykcVar) {
                    public final ykc b;

                    {
                        this.b = ykcVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var4 = L;
                        ykc ykcVar4 = this.b;
                        switch (b) {
                            case 0:
                                d76Var4.v();
                                w1.m4.u(-ykcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, ykcVar4.s);
                                return;
                            default:
                                d76Var4.v();
                                long j4 = ykcVar4.f;
                                cq7 cq7Var = w1;
                                cq7Var.B3(j4, tL_forumTopic3.id);
                                long j5 = ykcVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                cq7Var.w3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                qs7.a0(ykcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232813, uo6.M0(2131750628, null), new gkc(ykcVar, (byte) 1), false);
                }
            }
            if (fh2.y(15, chat2) || lvc.x(user)) {
                L.b(2131232523, uo6.M0(2131751139, null), new Runnable(ykcVar) {
                    public final ykc b;

                    {
                        this.b = ykcVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        ykc ykcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var4 = L;
                        switch (b) {
                            case 0:
                                d76Var4.v();
                                ykcVar4.s.presentFragment(mhc.m0(-ykcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                d76Var4.v();
                                cq7.w1(ykcVar4.e).m4.A(tL_forumTopic3.id, -ykcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                d76Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                ykc ykcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ykcVar5.getContext());
                                String J0 = uo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = ykcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = uo6.a0(null, null, 2131751421, cq7.w1(ykcVar5.e).m4.g(-ykcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = uo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(uo6.M0(2131751521, null), new pr1(ykcVar5, arrayList, j4, hashSet, wdVar));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), new qac((byte) 4));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M03 = uo6.M0(2131748320, null);
                Runnable runnable = new Runnable(ykcVar) {
                    public final ykc b;

                    {
                        this.b = ykcVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var4 = L;
                        ykc ykcVar4 = this.b;
                        switch (b) {
                            case 0:
                                d76Var4.v();
                                w1.m4.u(-ykcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, ykcVar4.s);
                                return;
                            default:
                                d76Var4.v();
                                long j4 = ykcVar4.f;
                                cq7 cq7Var = w1;
                                cq7Var.B3(j4, tL_forumTopic3.id);
                                long j5 = ykcVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                cq7Var.w3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                qs7.a0(ykcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                ykcVar2 = ykcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232230, M03, runnable, false);
            } else {
                ykcVar2 = ykcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = wx1Var.getCurrentAccount();
            z6c resourceProvider = wx1Var.getResourceProvider();
            long j5 = ykcVar2.f;
            pg2 pg2Var = new pg2(L, currentAccount, j5, j4, wx1Var, resourceProvider);
            d76 M = L.M();
            M.b(2131232072, uo6.M0(2131753710, null), new wq1(L, (byte) 0), false);
            wx1 wx1Var3 = wx1Var;
            M.b(2131232418, uo6.M0(2131744802, null), new hn7(L, currentAccount, j5, j4, M, wx1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232273, uo6.M0(2131747942, null), new g27(L, resourceProvider, currentAccount, pg2Var, (byte) 16), false);
            M.b(2131232121, uo6.M0(2131747482, null), new d55(L, j5, j4, wx1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new qg2(L, currentAccount, j5, j4, wx1Var3, resourceProvider), false);
            new rg2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(ykcVar2.f, tL_forumTopic2.id, null)) {
                M0 = uo6.M0(2131743298, null);
                i3 = 2131232427;
            } else {
                M0 = uo6.M0(2131747948, null);
                i3 = 2131232271;
            }
            TLRPC.Chat chat5 = chat2;
            int i8 = i3;
            ykcVar3 = this;
            final d76 d76Var4 = L;
            d76Var4.b(i8, M0, new web(ykcVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (fh2.i(i5, chat5, tL_forumTopic) && !lvc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = uo6.M0(2131745645, null);
                    i4 = 2131232421;
                } else {
                    M02 = uo6.M0(2131751962, null);
                    i4 = 2131232419;
                }
                d76Var4.b(i4, M02, new Runnable(ykcVar3) {
                    public final ykc b;

                    {
                        this.b = ykcVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        ykc ykcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var42 = d76Var4;
                        switch (b) {
                            case 0:
                                d76Var42.v();
                                ykcVar4.s.presentFragment(mhc.m0(-ykcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                d76Var42.v();
                                cq7.w1(ykcVar4.e).m4.A(tL_forumTopic3.id, -ykcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                d76Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                ykc ykcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ykcVar5.getContext());
                                String J0 = uo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = ykcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = uo6.a0(null, null, 2131751421, cq7.w1(ykcVar5.e).m4.g(-ykcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = uo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(uo6.M0(2131751521, null), new pr1(ykcVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), new qac((byte) 4));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            d76Var = d76Var4;
            if (fh2.e(i5, chat5, tL_forumTopic)) {
                d76Var4.b(2131232123, uo6.J0(1, "DeleteTopics"), new Runnable(ykcVar3) {
                    public final ykc b;

                    {
                        this.b = ykcVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        ykc ykcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        d76 d76Var42 = d76Var4;
                        switch (b) {
                            case 0:
                                d76Var42.v();
                                ykcVar4.s.presentFragment(mhc.m0(-ykcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                d76Var42.v();
                                cq7.w1(ykcVar4.e).m4.A(tL_forumTopic3.id, -ykcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                d76Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                ykc ykcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ykcVar5.getContext());
                                String J0 = uo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = ykcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = uo6.a0(null, null, 2131751421, cq7.w1(ykcVar5.e).m4.g(-ykcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = uo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(uo6.M0(2131751521, null), new pr1(ykcVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), new qac((byte) 4));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                d76Var = d76Var4;
            }
        }
        boolean z2 = view instanceof tkc;
        z6c z6cVar = ykcVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(d7c.u0(d7c.A8, z6cVar));
            d76Var.Z(drawable);
            d76Var.d0(cn.M(16.0f), 0.0f);
        } else if (z) {
            d76Var.Z(d7c.Z(cn.M(16.0f), d7c.u0(d7c.X5, z6cVar)));
            d76Var.Y(5);
        } else {
            int M2 = cn.M(5.0f);
            int M3 = cn.M(5.0f);
            int u0 = d7c.u0(d7c.X5, z6cVar);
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
            d76Var.Z(shapeDrawable);
        }
        d76Var.c0();
        return r15;
    }

    public final void m() {
        zr1 zr1Var = this.V;
        if (zr1Var != null) {
            zr1Var.run();
        }
        f();
        float h = h(ukc.b);
        int i = 0;
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(cn.Y1(h, -cn.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = d7c.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        z6c z6cVar = this.h;
        f8c.s(imageView, i2, z6cVar, mode);
        f8c.s(this.J, i2, z6cVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        mkc mkcVar = this.y;
        boolean canScrollHorizontally = mkcVar.canScrollHorizontally(-1);
        mkcVar.j3.O(true);
        if (!canScrollHorizontally) {
            mkcVar.B0(0);
        }
        okc okcVar = this.N;
        boolean canScrollVertically = okcVar.canScrollVertically(-1);
        okcVar.j3.O(true);
        if (!canScrollVertically) {
            okcVar.B0(0);
        }
        cn.g3(new gkc(this, (byte) 0));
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
        mkc mkcVar = this.y;
        mkcVar.j3.O(true);
        mkcVar.invalidate();
        this.N.j3.O(true);
        xkc xkcVar = this.H;
        if (xkcVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            xkcVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(vwc vwcVar) {
        this.m0 = vwcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(vwc vwcVar) {
        this.k0 = vwcVar;
    }

    public void setSideMenuBackgroundDrawable(ho0 ho0Var) {
        this.R = ho0Var;
        ho0Var.s(cn.M(16.0f));
        this.R.r(cn.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(ho0 ho0Var) {
        this.S = ho0Var;
        ho0Var.s(cn.M(18.0f));
        this.S.r(cn.M(7.0f));
    }

    @Override
    public final void u0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(2131231897);
            this.L.setImageResource(2131231896);
            SharedPreferences.Editor edit = cq7.w1(this.e).d4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        m();
    }
}
