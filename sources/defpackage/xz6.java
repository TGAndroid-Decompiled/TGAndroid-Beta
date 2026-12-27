package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xz6 extends e implements l1b, tt4, a38 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public nw6 N;
    public final ib5[] O;
    public int P;
    public FrameLayout Q;
    public z71 R;
    public bp0 S;
    public View T;
    public pn7 U;
    public wz6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public k1b b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public u4b s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public xz6(Bundle bundle, k1b k1bVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new ib5[2];
        this.P = -1;
        this.b = k1bVar;
    }

    public static t26 h0(xz6 xz6Var) {
        return xz6Var.mSystemInsets;
    }

    public static int i0(xz6 xz6Var) {
        return xz6Var.classGuid;
    }

    @Override
    public final List H() {
        String str;
        Activity parentActivity = getParentActivity();
        kv3 kv3Var = ova.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new st4(str.concat(" shape detector learning debug"), new tz6(this, (byte) 1)));
    }

    @Override
    public final void W() {
        k1b k1bVar;
        wz6 wz6Var = this.V;
        if (wz6Var != null && (k1bVar = this.b) != null) {
            wz6Var.setNewMediaCounts(k1bVar.c);
        }
        n0();
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.V.A0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        wi0 wi0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 8));
        af6 af6Var = new af6((byte) 4, context, this);
        this.fragmentView = af6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        wz6 wz6Var = new wz6(this, context, this.e, this.b, this.c, this.d, this.W, this, new vz6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = wz6Var;
        wz6Var.setOnTopPanelShiftChanged(new tz6(this, (byte) 0));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        af6Var.addView(this.V, tzg.c(-1.0f, -1));
        if (l0()) {
            u4b a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(qo6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, 2131232453, qo6.M0(2131748289, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final xz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    boolean z;
                    int i3;
                    q51 j;
                    byte b = r2;
                    oz0 oz0Var = oz0.APP_ERROR;
                    xz6 xz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = xz6Var.H;
                            if (z2 && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = xz6Var.x;
                            boolean z3 = !z2;
                            xz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            wz6 wz6Var2 = xz6Var.V;
                            boolean z4 = xz6Var.H;
                            boolean z5 = xz6Var.I;
                            c0b c0bVar = wz6Var2.S;
                            if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                fpbVar2.n = z4;
                                fpbVar2.o = z5;
                                fpbVar2.d(true);
                            }
                            e0b e0bVar = wz6Var2.T;
                            if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                fpbVar.n = z4;
                                fpbVar.o = z5;
                                fpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = xz6Var.I;
                            if (z6 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i5 = -xz6Var.J;
                                xz6Var.J = i5;
                                an.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = xz6Var.y;
                            boolean z7 = !z6;
                            xz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            wz6 wz6Var3 = xz6Var.V;
                            boolean z8 = xz6Var.H;
                            boolean z9 = xz6Var.I;
                            c0b c0bVar2 = wz6Var3.S;
                            if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                fpbVar4.n = z8;
                                fpbVar4.o = z9;
                                fpbVar4.d(true);
                            }
                            e0b e0bVar2 = wz6Var3.T;
                            if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                fpbVar3.n = z8;
                                fpbVar3.o = z9;
                                fpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            if (xz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < xz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7(xz6Var2, arrayList, z, (byte) 29);
                                oi5 oi5Var = new oi5(xz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = x51.b0(xz6Var2).L(2131623990, qo6.G(i3, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j();
                                } else {
                                    j = x51.b0(xz6Var2).J(2131623980, qo6.G(i3, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j();
                                }
                                j.w = new dt6(xz6Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232454, qo6.M0(2131748288, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final xz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    boolean z;
                    int i3;
                    q51 j;
                    byte b = r2;
                    oz0 oz0Var = oz0.APP_ERROR;
                    xz6 xz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = xz6Var.H;
                            if (z2 && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = xz6Var.x;
                            boolean z3 = !z2;
                            xz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            wz6 wz6Var2 = xz6Var.V;
                            boolean z4 = xz6Var.H;
                            boolean z5 = xz6Var.I;
                            c0b c0bVar = wz6Var2.S;
                            if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                fpbVar2.n = z4;
                                fpbVar2.o = z5;
                                fpbVar2.d(true);
                            }
                            e0b e0bVar = wz6Var2.T;
                            if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                fpbVar.n = z4;
                                fpbVar.o = z5;
                                fpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = xz6Var.I;
                            if (z6 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i5 = -xz6Var.J;
                                xz6Var.J = i5;
                                an.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = xz6Var.y;
                            boolean z7 = !z6;
                            xz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            wz6 wz6Var3 = xz6Var.V;
                            boolean z8 = xz6Var.H;
                            boolean z9 = xz6Var.I;
                            c0b c0bVar2 = wz6Var3.S;
                            if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                fpbVar4.n = z8;
                                fpbVar4.o = z9;
                                fpbVar4.d(true);
                            }
                            e0b e0bVar2 = wz6Var3.T;
                            if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                fpbVar3.n = z8;
                                fpbVar3.o = z9;
                                fpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            if (xz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < xz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7(xz6Var2, arrayList, z, (byte) 29);
                                oi5 oi5Var = new oi5(xz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = x51.b0(xz6Var2).L(2131623990, qo6.G(i3, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j();
                                } else {
                                    j = x51.b0(xz6Var2).J(2131623980, qo6.G(i3, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j();
                                }
                                j.w = new dt6(xz6Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232092, qo6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            u4b u4bVar = this.s;
            c8 d = u4bVar.d(6, 0, null, qo6.M0(2131748292, null), true, true, u4bVar.q0);
            this.x = d;
            d.setChecked(this.H);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final xz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    boolean z;
                    int i3;
                    q51 j;
                    byte b = r2;
                    oz0 oz0Var = oz0.APP_ERROR;
                    xz6 xz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = xz6Var.H;
                            if (z2 && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = xz6Var.x;
                            boolean z3 = !z2;
                            xz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            wz6 wz6Var2 = xz6Var.V;
                            boolean z4 = xz6Var.H;
                            boolean z5 = xz6Var.I;
                            c0b c0bVar = wz6Var2.S;
                            if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                fpbVar2.n = z4;
                                fpbVar2.o = z5;
                                fpbVar2.d(true);
                            }
                            e0b e0bVar = wz6Var2.T;
                            if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                fpbVar.n = z4;
                                fpbVar.o = z5;
                                fpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = xz6Var.I;
                            if (z6 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i5 = -xz6Var.J;
                                xz6Var.J = i5;
                                an.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = xz6Var.y;
                            boolean z7 = !z6;
                            xz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            wz6 wz6Var3 = xz6Var.V;
                            boolean z8 = xz6Var.H;
                            boolean z9 = xz6Var.I;
                            c0b c0bVar2 = wz6Var3.S;
                            if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                fpbVar4.n = z8;
                                fpbVar4.o = z9;
                                fpbVar4.d(true);
                            }
                            e0b e0bVar2 = wz6Var3.T;
                            if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                fpbVar3.n = z8;
                                fpbVar3.o = z9;
                                fpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            if (xz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < xz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7(xz6Var2, arrayList, z, (byte) 29);
                                oi5 oi5Var = new oi5(xz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = x51.b0(xz6Var2).L(2131623990, qo6.G(i3, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j();
                                } else {
                                    j = x51.b0(xz6Var2).J(2131623980, qo6.G(i3, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j();
                                }
                                j.w = new dt6(xz6Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
            u4b u4bVar2 = this.s;
            c8 d2 = u4bVar2.d(7, 0, null, qo6.M0(2131748291, null), true, true, u4bVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final xz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    boolean z;
                    int i3;
                    q51 j;
                    byte b = r2;
                    oz0 oz0Var = oz0.APP_ERROR;
                    xz6 xz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = xz6Var.H;
                            if (z2 && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = xz6Var.x;
                            boolean z3 = !z2;
                            xz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            wz6 wz6Var2 = xz6Var.V;
                            boolean z4 = xz6Var.H;
                            boolean z5 = xz6Var.I;
                            c0b c0bVar = wz6Var2.S;
                            if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                fpbVar2.n = z4;
                                fpbVar2.o = z5;
                                fpbVar2.d(true);
                            }
                            e0b e0bVar = wz6Var2.T;
                            if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                fpbVar.n = z4;
                                fpbVar.o = z5;
                                fpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = xz6Var.I;
                            if (z6 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i5 = -xz6Var.J;
                                xz6Var.J = i5;
                                an.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = xz6Var.y;
                            boolean z7 = !z6;
                            xz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            wz6 wz6Var3 = xz6Var.V;
                            boolean z8 = xz6Var.H;
                            boolean z9 = xz6Var.I;
                            c0b c0bVar2 = wz6Var3.S;
                            if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                fpbVar4.n = z8;
                                fpbVar4.o = z9;
                                fpbVar4.d(true);
                            }
                            e0b e0bVar2 = wz6Var3.T;
                            if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                fpbVar3.n = z8;
                                fpbVar3.o = z9;
                                fpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            if (xz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < xz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7(xz6Var2, arrayList, z, (byte) 29);
                                oi5 oi5Var = new oi5(xz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = x51.b0(xz6Var2).L(2131623990, qo6.G(i3, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j();
                                } else {
                                    j = x51.b0(xz6Var2).J(2131623980, qo6.G(i3, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j();
                                }
                                j.w = new dt6(xz6Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        ib5[] ib5VarArr = this.O;
        if (i3 == 1) {
            nw6 nw6Var = new nw6(context, getResourceProvider());
            this.N = nw6Var;
            nw6Var.setClipChildren(false);
            this.N.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
            ib5VarArr[0] = ib5.c(context, getResourceProvider(), hb5.V, 2131746215);
            ib5VarArr[1] = ib5.c(context, getResourceProvider(), hb5.W, 2131746191);
            for (int i4 = 0; i4 < ib5VarArr.length; i4++) {
                ib5VarArr[i4].setOnClickListener(new v0(this, i4, (byte) 12));
                this.N.addView(ib5VarArr[i4]);
                this.N.j(ib5VarArr[i4], true, false);
            }
            wi0Var = baseSimpleGlass;
            eo0 c = wi0Var.c.c(this.N, r1g.g(getResourceProvider()), false);
            g19.s(c, an.M(28.0f), 7.666f);
            this.N.setBackground(c);
            af6Var.addView(this.N, tzg.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(an.M(16.0f), an.M(8.0f), an.M(16.0f), an.M(8.0f));
            z71 z71Var = new z71(getResourceProvider(), context, true);
            this.R = z71Var;
            z71Var.i(qo6.M0(2131745471, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            this.R.setOnClickListener(new View.OnClickListener(this) {
                public final xz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    boolean z;
                    int i32;
                    q51 j;
                    byte b = r2;
                    oz0 oz0Var = oz0.APP_ERROR;
                    xz6 xz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = xz6Var.H;
                            if (z2 && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i42 = -xz6Var.J;
                                xz6Var.J = i42;
                                an.F3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = xz6Var.x;
                            boolean z3 = !z2;
                            xz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            wz6 wz6Var2 = xz6Var.V;
                            boolean z4 = xz6Var.H;
                            boolean z5 = xz6Var.I;
                            c0b c0bVar = wz6Var2.S;
                            if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                fpbVar2.n = z4;
                                fpbVar2.o = z5;
                                fpbVar2.d(true);
                            }
                            e0b e0bVar = wz6Var2.T;
                            if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                fpbVar.n = z4;
                                fpbVar.o = z5;
                                fpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = xz6Var.I;
                            if (z6 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i5 = -xz6Var.J;
                                xz6Var.J = i5;
                                an.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = xz6Var.y;
                            boolean z7 = !z6;
                            xz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            wz6 wz6Var3 = xz6Var.V;
                            boolean z8 = xz6Var.H;
                            boolean z9 = xz6Var.I;
                            c0b c0bVar2 = wz6Var3.S;
                            if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                fpbVar4.n = z8;
                                fpbVar4.o = z9;
                                fpbVar4.d(true);
                            }
                            e0b e0bVar2 = wz6Var3.T;
                            if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                fpbVar3.n = z8;
                                fpbVar3.o = z9;
                                fpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            if (xz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < xz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7(xz6Var2, arrayList, z, (byte) 29);
                                oi5 oi5Var = new oi5(xz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = x51.b0(xz6Var2).L(2131623990, qo6.G(i32, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j();
                                } else {
                                    j = x51.b0(xz6Var2).J(2131623980, qo6.G(i32, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j();
                                }
                                j.w = new dt6(xz6Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
            this.Q.addView(this.R, tzg.c(56.0f, -1));
            this.Q.setVisibility(4);
            af6Var.addView(this.Q, tzg.e(-1, 72, 80));
            this.S = new bp0(0, new cs6(this, (byte) 5), d93.h, 320L, false);
            setBulletinDelegate(new i00(this, (byte) 14));
        } else {
            wi0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(wi0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(wi0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        nw6 nw6Var2 = this.N;
        if (nw6Var2 != null) {
            childCount = af6Var.indexOfChild(nw6Var2);
        } else {
            childCount = af6Var.getChildCount();
        }
        af6Var.addView(view4, childCount, tzg.e(-1, 0, 80));
        wi0Var.k(af6Var, this.simpleActionBar, getResourceProvider());
        wi0Var.p = new vi0(this, af6Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        o0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(qo6.H(' ', "FoundStories", i));
        }
        j0();
        n0();
        if (this.a == 1) {
            if (this.W != 9) {
                i2 = 0;
            }
            nw6 nw6Var3 = this.N;
            if (nw6Var3 != null && this.P != i2) {
                this.P = i2;
                nw6Var3.r(ib5VarArr[i2], false);
            }
        }
        return af6Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            wz6 wz6Var = this.V;
            if (wz6Var != null) {
                wz6Var.setUserInfo(userFull);
            }
        }
    }

    @Override
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        if (getLastStoryViewer() != null && getLastStoryViewer().w()) {
            return getLastStoryViewer().e(navigationBarColor);
        }
        return navigationBarColor;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.V.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.V.A0()) {
            return false;
        }
        wz6 wz6Var = this.V;
        if (wz6Var.getSelectedTab() != wz6Var.z0.getFirstTabId()) {
            return false;
        }
        return true;
    }

    public final void j0() {
        int i;
        if (this.V == null) {
            return;
        }
        int i2 = 0;
        if (this.N != null) {
            i = an.M(72.0f);
        } else {
            i = 0;
        }
        wz6 wz6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = s1b.i2;
        wz6Var.o1(wi0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - an.M(6.666f), wi0.g(this.mSystemInsets.b), wi0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + an.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.T.getLayoutParams().height != topPanelShift) {
                this.T.getLayoutParams().height = topPanelShift;
                this.T.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i3 = this.mSystemInsets.d;
            layoutParams.height = i3 + i;
            View view2 = this.navigationBarFadeView;
            if (i3 < an.M(40.0f) && i <= 0) {
                i2 = 8;
            }
            view2.setVisibility(i2);
            this.navigationBarFadeView.requestLayout();
        }
        k0();
    }

    public final void k0() {
        int i;
        int i2;
        if (this.N == null) {
            return;
        }
        float f = this.S.e;
        float M = an.M(72.0f) + this.mSystemInsets.d;
        this.N.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.N.setAlpha(f2);
        nw6 nw6Var = this.N;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        nw6Var.setVisibility(i2);
        this.Q.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.Q.setAlpha(f);
        FrameLayout frameLayout = this.Q;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
    }

    public final boolean l0() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final void m0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void n0() {
        String str;
        String str2;
        boolean z;
        int size;
        boolean z2;
        float f;
        float f2;
        int size2;
        int i;
        wz6 wz6Var = this.V;
        if (wz6Var != null && this.simpleActionBar != null) {
            int closestTab = wz6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = qo6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        m0(qo6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.V.getPhotosVideosTypeFilter() == 1) {
                                    m0(qo6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                                    m0(qo6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    m0(qo6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                m0(qo6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                m0(qo6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                m0(qo6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                m0(qo6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                m0(qo6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                m0(qo6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                lp7 N0 = kq7.w1(this.currentAccount).N0(this.e);
                                if (N0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = N0.b.size() + N0.c;
                                }
                                m0(qo6.G(size2, "Channels", new Object[0]));
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
                }
                c8 c8Var = this.M;
                float f3 = 0.5f;
                if (c8Var != null) {
                    c8Var.setEnabled(this.V.t());
                    c8 c8Var2 = this.M;
                    if (c8Var2.isEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    c8Var2.setAlpha(f2);
                }
                c8 c8Var3 = this.L;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.V.s());
                    c8 c8Var4 = this.L;
                    if (c8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    c8Var4.setAlpha(f);
                }
                int X = this.V.X(closestTab);
                if (this.a == 3) {
                    if (X > 0) {
                        m0(qo6.H(' ', "FoundStories", X));
                    }
                } else if (closestTab == 8) {
                    if (X > 0) {
                        str2 = qo6.G(X, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    m0(str2);
                } else {
                    if (X > 0) {
                        str = qo6.G(X, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    m0(str);
                }
                o0(true);
                u4b u4bVar = this.s;
                if (u4bVar != null) {
                    if (X > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u4bVar.Y(z2, true);
                }
                z71 z71Var = this.R;
                if (z71Var != null) {
                    if (!z3 && this.Y == closestTab) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        if (sparseArray == null) {
                            size = 0;
                        } else {
                            size = sparseArray.size();
                        }
                        z71Var.i(qo6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        z71Var.i(qo6.M0(2131745471, null), z, true);
                    }
                    this.Y = closestTab;
                }
                c8 c8Var5 = this.K;
                if (c8Var5 != null) {
                    if (X <= 0) {
                        z4 = false;
                    }
                    c8Var5.setEnabled(z4);
                    c8 c8Var6 = this.K;
                    if (z4) {
                        f3 = 1.0f;
                    }
                    c8Var6.setAlpha(f3);
                }
            }
        }
    }

    public final void o0(boolean z) {
        long j;
        String str;
        TLRPC.User user;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746198;
            if (i == 2) {
                str = qo6.M0(2131746198, null);
            } else if (i == 1) {
                wz6 wz6Var = this.V;
                if (wz6Var != null && wz6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746219;
                }
                str = qo6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = qo6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = qo6.M0(2131747937, null);
                } else if (dm3.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    if (c1 != null) {
                        user = getMessagesController().b2(Long.valueOf(c1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = b03.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (dm3.D(j)) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.self) {
                            str = qo6.M0(2131745463, null);
                        } else {
                            str = b03.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    str = null;
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = qo6.M0(2131744971, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        n4b n4bVar = this.simpleActionBar;
        if (z) {
            n4bVar.getClass();
            d93 d93Var = d93.h;
            if (!n4bVar.N()) {
                n4bVar.setTitle(str2);
                return;
            } else {
                n4bVar.c.f(str2, z3, 320L, d93Var);
                return;
            }
        }
        n4bVar.setTitle(str2);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            wz6 wz6Var = this.V;
            if (wz6Var.r1) {
                if (z) {
                    wz6Var.E(false);
                }
            } else {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        this.a = getArguments().getInt("type", 0);
        this.e = getArguments().getLong("dialog_id");
        this.f = getArguments().getLong("topic_id", 0L);
        this.h = getArguments().getString("hashtag", "");
        this.n = getArguments().getString("username", "");
        this.r = getArguments().getInt("storiesCount", -1);
        int i2 = this.a;
        if (i2 == 2) {
            i = 9;
        } else if (i2 == 1) {
            i = 8;
        } else {
            i = 0;
        }
        this.W = getArguments().getInt("start_from", i);
        getNotificationCenter().b(this, e38.G0);
        getNotificationCenter().b(this, e38.o5);
        getNotificationCenter().b(this, e38.c3);
        if (dm3.D(this.e) && this.f == 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (zfe.D(b2)) {
                getMessagesController().t3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        k1b k1bVar = this.b;
        if (k1bVar == null) {
            k1bVar = new k1b(this);
            this.b = k1bVar;
        }
        k1bVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.G0);
        getNotificationCenter().n(this, e38.o5);
        getNotificationCenter().n(this, e38.c3);
        pn7 pn7Var = this.U;
        if (pn7Var != null) {
            this.U = null;
            an.h3(pn7Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        j0();
    }

    public final void p0(boolean z, boolean z2) {
        float f;
        this.M.setEnabled(z);
        ViewPropertyAnimator animate = this.M.animate();
        float f2 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).start();
        this.L.setEnabled(z2);
        ViewPropertyAnimator animate2 = this.L.animate();
        if (z2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).start();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
