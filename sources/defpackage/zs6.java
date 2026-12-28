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
public final class zs6 extends e implements oqa, vp4, uv7 {
    public boolean H;
    public boolean I;
    public int J;
    public a8 K;
    public a8 L;
    public a8 M;
    public fq6 N;
    public final g75[] O;
    public int P;
    public FrameLayout Q;
    public v61 R;
    public fo0 S;
    public View T;
    public eg7 U;
    public ys6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public nqa b;
    public vub c;
    public rzc d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public tta s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public zs6(Bundle bundle, nqa nqaVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new g75[2];
        this.P = -1;
        this.b = nqaVar;
    }

    public static int i0(zs6 zs6Var) {
        return zs6Var.classGuid;
    }

    @Override
    public final List J() {
        String str;
        Activity parentActivity = getParentActivity();
        js3 js3Var = ela.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new up4(str.concat(" shape detector learning debug"), new vs6(this, (byte) 1)));
    }

    @Override
    public final void X() {
        nqa nqaVar;
        ys6 ys6Var = this.V;
        if (ys6Var != null && (nqaVar = this.b) != null) {
            ys6Var.setNewMediaCounts(nqaVar.c);
        }
        n0();
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.V.B0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        di0 di0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 8));
        sx5 sx5Var = new sx5((byte) 7, context, this);
        this.fragmentView = sx5Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        di0 baseSimpleGlass = getBaseSimpleGlass();
        ys6 ys6Var = new ys6(this, context, this.e, this.b, this.c, this.d, this.W, this, new xs6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = ys6Var;
        ys6Var.setOnTopPanelShiftChanged(new vs6(this, (byte) 0));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        sx5Var.addView(this.V, nqh.c(-1.0f, -1));
        if (l0()) {
            tta a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(ki6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, 2131232453, ki6.M0(2131748289, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    boolean z;
                    int i3;
                    n41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.H;
                            if (z2 && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.H = z3;
                            a8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.V;
                            boolean z4 = zs6Var.H;
                            boolean z5 = zs6Var.I;
                            hpa hpaVar = ys6Var2.S;
                            if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                wdbVar2.n = z4;
                                wdbVar2.o = z5;
                                wdbVar2.d(true);
                            }
                            hpa hpaVar2 = ys6Var2.T;
                            if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                wdbVar.n = z4;
                                wdbVar.o = z5;
                                wdbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.I;
                            if (z6 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i5 = -zs6Var.J;
                                zs6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.I = z7;
                            a8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.V;
                            boolean z8 = zs6Var.H;
                            boolean z9 = zs6Var.I;
                            hpa hpaVar3 = ys6Var3.S;
                            if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                wdbVar4.n = z8;
                                wdbVar4.o = z9;
                                wdbVar4.d(true);
                            }
                            hpa hpaVar4 = ys6Var3.T;
                            if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                wdbVar3.n = z8;
                                wdbVar3.o = z9;
                                wdbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            if (zs6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7(zs6Var2, arrayList, z, (byte) 29);
                                ke5 ke5Var = new ke5(zs6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = u41.b0(zs6Var2).L(2131623990, ki6.G(i3, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j();
                                } else {
                                    j = u41.b0(zs6Var2).J(2131623980, ki6.G(i3, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j();
                                }
                                j.w = new vm6(zs6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e2 = this.s.e(9, 2131232454, ki6.M0(2131748288, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    boolean z;
                    int i3;
                    n41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.H;
                            if (z2 && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.H = z3;
                            a8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.V;
                            boolean z4 = zs6Var.H;
                            boolean z5 = zs6Var.I;
                            hpa hpaVar = ys6Var2.S;
                            if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                wdbVar2.n = z4;
                                wdbVar2.o = z5;
                                wdbVar2.d(true);
                            }
                            hpa hpaVar2 = ys6Var2.T;
                            if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                wdbVar.n = z4;
                                wdbVar.o = z5;
                                wdbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.I;
                            if (z6 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i5 = -zs6Var.J;
                                zs6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.I = z7;
                            a8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.V;
                            boolean z8 = zs6Var.H;
                            boolean z9 = zs6Var.I;
                            hpa hpaVar3 = ys6Var3.S;
                            if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                wdbVar4.n = z8;
                                wdbVar4.o = z9;
                                wdbVar4.d(true);
                            }
                            hpa hpaVar4 = ys6Var3.T;
                            if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                wdbVar3.n = z8;
                                wdbVar3.o = z9;
                                wdbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            if (zs6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7(zs6Var2, arrayList, z, (byte) 29);
                                ke5 ke5Var = new ke5(zs6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = u41.b0(zs6Var2).L(2131623990, ki6.G(i3, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j();
                                } else {
                                    j = u41.b0(zs6Var2).J(2131623980, ki6.G(i3, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j();
                                }
                                j.w = new vm6(zs6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e3 = this.s.e(10, 2131232092, ki6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            tta ttaVar = this.s;
            a8 d = ttaVar.d(6, 0, null, ki6.M0(2131748292, null), true, true, ttaVar.q0);
            this.x = d;
            d.setChecked(this.H);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    boolean z;
                    int i3;
                    n41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.H;
                            if (z2 && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.H = z3;
                            a8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.V;
                            boolean z4 = zs6Var.H;
                            boolean z5 = zs6Var.I;
                            hpa hpaVar = ys6Var2.S;
                            if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                wdbVar2.n = z4;
                                wdbVar2.o = z5;
                                wdbVar2.d(true);
                            }
                            hpa hpaVar2 = ys6Var2.T;
                            if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                wdbVar.n = z4;
                                wdbVar.o = z5;
                                wdbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.I;
                            if (z6 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i5 = -zs6Var.J;
                                zs6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.I = z7;
                            a8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.V;
                            boolean z8 = zs6Var.H;
                            boolean z9 = zs6Var.I;
                            hpa hpaVar3 = ys6Var3.S;
                            if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                wdbVar4.n = z8;
                                wdbVar4.o = z9;
                                wdbVar4.d(true);
                            }
                            hpa hpaVar4 = ys6Var3.T;
                            if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                wdbVar3.n = z8;
                                wdbVar3.o = z9;
                                wdbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            if (zs6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7(zs6Var2, arrayList, z, (byte) 29);
                                ke5 ke5Var = new ke5(zs6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = u41.b0(zs6Var2).L(2131623990, ki6.G(i3, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j();
                                } else {
                                    j = u41.b0(zs6Var2).J(2131623980, ki6.G(i3, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j();
                                }
                                j.w = new vm6(zs6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
            tta ttaVar2 = this.s;
            a8 d2 = ttaVar2.d(7, 0, null, ki6.M0(2131748291, null), true, true, ttaVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    boolean z;
                    int i3;
                    n41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.H;
                            if (z2 && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.H = z3;
                            a8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.V;
                            boolean z4 = zs6Var.H;
                            boolean z5 = zs6Var.I;
                            hpa hpaVar = ys6Var2.S;
                            if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                wdbVar2.n = z4;
                                wdbVar2.o = z5;
                                wdbVar2.d(true);
                            }
                            hpa hpaVar2 = ys6Var2.T;
                            if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                wdbVar.n = z4;
                                wdbVar.o = z5;
                                wdbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.I;
                            if (z6 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i5 = -zs6Var.J;
                                zs6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.I = z7;
                            a8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.V;
                            boolean z8 = zs6Var.H;
                            boolean z9 = zs6Var.I;
                            hpa hpaVar3 = ys6Var3.S;
                            if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                wdbVar4.n = z8;
                                wdbVar4.o = z9;
                                wdbVar4.d(true);
                            }
                            hpa hpaVar4 = ys6Var3.T;
                            if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                wdbVar3.n = z8;
                                wdbVar3.o = z9;
                                wdbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            if (zs6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7(zs6Var2, arrayList, z, (byte) 29);
                                ke5 ke5Var = new ke5(zs6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = u41.b0(zs6Var2).L(2131623990, ki6.G(i3, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j();
                                } else {
                                    j = u41.b0(zs6Var2).J(2131623980, ki6.G(i3, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j();
                                }
                                j.w = new vm6(zs6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        g75[] g75VarArr = this.O;
        if (i3 == 1) {
            fq6 fq6Var = new fq6(context, getResourceProvider());
            this.N = fq6Var;
            fq6Var.setClipChildren(false);
            this.N.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
            g75VarArr[0] = g75.c(context, getResourceProvider(), f75.V, 2131746215);
            g75VarArr[1] = g75.c(context, getResourceProvider(), f75.W, 2131746191);
            for (int i4 = 0; i4 < g75VarArr.length; i4++) {
                g75VarArr[i4].setOnClickListener(new v0(this, i4, (byte) 12));
                this.N.addView(g75VarArr[i4]);
                this.N.j(g75VarArr[i4], true, false);
            }
            di0Var = baseSimpleGlass;
            in0 c = di0Var.c.c(this.N, ksg.g(getResourceProvider()), false);
            vs8.s(c, nm.M(28.0f), 7.666f);
            this.N.setBackground(c);
            sx5Var.addView(this.N, nqh.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(nm.M(16.0f), nm.M(8.0f), nm.M(16.0f), nm.M(8.0f));
            v61 v61Var = new v61(getResourceProvider(), context, true);
            this.R = v61Var;
            v61Var.i(ki6.M0(2131745471, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            this.R.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    boolean z;
                    int i32;
                    n41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.H;
                            if (z2 && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i42 = -zs6Var.J;
                                zs6Var.J = i42;
                                nm.F3(i42, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.H = z3;
                            a8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.V;
                            boolean z4 = zs6Var.H;
                            boolean z5 = zs6Var.I;
                            hpa hpaVar = ys6Var2.S;
                            if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                wdbVar2.n = z4;
                                wdbVar2.o = z5;
                                wdbVar2.d(true);
                            }
                            hpa hpaVar2 = ys6Var2.T;
                            if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                wdbVar.n = z4;
                                wdbVar.o = z5;
                                wdbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.I;
                            if (z6 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i5 = -zs6Var.J;
                                zs6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.I = z7;
                            a8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.V;
                            boolean z8 = zs6Var.H;
                            boolean z9 = zs6Var.I;
                            hpa hpaVar3 = ys6Var3.S;
                            if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                wdbVar4.n = z8;
                                wdbVar4.o = z9;
                                wdbVar4.d(true);
                            }
                            hpa hpaVar4 = ys6Var3.T;
                            if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                wdbVar3.n = z8;
                                wdbVar3.o = z9;
                                wdbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            if (zs6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7(zs6Var2, arrayList, z, (byte) 29);
                                ke5 ke5Var = new ke5(zs6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = u41.b0(zs6Var2).L(2131623990, ki6.G(i32, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j();
                                } else {
                                    j = u41.b0(zs6Var2).J(2131623980, ki6.G(i32, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j();
                                }
                                j.w = new vm6(zs6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
            this.Q.addView(this.R, nqh.c(56.0f, -1));
            this.Q.setVisibility(4);
            sx5Var.addView(this.Q, nqh.e(-1, 72, 80));
            this.S = new fo0(0, new vl6(this, (byte) 4), h63.h, 320L, false);
            setBulletinDelegate(new tz(this, (byte) 14));
        } else {
            di0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(di0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(di0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        fq6 fq6Var2 = this.N;
        if (fq6Var2 != null) {
            childCount = sx5Var.indexOfChild(fq6Var2);
        } else {
            childCount = sx5Var.getChildCount();
        }
        sx5Var.addView(view4, childCount, nqh.e(-1, 0, 80));
        di0Var.k(sx5Var, this.simpleActionBar, getResourceProvider());
        di0Var.p = new ci0(this, sx5Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        o0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(ki6.H(' ', "FoundStories", i));
        }
        j0();
        n0();
        if (this.a == 1) {
            if (this.W != 9) {
                i2 = 0;
            }
            fq6 fq6Var3 = this.N;
            if (fq6Var3 != null && this.P != i2) {
                this.P = i2;
                fq6Var3.r(g75VarArr[i2], false);
            }
        }
        return sx5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            rzc rzcVar = (rzc) objArr[1];
            this.d = rzcVar;
            ys6 ys6Var = this.V;
            if (ys6Var != null) {
                ys6Var.setUserInfo(rzcVar);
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
        if (!this.V.B0()) {
            return false;
        }
        ys6 ys6Var = this.V;
        if (ys6Var.getSelectedTab() != ys6Var.z0.getFirstTabId()) {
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
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        ys6 ys6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = uqa.i2;
        ys6Var.p1(di0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - nm.M(6.666f), di0.g(this.mSystemInsets.b), di0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + nm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i3 < nm.M(40.0f) && i <= 0) {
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
        float M = nm.M(72.0f) + this.mSystemInsets.d;
        this.N.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.N.setAlpha(f2);
        fq6 fq6Var = this.N;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        fq6Var.setVisibility(i2);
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
        ys6 ys6Var = this.V;
        if (ys6Var != null && this.simpleActionBar != null) {
            int closestTab = ys6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = ki6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        m0(ki6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.V.getPhotosVideosTypeFilter() == 1) {
                                    m0(ki6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                                    m0(ki6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    m0(ki6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                m0(ki6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                m0(ki6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                m0(ki6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                m0(ki6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                m0(ki6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                m0(ki6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                ii7 N0 = gj7.w1(this.currentAccount).N0(this.e);
                                if (N0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = N0.b.size() + N0.c;
                                }
                                m0(ki6.G(size2, "Channels", new Object[0]));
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
                a8 a8Var = this.M;
                float f3 = 0.5f;
                if (a8Var != null) {
                    a8Var.setEnabled(this.V.t());
                    a8 a8Var2 = this.M;
                    if (a8Var2.isEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    a8Var2.setAlpha(f2);
                }
                a8 a8Var3 = this.L;
                if (a8Var3 != null) {
                    a8Var3.setEnabled(this.V.s());
                    a8 a8Var4 = this.L;
                    if (a8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    a8Var4.setAlpha(f);
                }
                int Y = this.V.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        m0(ki6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    if (Y > 0) {
                        str2 = ki6.G(Y, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    m0(str2);
                } else {
                    if (Y > 0) {
                        str = ki6.G(Y, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    m0(str);
                }
                o0(true);
                tta ttaVar = this.s;
                if (ttaVar != null) {
                    if (Y > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ttaVar.Y(z2, true);
                }
                v61 v61Var = this.R;
                if (v61Var != null) {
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
                        v61Var.i(ki6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        v61Var.i(ki6.M0(2131745471, null), z, true);
                    }
                    this.Y = closestTab;
                }
                a8 a8Var5 = this.K;
                if (a8Var5 != null) {
                    if (Y <= 0) {
                        z4 = false;
                    }
                    a8Var5.setEnabled(z4);
                    a8 a8Var6 = this.K;
                    if (z4) {
                        f3 = 1.0f;
                    }
                    a8Var6.setAlpha(f3);
                }
            }
        }
    }

    public final void o0(boolean z) {
        long j;
        String str;
        qzc qzcVar;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746198;
            if (i == 2) {
                str = ki6.M0(2131746198, null);
            } else if (i == 1) {
                ys6 ys6Var = this.V;
                if (ys6Var != null && ys6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746219;
                }
                str = ki6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = ki6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = ki6.M0(2131747937, null);
                } else if (fj3.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    if (c1 != null) {
                        qzcVar = getMessagesController().b2(Long.valueOf(c1.user_id));
                    } else {
                        qzcVar = null;
                    }
                    if (qzcVar != null) {
                        str = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                    }
                    str = null;
                } else if (fj3.D(j)) {
                    qzc b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.self) {
                            str = ki6.M0(2131745463, null);
                        } else {
                            str = hx2.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    str = null;
                } else {
                    tub O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = ki6.M0(2131744971, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        mta mtaVar = this.simpleActionBar;
        if (z) {
            mtaVar.getClass();
            h63 h63Var = h63.h;
            if (!mtaVar.O()) {
                mtaVar.setTitle(str2);
                return;
            } else {
                mtaVar.c.f(str2, z3, 320L, h63Var);
                return;
            }
        }
        mtaVar.setTitle(str2);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            ys6 ys6Var = this.V;
            if (ys6Var.r1) {
                if (z) {
                    ys6Var.E(false);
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
        getNotificationCenter().b(this, yv7.G0);
        getNotificationCenter().b(this, yv7.o5);
        getNotificationCenter().b(this, yv7.c3);
        if (fj3.D(this.e) && this.f == 0) {
            qzc b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (n6f.D(b2)) {
                getMessagesController().t3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        nqa nqaVar = this.b;
        if (nqaVar == null) {
            nqaVar = new nqa(this);
            this.b = nqaVar;
        }
        nqaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.G0);
        getNotificationCenter().n(this, yv7.o5);
        getNotificationCenter().n(this, yv7.c3);
        eg7 eg7Var = this.U;
        if (eg7Var != null) {
            this.U = null;
            nm.h3(eg7Var);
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
