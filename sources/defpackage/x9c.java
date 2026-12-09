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
public final class x9c extends FrameLayout implements zu7, ab4, fwb {
    public final w9c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final n9c K;
    public long L;
    public long M;
    public final nn0 N;
    public qm0 O;
    public qm0 P;
    public float Q;
    public float R;
    public mq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final nn0 a;
    public boolean a0;
    public final nn0 b;
    public int b0;
    public boolean c;
    public int c0;
    public boolean d;
    public Boolean d0;
    public final int e;
    public ValueAnimator e0;
    public final long f;
    public long f0;
    public boolean g0;
    public final iwb h;
    public zkc h0;
    public Runnable i0;
    public zkc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final kw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final l9c y;

    public x9c(Activity activity, kw1 kw1Var, int i, long j, boolean z, iwb iwbVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 380L, true);
        this.b = new nn0(1, this, t63Var, 380L, false);
        this.N = new nn0(0, new f9c(this), t63Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = kw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = iwbVar;
        long j2 = -j;
        this.n = we2.p0(xi7.s1(i).M0(Long.valueOf(j2)));
        boolean x = bkc.x(xi7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        this.w = !j07.v("topics_end_reached_", j2, njc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, k1f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.J = frameLayout3;
        addView(frameLayout3, k1f.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        l9c l9cVar = new l9c(this, activity, i, new zkc(this) {
            public final x9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                f7c f7cVar;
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
                x9c x9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        bic bicVar = (bic) obj2;
                        boolean z11 = x9cVar.r;
                        int i5 = x9cVar.e;
                        xi7 s1 = xi7.s1(i5);
                        long j8 = x9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(j8));
                        f7c f7cVar2 = xi7.s1(i5).j4;
                        ArrayList l = f7cVar2.l(j9);
                        boolean z12 = x9cVar.n;
                        int i6 = r9c.b;
                        sgc L = sgc.L(r9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (x9cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.M(z4);
                        arrayList.add(L);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((sgc) k10.g(1, arrayList)).z |= 8;
                                            }
                                            bicVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        bicVar.M();
                                        z5 = true;
                                    }
                                    sgc L2 = sgc.L(r9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = gi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x9cVar.f0;
                                    if (z12) {
                                        f7cVar = f7cVar2;
                                        j4 = gi3.n(tL_forumTopic.from_id);
                                    } else {
                                        f7cVar = f7cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    L2.M(z7);
                                    arrayList.add(L2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    f7cVar2 = f7cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        f7c f7cVar3 = f7cVar2;
                        if (z5) {
                            bicVar.L();
                        }
                        if (l != null && !l.isEmpty() && !f7cVar3.e(j9) && x9cVar.w) {
                            sgc L3 = sgc.L(r9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            sgc L4 = sgc.L(r9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            sgc L5 = sgc.L(r9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && we2.w(15, M0)) || bkc.x(X1)) {
                                sgc L6 = sgc.L(r9c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = x9cVar.f;
                        f7c f7cVar4 = xi7.s1(x9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = bh4.g(((sgc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        f7cVar4.w(arrayList3, j12);
                        f7cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        bic bicVar2 = (bic) obj2;
                        boolean z14 = x9cVar.n;
                        int i11 = x9cVar.e;
                        xi7 s12 = xi7.s1(i11);
                        long j13 = x9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = xi7.s1(i11).X1(Long.valueOf(j13));
                        f7c f7cVar5 = xi7.s1(i11).j4;
                        ArrayList l2 = f7cVar5.l(j14);
                        boolean z15 = x9cVar.r;
                        if (!z15) {
                            int i12 = v9c.b;
                            sgc L7 = sgc.L(v9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (x9cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            L7.M(z10);
                            arrayList4.add(L7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            bicVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        bicVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = v9c.b;
                                    sgc L8 = sgc.L(v9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = gi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    L8.M(z9);
                                    arrayList4.add(L8);
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            bicVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !f7cVar5.e(j14) && x9cVar.w) {
                            int i15 = v9c.b;
                            sgc L9 = sgc.L(v9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            sgc L10 = sgc.L(v9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            sgc L11 = sgc.L(v9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && we2.w(15, M02)) || bkc.x(user2)) {
                                int i16 = v9c.b;
                                sgc L12 = sgc.L(v9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new f9c(this), new f9c(this), iwbVar);
        this.y = l9cVar;
        l9cVar.L1(new zkc(this) {
            public final x9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                f7c f7cVar;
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
                x9c x9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        bic bicVar = (bic) obj2;
                        boolean z11 = x9cVar.r;
                        int i5 = x9cVar.e;
                        xi7 s1 = xi7.s1(i5);
                        long j8 = x9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(j8));
                        f7c f7cVar2 = xi7.s1(i5).j4;
                        ArrayList l = f7cVar2.l(j9);
                        boolean z12 = x9cVar.n;
                        int i6 = r9c.b;
                        sgc L = sgc.L(r9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (x9cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.M(z4);
                        arrayList.add(L);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((sgc) k10.g(1, arrayList)).z |= 8;
                                            }
                                            bicVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        bicVar.M();
                                        z5 = true;
                                    }
                                    sgc L2 = sgc.L(r9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = gi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x9cVar.f0;
                                    if (z12) {
                                        f7cVar = f7cVar2;
                                        j4 = gi3.n(tL_forumTopic.from_id);
                                    } else {
                                        f7cVar = f7cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    L2.M(z7);
                                    arrayList.add(L2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    f7cVar2 = f7cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        f7c f7cVar3 = f7cVar2;
                        if (z5) {
                            bicVar.L();
                        }
                        if (l != null && !l.isEmpty() && !f7cVar3.e(j9) && x9cVar.w) {
                            sgc L3 = sgc.L(r9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            sgc L4 = sgc.L(r9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            sgc L5 = sgc.L(r9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && we2.w(15, M0)) || bkc.x(X1)) {
                                sgc L6 = sgc.L(r9c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = x9cVar.f;
                        f7c f7cVar4 = xi7.s1(x9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = bh4.g(((sgc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        f7cVar4.w(arrayList3, j12);
                        f7cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        bic bicVar2 = (bic) obj2;
                        boolean z14 = x9cVar.n;
                        int i11 = x9cVar.e;
                        xi7 s12 = xi7.s1(i11);
                        long j13 = x9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = xi7.s1(i11).X1(Long.valueOf(j13));
                        f7c f7cVar5 = xi7.s1(i11).j4;
                        ArrayList l2 = f7cVar5.l(j14);
                        boolean z15 = x9cVar.r;
                        if (!z15) {
                            int i12 = v9c.b;
                            sgc L7 = sgc.L(v9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (x9cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            L7.M(z10);
                            arrayList4.add(L7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            bicVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        bicVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = v9c.b;
                                    sgc L8 = sgc.L(v9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = gi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    L8.M(z9);
                                    arrayList4.add(L8);
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            bicVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !f7cVar5.e(j14) && x9cVar.w) {
                            int i15 = v9c.b;
                            sgc L9 = sgc.L(v9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            sgc L10 = sgc.L(v9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            sgc L11 = sgc.L(v9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && we2.w(15, M02)) || bkc.x(user2)) {
                                int i16 = v9c.b;
                                sgc L12 = sgc.L(v9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        l9cVar.setWillNotDraw(false);
        l9cVar.h3.r = false;
        l9cVar.getContext();
        nh2 nh2Var = new nh2((ViewGroup) l9cVar, (byte) 8);
        l9cVar.g3 = nh2Var;
        l9cVar.setLayoutManager(nh2Var);
        frameLayout2.addView(l9cVar, k1f.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        l9cVar.j(new m9c(this, (byte) 0));
        if (x) {
            w9c w9cVar = new w9c(i, iwbVar, activity);
            this.E = w9cVar;
            if (this.f0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            w9cVar.c(true, false, z2);
            w9cVar.setOnClickListener(new View.OnClickListener(this) {
                public final x9c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.i9c.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(w9cVar, k1f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.E = null;
        }
        ViewGroup viewGroup = frameLayout;
        n9c n9cVar = new n9c(activity, i, new zkc(this) {
            public final x9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                f7c f7cVar;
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
                x9c x9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        bic bicVar = (bic) obj2;
                        boolean z11 = x9cVar.r;
                        int i5 = x9cVar.e;
                        xi7 s1 = xi7.s1(i5);
                        long j8 = x9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(j8));
                        f7c f7cVar2 = xi7.s1(i5).j4;
                        ArrayList l = f7cVar2.l(j9);
                        boolean z12 = x9cVar.n;
                        int i6 = r9c.b;
                        sgc L = sgc.L(r9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (x9cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.M(z4);
                        arrayList.add(L);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((sgc) k10.g(1, arrayList)).z |= 8;
                                            }
                                            bicVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        bicVar.M();
                                        z5 = true;
                                    }
                                    sgc L2 = sgc.L(r9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = gi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x9cVar.f0;
                                    if (z12) {
                                        f7cVar = f7cVar2;
                                        j4 = gi3.n(tL_forumTopic.from_id);
                                    } else {
                                        f7cVar = f7cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    L2.M(z7);
                                    arrayList.add(L2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    f7cVar2 = f7cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        f7c f7cVar3 = f7cVar2;
                        if (z5) {
                            bicVar.L();
                        }
                        if (l != null && !l.isEmpty() && !f7cVar3.e(j9) && x9cVar.w) {
                            sgc L3 = sgc.L(r9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            sgc L4 = sgc.L(r9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            sgc L5 = sgc.L(r9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && we2.w(15, M0)) || bkc.x(X1)) {
                                sgc L6 = sgc.L(r9c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = x9cVar.f;
                        f7c f7cVar4 = xi7.s1(x9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = bh4.g(((sgc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        f7cVar4.w(arrayList3, j12);
                        f7cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        bic bicVar2 = (bic) obj2;
                        boolean z14 = x9cVar.n;
                        int i11 = x9cVar.e;
                        xi7 s12 = xi7.s1(i11);
                        long j13 = x9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = xi7.s1(i11).X1(Long.valueOf(j13));
                        f7c f7cVar5 = xi7.s1(i11).j4;
                        ArrayList l2 = f7cVar5.l(j14);
                        boolean z15 = x9cVar.r;
                        if (!z15) {
                            int i12 = v9c.b;
                            sgc L7 = sgc.L(v9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (x9cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            L7.M(z10);
                            arrayList4.add(L7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            bicVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        bicVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = v9c.b;
                                    sgc L8 = sgc.L(v9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = gi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    L8.M(z9);
                                    arrayList4.add(L8);
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            bicVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !f7cVar5.e(j14) && x9cVar.w) {
                            int i15 = v9c.b;
                            sgc L9 = sgc.L(v9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            sgc L10 = sgc.L(v9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            sgc L11 = sgc.L(v9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && we2.w(15, M02)) || bkc.x(user2)) {
                                int i16 = v9c.b;
                                sgc L12 = sgc.L(v9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new f9c(this), new f9c(this), iwbVar);
        this.K = n9cVar;
        n9cVar.L1(new zkc(this) {
            public final x9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                f7c f7cVar;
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
                x9c x9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        bic bicVar = (bic) obj2;
                        boolean z11 = x9cVar.r;
                        int i5 = x9cVar.e;
                        xi7 s1 = xi7.s1(i5);
                        long j8 = x9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(j8));
                        f7c f7cVar2 = xi7.s1(i5).j4;
                        ArrayList l = f7cVar2.l(j9);
                        boolean z12 = x9cVar.n;
                        int i6 = r9c.b;
                        sgc L = sgc.L(r9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (x9cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.M(z4);
                        arrayList.add(L);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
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
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((sgc) k10.g(1, arrayList)).z |= 8;
                                            }
                                            bicVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        bicVar.M();
                                        z5 = true;
                                    }
                                    sgc L2 = sgc.L(r9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = gi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = x9cVar.f0;
                                    if (z12) {
                                        f7cVar = f7cVar2;
                                        j4 = gi3.n(tL_forumTopic.from_id);
                                    } else {
                                        f7cVar = f7cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    L2.M(z7);
                                    arrayList.add(L2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    f7cVar2 = f7cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        f7c f7cVar3 = f7cVar2;
                        if (z5) {
                            bicVar.L();
                        }
                        if (l != null && !l.isEmpty() && !f7cVar3.e(j9) && x9cVar.w) {
                            sgc L3 = sgc.L(r9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            sgc L4 = sgc.L(r9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            sgc L5 = sgc.L(r9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && we2.w(15, M0)) || bkc.x(X1)) {
                                sgc L6 = sgc.L(r9c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = x9cVar.f;
                        f7c f7cVar4 = xi7.s1(x9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = bh4.g(((sgc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        f7cVar4.w(arrayList3, j12);
                        f7cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        bic bicVar2 = (bic) obj2;
                        boolean z14 = x9cVar.n;
                        int i11 = x9cVar.e;
                        xi7 s12 = xi7.s1(i11);
                        long j13 = x9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = xi7.s1(i11).X1(Long.valueOf(j13));
                        f7c f7cVar5 = xi7.s1(i11).j4;
                        ArrayList l2 = f7cVar5.l(j14);
                        boolean z15 = x9cVar.r;
                        if (!z15) {
                            int i12 = v9c.b;
                            sgc L7 = sgc.L(v9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (x9cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            L7.M(z10);
                            arrayList4.add(L7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (x9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            bicVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        bicVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = v9c.b;
                                    sgc L8 = sgc.L(v9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = gi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = x9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    L8.M(z9);
                                    arrayList4.add(L8);
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            bicVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !f7cVar5.e(j14) && x9cVar.w) {
                            int i15 = v9c.b;
                            sgc L9 = sgc.L(v9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            sgc L10 = sgc.L(v9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            sgc L11 = sgc.L(v9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && we2.w(15, M02)) || bkc.x(user2)) {
                                int i16 = v9c.b;
                                sgc L12 = sgc.L(v9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        n9cVar.h3.r = false;
        n9cVar.setClipToPadding(false);
        n9cVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(n9cVar, k1f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        n9cVar.j(new m9c(this, (byte) 1));
        ImageView g = g(activity, 2131231892, new View.OnClickListener(this) {
            public final x9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.i9c.onClick(android.view.View):void");
            }
        });
        this.H = g;
        ImageView g2 = g(activity, 2131231892, new View.OnClickListener(this) {
            public final x9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.i9c.onClick(android.view.View):void");
            }
        });
        this.I = g2;
        frameLayout2.addView(g, k1f.e(44, 36, 51));
        viewGroup.addView(g2, k1f.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232367, new View.OnClickListener(this) {
            public final x9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.i9c.onClick(android.view.View):void");
            }
        });
        this.F = g3;
        ImageView g4 = g(activity, 2131232367, new View.OnClickListener(this) {
            public final x9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.i9c.onClick(android.view.View):void");
            }
        });
        this.G = g4;
        frameLayout2.addView(g3, k1f.e(44, 36, 51));
        viewGroup.addView(g4, k1f.e(64, 48, 51));
        xi7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = xi7.s1(i).a4;
        if (z && j07.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z3 = (z && j07.v("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
        this.T = z3;
        if (z3) {
            i2 = 2131231894;
        } else {
            i2 = 2131231891;
        }
        g2.setImageResource(i2);
        o(false);
        if (!this.T) {
            i3 = 2131231892;
        } else {
            i3 = 2131231894;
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
        w7f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = 0;
        int i2 = dv7.v5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            dv7.f(i3).b(this, i2);
            dv7.f(i3).b(this, 2);
            f7c f7cVar = xi7.s1(i3).j4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = f7cVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            f7cVar.y(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = xi7.s1(i3).j4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        dv7.f(i3).n(this, i2);
        dv7.f(i3).n(this, 2);
    }

    @Override
    public final void D(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(2131231892);
            this.I.setImageResource(2131231891);
            SharedPreferences.Editor edit = xi7.s1(this.e).a4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public final void a(boolean z) {
        float f;
        if (this.U == z) {
            return;
        }
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.W) {
                this.d0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.T = !this.T;
        }
        this.U = z;
        this.W = true;
        float f2 = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new whb(this, (byte) 13));
        this.e0.addListener(new h9a((byte) 9, this, z));
        this.e0.setInterpolator(zc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.z6));
    }

    public final void b() {
        int i = nwb.z6;
        iwb iwbVar = this.h;
        int w0 = nwb.w0(i, iwbVar);
        int w02 = nwb.w0(nwb.Di, iwbVar);
        int f = vo2.f(1.0f - this.V, w0, w02);
        int f2 = vo2.f(this.V, w0, w02);
        boolean z = this.a0;
        this.a0 = true;
        ImageView imageView = this.H;
        if (imageView != null && (!z || f != this.b0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.b0 = f;
        ImageView imageView2 = this.I;
        if (imageView2 != null && (!z || f2 != this.c0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.c0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.J;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.Q + this.R);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        boolean z2;
        ArrayList l = xi7.s1(this.e).j4.l(-this.f);
        if (l != null && !l.isEmpty() && !this.k0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = xi7.w5;
            if ((intValue & 512) > 0) {
                xi7.s1(this.e).j4.y(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + bm.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + bm.M(50.0f)));
            this.P.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.J) {
            canvas.clipPath(this.O.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.P.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        int i;
        int i2;
        int i3;
        nn0 nn0Var = this.N;
        float f = nn0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(bm.U1(0.4f, 1.0f, f));
        imageView.setScaleY(bm.U1(0.4f, 1.0f, f));
        int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        int i5 = 8;
        if (i4 > 0) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(bm.U1(0.4f, 1.0f, f));
        imageView2.setScaleY(bm.U1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - nn0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(bm.U1(0.4f, 1.0f, f2));
        imageView3.setScaleY(bm.U1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(bm.U1(0.4f, 1.0f, f2));
        imageView4.setScaleY(bm.U1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float U1 = bm.U1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(U1);
        if ((1.0f - this.b.e) * (1.0f - this.V) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.X1(h(t9c.c), bm.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.R + bm.X1(h(t9c.a), -bm.M(43.0f), 0));
    }

    public t9c getCurrentTabsPosition() {
        if (this.U) {
            return t9c.b;
        }
        if (this.T) {
            return t9c.c;
        }
        return t9c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(t9c t9cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (t9cVar == t9c.b) {
            return this.V * f;
        }
        if ((t9cVar == t9c.a && !this.T) || (t9cVar == t9c.c && this.T)) {
            return (1.0f - this.V) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.V > 0.5f) {
            int i = 0;
            while (true) {
                n9c n9cVar = this.K;
                if (i >= n9cVar.getChildCount()) {
                    break;
                }
                sgc G = n9cVar.h3.G(RecyclerView.S(n9cVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                l9c l9cVar = this.y;
                if (i2 >= l9cVar.getChildCount()) {
                    break;
                }
                sgc G2 = l9cVar.h3.G(RecyclerView.S(l9cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        f7c f7cVar = xi7.s1(this.e).j4;
        long j = this.f;
        if (!f7cVar.e(-j)) {
            f7cVar.o(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            zkc zkcVar = this.j0;
            if (zkcVar != null) {
                zkcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        zkc zkcVar2 = this.h0;
        if (zkcVar2 != null) {
            zkcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        xi7 xi7Var;
        final x9c x9cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final x9c x9cVar2;
        boolean z2;
        int i5;
        String M02;
        int i6;
        wz5 wz5Var;
        int i7 = this.e;
        xi7 s1 = xi7.s1(i7);
        long j = this.f;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i8 < 0) {
            chat = s1.M0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i8 > 0) {
            user = s1.X1(Long.valueOf(j));
        } else {
            user = null;
        }
        kw1 kw1Var = this.s;
        final wz5 L = wz5.L(kw1Var, view);
        if (we2.p0(chat)) {
            long n = gi3.n(tL_forumTopic.from_id);
            if (n == 0 || !we2.A(i7, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = chat;
            wz5 wz5Var2 = L;
            wz5Var2.b(2131232102, kh6.M0(2131752047, null), new g99(this, wz5Var2, n, chat2, (byte) 16), false);
            long j2 = chat2.id;
            if (we2.p0(chat2) && we2.A(i7, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M03 = xi7.s1(i7).M0(Long.valueOf(j2));
            TLRPC.User X1 = xi7.s1(i7).X1(Long.valueOf(n));
            wz5 wz5Var3 = wz5Var2;
            if (X1 != null) {
                wz5Var3 = wz5Var2;
                if (we2.w(2, M03)) {
                    wz5Var2.b(2131232338, kh6.M0(2131753711, null), null, false);
                    c8 B = wz5Var2.B();
                    B.setVisibility(8);
                    xi7 s12 = xi7.s1(i7);
                    zx5 zx5Var = new zx5(this, B, wz5Var2, j2, X1, M03, (byte) 3);
                    wz5Var3 = wz5Var2;
                    s12.K0(M03, X1, zx5Var);
                }
            }
            x9cVar2 = this;
            wz5Var = wz5Var3;
        } else {
            if (!we2.y(15, chat) && !bkc.x(user)) {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                xi7Var = s1;
                x9cVar = this;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232423;
                    i2 = 2131751410;
                } else {
                    i = 2131232303;
                    i2 = 2131751411;
                }
                xi7Var = s1;
                x9cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, kh6.M0(i2, null), new x0b(this, L, xi7Var, tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(2131232808, kh6.M0(2131750663, null), new g9c(x9cVar, (byte) 1), false);
                }
                i3 = 15;
            }
            if (we2.y(i3, chat) || bkc.x(user)) {
                L.b(2131232518, kh6.M0(2131751174, null), new Runnable(x9cVar) {
                    public final x9c b;

                    {
                        this.b = x9cVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        x9c x9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        wz5 wz5Var4 = L;
                        switch (b) {
                            case 0:
                                wz5Var4.v();
                                x9cVar3.s.presentFragment(l6c.f0(-x9cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                wz5Var4.v();
                                xi7.s1(x9cVar3.e).j4.z(tL_forumTopic3.id, -x9cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                wz5Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                x9c x9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x9cVar4.getContext());
                                String J0 = kh6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = x9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = kh6.a0(null, null, 2131751456, xi7.s1(x9cVar4.e).j4.f(-x9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = kh6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(kh6.M0(2131751556, null), new aq1(x9cVar4, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), new bqb((byte) 20));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = kw1Var.getCurrentAccount();
            iwb resourceProvider = kw1Var.getResourceProvider();
            long j5 = x9cVar.f;
            ge2 ge2Var = new ge2(L, currentAccount, j5, j4, kw1Var, resourceProvider);
            wz5 M = L.M();
            M.b(2131232067, kh6.M0(2131753741, null), new zo1(L, (byte) 0), false);
            M.b(2131232413, kh6.M0(2131744939, null), new hg7(L, currentAccount, j5, j4, M, kw1Var, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232268, kh6.M0(2131748043, null), new av6(L, resourceProvider, currentAccount, ge2Var, (byte) 16), false);
            M.b(2131232116, kh6.M0(2131747583, null), new jz4(L, j5, j4, kw1Var, resourceProvider, (byte) 3), false);
            M.b(0, "", new he2(L, currentAccount, j5, j4, kw1Var, resourceProvider), false);
            new ie2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = x9cVar.f;
            xi7 xi7Var2 = xi7Var;
            if (xi7Var2.p2(j6, tL_forumTopic2.id, null)) {
                M0 = kh6.M0(2131743437, null);
                i4 = 2131232422;
            } else {
                M0 = kh6.M0(2131748049, null);
                i4 = 2131232266;
            }
            int i9 = i4;
            TLRPC.Chat chat3 = chat;
            x9cVar2 = this;
            final wz5 wz5Var4 = L;
            wz5Var4.b(i9, M0, new q4b(x9cVar2, xi7Var2, tL_forumTopic, L, M, (byte) 10), false);
            if (we2.i(i7, chat3, tL_forumTopic) && !bkc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = kh6.M0(2131745747, null);
                    i6 = 2131232416;
                } else {
                    M02 = kh6.M0(2131751997, null);
                    i6 = 2131232414;
                }
                i5 = 1;
                z2 = false;
                wz5Var4.b(i6, M02, new Runnable(x9cVar2) {
                    public final x9c b;

                    {
                        this.b = x9cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        x9c x9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        wz5 wz5Var42 = wz5Var4;
                        switch (b) {
                            case 0:
                                wz5Var42.v();
                                x9cVar3.s.presentFragment(l6c.f0(-x9cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                wz5Var42.v();
                                xi7.s1(x9cVar3.e).j4.z(tL_forumTopic3.id, -x9cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                wz5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                x9c x9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x9cVar4.getContext());
                                String J0 = kh6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = x9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = kh6.a0(null, null, 2131751456, xi7.s1(x9cVar4.e).j4.f(-x9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = kh6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(kh6.M0(2131751556, null), new aq1(x9cVar4, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), new bqb((byte) 20));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            } else {
                z2 = false;
                i5 = 1;
            }
            wz5Var = wz5Var4;
            if (we2.e(i7, chat3, tL_forumTopic)) {
                wz5Var4.b(2131232118, kh6.J0(i5, "DeleteTopics"), new Runnable(x9cVar2) {
                    public final x9c b;

                    {
                        this.b = x9cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        x9c x9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        wz5 wz5Var42 = wz5Var4;
                        switch (b) {
                            case 0:
                                wz5Var42.v();
                                x9cVar3.s.presentFragment(l6c.f0(-x9cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                wz5Var42.v();
                                xi7.s1(x9cVar3.e).j4.z(tL_forumTopic3.id, -x9cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                wz5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                x9c x9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x9cVar4.getContext());
                                String J0 = kh6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = x9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = kh6.a0(null, null, 2131751456, xi7.s1(x9cVar4.e).j4.f(-x9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = kh6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(kh6.M0(2131751556, null), new aq1(x9cVar4, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), new bqb((byte) 20));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, z2);
                wz5Var = wz5Var4;
            }
        }
        boolean z3 = view instanceof s9c;
        iwb iwbVar = x9cVar2.h;
        if (z3) {
            ?? drawable = new Drawable();
            Paint paint = new Paint(1);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(nwb.w0(nwb.G8, iwbVar));
            wz5Var.Z(drawable);
            wz5Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            wz5Var.Z(nwb.b0(bm.M(16.0f), nwb.w0(nwb.d6, iwbVar)));
            wz5Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int w0 = nwb.w0(nwb.d6, iwbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(w0);
            wz5Var.Z(shapeDrawable);
        }
        wz5Var.c0();
        return true;
    }

    public final void m() {
        mq1 mq1Var = this.S;
        if (mq1Var != null) {
            mq1Var.run();
        }
        f();
        float h = h(t9c.b);
        int i = 0;
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(bm.X1(h, -bm.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = nwb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        iwb iwbVar = this.h;
        lxb.s(imageView, i2, iwbVar, mode);
        lxb.s(this.G, i2, iwbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        l9c l9cVar = this.y;
        boolean canScrollHorizontally = l9cVar.canScrollHorizontally(-1);
        l9cVar.h3.O(true);
        if (!canScrollHorizontally) {
            l9cVar.z0(0);
        }
        n9c n9cVar = this.K;
        boolean canScrollVertically = n9cVar.canScrollVertically(-1);
        n9cVar.h3.O(true);
        if (!canScrollVertically) {
            n9cVar.z0(0);
        }
        bm.f3(new g9c(this, (byte) 0));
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
        if (this.k0 != z) {
            this.k0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        boolean z;
        this.f0 = j;
        l9c l9cVar = this.y;
        l9cVar.h3.O(true);
        l9cVar.invalidate();
        this.K.h3.O(true);
        w9c w9cVar = this.E;
        if (w9cVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            w9cVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(zkc zkcVar) {
        this.j0 = zkcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(zkc zkcVar) {
        this.h0 = zkcVar;
    }

    public void setSideMenuBackgroundDrawable(qm0 qm0Var) {
        this.O = qm0Var;
        qm0Var.s(bm.M(16.0f));
        this.O.r(bm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.Q = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.R = f;
        this.J.setTranslationY(f);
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

    public void setTopMenuBackgroundDrawable(qm0 qm0Var) {
        this.P = qm0Var;
        qm0Var.s(bm.M(18.0f));
        this.P.r(bm.M(7.0f));
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        m();
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
