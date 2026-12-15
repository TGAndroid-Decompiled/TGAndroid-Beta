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
public final class zs6 extends e implements msa, cp4, qv7 {
    public boolean E;
    public boolean F;
    public int G;
    public c8 H;
    public c8 I;
    public c8 J;
    public dq6 K;
    public final s55[] L;
    public int M;
    public FrameLayout N;
    public o61 O;
    public on0 P;
    public View Q;
    public sg7 R;
    public ys6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public lsa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public lva s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public zs6(Bundle bundle, lsa lsaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new s55[2];
        this.M = -1;
        this.b = lsaVar;
    }

    public static xw5 a0(zs6 zs6Var) {
        return zs6Var.mSystemInsets;
    }

    public static int b0(zs6 zs6Var) {
        return zs6Var.classGuid;
    }

    @Override
    public final List F() {
        String str;
        Activity parentActivity = getParentActivity();
        ur3 ur3Var = ima.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new bp4(str.concat(" shape detector learning debug"), new us6(this, (byte) 1)));
    }

    @Override
    public final void R() {
        lsa lsaVar;
        ys6 ys6Var = this.S;
        if (ys6Var != null && (lsaVar = this.b) != null) {
            ys6Var.setNewMediaCounts(lsaVar.c);
        }
        g0();
    }

    public final void c0() {
        int i;
        if (this.S == null) {
            return;
        }
        int i2 = 0;
        if (this.K != null) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        ys6 ys6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = tsa.y2;
        ys6Var.m1(oh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - bm.M(6.666f), oh0.g(this.mSystemInsets.b), oh0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.Q.getLayoutParams().height != topPanelShift) {
                this.Q.getLayoutParams().height = topPanelShift;
                this.Q.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i3 = this.mSystemInsets.d;
            layoutParams.height = i3 + i;
            View view2 = this.navigationBarFadeView;
            if (i3 < bm.M(40.0f) && i <= 0) {
                i2 = 8;
            }
            view2.setVisibility(i2);
            this.navigationBarFadeView.requestLayout();
        }
        d0();
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.S.y0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        oh0 oh0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 8));
        v86 v86Var = new v86((byte) 4, context, this);
        this.fragmentView = v86Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        ys6 ys6Var = new ys6(this, context, this.e, this.b, this.c, this.d, this.T, this, new xs6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = ys6Var;
        ys6Var.setOnTopPanelShiftChanged(new us6(this, (byte) 0));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        v86Var.addView(this.S, l3f.c(-1.0f, -1));
        if (e0()) {
            lva a = this.simpleActionBar.D().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(ki6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, 2131232448, ki6.M0(2131748368, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xfb xfbVar;
                    xfb xfbVar2;
                    xfb xfbVar3;
                    xfb xfbVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zs6Var.S.T1(null, null);
                            if (T1 != null) {
                                zs6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zs6Var.S.U1(null, null);
                            if (U1 != null) {
                                zs6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.E;
                            if (z2 && !zs6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zs6Var.x;
                                int i4 = -zs6Var.G;
                                zs6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.S;
                            boolean z4 = zs6Var.E;
                            boolean z5 = zs6Var.F;
                            bra braVar = ys6Var2.f0;
                            if (braVar != null && (xfbVar2 = braVar.s) != null) {
                                xfbVar2.n = z4;
                                xfbVar2.o = z5;
                                xfbVar2.d(true);
                            }
                            mpa mpaVar = ys6Var2.h0;
                            if (mpaVar != null && (xfbVar = mpaVar.s) != null) {
                                xfbVar.n = z4;
                                xfbVar.o = z5;
                                xfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.F;
                            if (z6 && !zs6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zs6Var.y;
                                int i5 = -zs6Var.G;
                                zs6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.S;
                            boolean z8 = zs6Var.E;
                            boolean z9 = zs6Var.F;
                            bra braVar2 = ys6Var3.f0;
                            if (braVar2 != null && (xfbVar4 = braVar2.s) != null) {
                                xfbVar4.n = z8;
                                xfbVar4.o = z9;
                                xfbVar4.d(true);
                            }
                            mpa mpaVar2 = ys6Var3.h0;
                            if (mpaVar2 != null && (xfbVar3 = mpaVar2.s) != null) {
                                xfbVar3.n = z8;
                                xfbVar3.o = z9;
                                xfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            sg7 sg7Var = zs6Var2.R;
                            if (sg7Var != null) {
                                sg7Var.run();
                                zs6Var2.R = null;
                            }
                            e41.e();
                            if (zs6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((db7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zs6Var2.S.F(false);
                            if (z) {
                                zs6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().O1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.R = new sg7(zs6Var2, arrayList, z, (byte) 28);
                                kb5 kb5Var = new kb5(zs6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(zs6Var2).L(2131623990, ki6.G(i3, "StorySavedTitle", new Object[0]), ki6.M0(2131744041, null), ki6.M0(2131743445, null), kb5Var).j();
                                } else {
                                    j = m41.b0(zs6Var2).J(2131623980, ki6.G(i3, "StoryArchived", new Object[0]), ki6.M0(2131743445, null), 5000, false, kb5Var).j();
                                }
                                j.w = new qo6(zs6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232449, ki6.M0(2131748367, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xfb xfbVar;
                    xfb xfbVar2;
                    xfb xfbVar3;
                    xfb xfbVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zs6Var.S.T1(null, null);
                            if (T1 != null) {
                                zs6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zs6Var.S.U1(null, null);
                            if (U1 != null) {
                                zs6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.E;
                            if (z2 && !zs6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zs6Var.x;
                                int i4 = -zs6Var.G;
                                zs6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.S;
                            boolean z4 = zs6Var.E;
                            boolean z5 = zs6Var.F;
                            bra braVar = ys6Var2.f0;
                            if (braVar != null && (xfbVar2 = braVar.s) != null) {
                                xfbVar2.n = z4;
                                xfbVar2.o = z5;
                                xfbVar2.d(true);
                            }
                            mpa mpaVar = ys6Var2.h0;
                            if (mpaVar != null && (xfbVar = mpaVar.s) != null) {
                                xfbVar.n = z4;
                                xfbVar.o = z5;
                                xfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.F;
                            if (z6 && !zs6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zs6Var.y;
                                int i5 = -zs6Var.G;
                                zs6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.S;
                            boolean z8 = zs6Var.E;
                            boolean z9 = zs6Var.F;
                            bra braVar2 = ys6Var3.f0;
                            if (braVar2 != null && (xfbVar4 = braVar2.s) != null) {
                                xfbVar4.n = z8;
                                xfbVar4.o = z9;
                                xfbVar4.d(true);
                            }
                            mpa mpaVar2 = ys6Var3.h0;
                            if (mpaVar2 != null && (xfbVar3 = mpaVar2.s) != null) {
                                xfbVar3.n = z8;
                                xfbVar3.o = z9;
                                xfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            sg7 sg7Var = zs6Var2.R;
                            if (sg7Var != null) {
                                sg7Var.run();
                                zs6Var2.R = null;
                            }
                            e41.e();
                            if (zs6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((db7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zs6Var2.S.F(false);
                            if (z) {
                                zs6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().O1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.R = new sg7(zs6Var2, arrayList, z, (byte) 28);
                                kb5 kb5Var = new kb5(zs6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(zs6Var2).L(2131623990, ki6.G(i3, "StorySavedTitle", new Object[0]), ki6.M0(2131744041, null), ki6.M0(2131743445, null), kb5Var).j();
                                } else {
                                    j = m41.b0(zs6Var2).J(2131623980, ki6.G(i3, "StoryArchived", new Object[0]), ki6.M0(2131743445, null), 5000, false, kb5Var).j();
                                }
                                j.w = new qo6(zs6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232087, ki6.M0(2131752617, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            lva lvaVar = this.s;
            c8 d = lvaVar.d(6, 0, null, ki6.M0(2131748371, null), true, true, lvaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xfb xfbVar;
                    xfb xfbVar2;
                    xfb xfbVar3;
                    xfb xfbVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zs6Var.S.T1(null, null);
                            if (T1 != null) {
                                zs6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zs6Var.S.U1(null, null);
                            if (U1 != null) {
                                zs6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.E;
                            if (z2 && !zs6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zs6Var.x;
                                int i4 = -zs6Var.G;
                                zs6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.S;
                            boolean z4 = zs6Var.E;
                            boolean z5 = zs6Var.F;
                            bra braVar = ys6Var2.f0;
                            if (braVar != null && (xfbVar2 = braVar.s) != null) {
                                xfbVar2.n = z4;
                                xfbVar2.o = z5;
                                xfbVar2.d(true);
                            }
                            mpa mpaVar = ys6Var2.h0;
                            if (mpaVar != null && (xfbVar = mpaVar.s) != null) {
                                xfbVar.n = z4;
                                xfbVar.o = z5;
                                xfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.F;
                            if (z6 && !zs6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zs6Var.y;
                                int i5 = -zs6Var.G;
                                zs6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.S;
                            boolean z8 = zs6Var.E;
                            boolean z9 = zs6Var.F;
                            bra braVar2 = ys6Var3.f0;
                            if (braVar2 != null && (xfbVar4 = braVar2.s) != null) {
                                xfbVar4.n = z8;
                                xfbVar4.o = z9;
                                xfbVar4.d(true);
                            }
                            mpa mpaVar2 = ys6Var3.h0;
                            if (mpaVar2 != null && (xfbVar3 = mpaVar2.s) != null) {
                                xfbVar3.n = z8;
                                xfbVar3.o = z9;
                                xfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            sg7 sg7Var = zs6Var2.R;
                            if (sg7Var != null) {
                                sg7Var.run();
                                zs6Var2.R = null;
                            }
                            e41.e();
                            if (zs6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((db7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zs6Var2.S.F(false);
                            if (z) {
                                zs6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().O1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.R = new sg7(zs6Var2, arrayList, z, (byte) 28);
                                kb5 kb5Var = new kb5(zs6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(zs6Var2).L(2131623990, ki6.G(i3, "StorySavedTitle", new Object[0]), ki6.M0(2131744041, null), ki6.M0(2131743445, null), kb5Var).j();
                                } else {
                                    j = m41.b0(zs6Var2).J(2131623980, ki6.G(i3, "StoryArchived", new Object[0]), ki6.M0(2131743445, null), 5000, false, kb5Var).j();
                                }
                                j.w = new qo6(zs6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            lva lvaVar2 = this.s;
            c8 d2 = lvaVar2.d(7, 0, null, ki6.M0(2131748370, null), true, true, lvaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xfb xfbVar;
                    xfb xfbVar2;
                    xfb xfbVar3;
                    xfb xfbVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zs6Var.S.T1(null, null);
                            if (T1 != null) {
                                zs6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zs6Var.S.U1(null, null);
                            if (U1 != null) {
                                zs6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.E;
                            if (z2 && !zs6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zs6Var.x;
                                int i4 = -zs6Var.G;
                                zs6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.S;
                            boolean z4 = zs6Var.E;
                            boolean z5 = zs6Var.F;
                            bra braVar = ys6Var2.f0;
                            if (braVar != null && (xfbVar2 = braVar.s) != null) {
                                xfbVar2.n = z4;
                                xfbVar2.o = z5;
                                xfbVar2.d(true);
                            }
                            mpa mpaVar = ys6Var2.h0;
                            if (mpaVar != null && (xfbVar = mpaVar.s) != null) {
                                xfbVar.n = z4;
                                xfbVar.o = z5;
                                xfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.F;
                            if (z6 && !zs6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zs6Var.y;
                                int i5 = -zs6Var.G;
                                zs6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.S;
                            boolean z8 = zs6Var.E;
                            boolean z9 = zs6Var.F;
                            bra braVar2 = ys6Var3.f0;
                            if (braVar2 != null && (xfbVar4 = braVar2.s) != null) {
                                xfbVar4.n = z8;
                                xfbVar4.o = z9;
                                xfbVar4.d(true);
                            }
                            mpa mpaVar2 = ys6Var3.h0;
                            if (mpaVar2 != null && (xfbVar3 = mpaVar2.s) != null) {
                                xfbVar3.n = z8;
                                xfbVar3.o = z9;
                                xfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            sg7 sg7Var = zs6Var2.R;
                            if (sg7Var != null) {
                                sg7Var.run();
                                zs6Var2.R = null;
                            }
                            e41.e();
                            if (zs6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((db7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zs6Var2.S.F(false);
                            if (z) {
                                zs6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().O1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.R = new sg7(zs6Var2, arrayList, z, (byte) 28);
                                kb5 kb5Var = new kb5(zs6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(zs6Var2).L(2131623990, ki6.G(i3, "StorySavedTitle", new Object[0]), ki6.M0(2131744041, null), ki6.M0(2131743445, null), kb5Var).j();
                                } else {
                                    j = m41.b0(zs6Var2).J(2131623980, ki6.G(i3, "StoryArchived", new Object[0]), ki6.M0(2131743445, null), 5000, false, kb5Var).j();
                                }
                                j.w = new qo6(zs6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        s55[] s55VarArr = this.L;
        if (i3 == 1) {
            dq6 dq6Var = new dq6(context, getResourceProvider());
            this.K = dq6Var;
            dq6Var.setClipChildren(false);
            this.K.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            s55VarArr[0] = s55.c(context, getResourceProvider(), r55.S, 2131746293);
            s55VarArr[1] = s55.c(context, getResourceProvider(), r55.T, 2131746269);
            for (int i4 = 0; i4 < s55VarArr.length; i4++) {
                s55VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 12));
                this.K.addView(s55VarArr[i4]);
                this.K.j(s55VarArr[i4], true, false);
            }
            oh0Var = baseSimpleGlass;
            rm0 c = oh0Var.c.c(this.K, u4e.g(getResourceProvider()), false);
            ft8.s(c, bm.M(28.0f), 7.666f);
            this.K.setBackground(c);
            v86Var.addView(this.K, l3f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
            o61 o61Var = new o61(getResourceProvider(), context, true);
            this.O = o61Var;
            o61Var.i(ki6.M0(2131745549, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final zs6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xfb xfbVar;
                    xfb xfbVar2;
                    xfb xfbVar3;
                    xfb xfbVar4;
                    boolean z;
                    int i32;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zs6 zs6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zs6Var.S.T1(null, null);
                            if (T1 != null) {
                                zs6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zs6Var.S.U1(null, null);
                            if (U1 != null) {
                                zs6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zs6Var.E;
                            if (z2 && !zs6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zs6Var.x;
                                int i42 = -zs6Var.G;
                                zs6Var.G = i42;
                                bm.D3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zs6Var.x;
                            boolean z3 = !z2;
                            zs6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ys6 ys6Var2 = zs6Var.S;
                            boolean z4 = zs6Var.E;
                            boolean z5 = zs6Var.F;
                            bra braVar = ys6Var2.f0;
                            if (braVar != null && (xfbVar2 = braVar.s) != null) {
                                xfbVar2.n = z4;
                                xfbVar2.o = z5;
                                xfbVar2.d(true);
                            }
                            mpa mpaVar = ys6Var2.h0;
                            if (mpaVar != null && (xfbVar = mpaVar.s) != null) {
                                xfbVar.n = z4;
                                xfbVar.o = z5;
                                xfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zs6Var.F;
                            if (z6 && !zs6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zs6Var.y;
                                int i5 = -zs6Var.G;
                                zs6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zs6Var.y;
                            boolean z7 = !z6;
                            zs6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ys6 ys6Var3 = zs6Var.S;
                            boolean z8 = zs6Var.E;
                            boolean z9 = zs6Var.F;
                            bra braVar2 = ys6Var3.f0;
                            if (braVar2 != null && (xfbVar4 = braVar2.s) != null) {
                                xfbVar4.n = z8;
                                xfbVar4.o = z9;
                                xfbVar4.d(true);
                            }
                            mpa mpaVar2 = ys6Var3.h0;
                            if (mpaVar2 != null && (xfbVar3 = mpaVar2.s) != null) {
                                xfbVar3.n = z8;
                                xfbVar3.o = z9;
                                xfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zs6 zs6Var2 = this.b;
                            sg7 sg7Var = zs6Var2.R;
                            if (sg7Var != null) {
                                sg7Var.run();
                                zs6Var2.R = null;
                            }
                            e41.e();
                            if (zs6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < zs6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((db7) zs6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            zs6Var2.S.F(false);
                            if (z) {
                                zs6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zs6Var2.getMessagesController().O1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.R = new sg7(zs6Var2, arrayList, z, (byte) 28);
                                kb5 kb5Var = new kb5(zs6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(zs6Var2).L(2131623990, ki6.G(i32, "StorySavedTitle", new Object[0]), ki6.M0(2131744041, null), ki6.M0(2131743445, null), kb5Var).j();
                                } else {
                                    j = m41.b0(zs6Var2).J(2131623980, ki6.G(i32, "StoryArchived", new Object[0]), ki6.M0(2131743445, null), 5000, false, kb5Var).j();
                                }
                                j.w = new qo6(zs6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, l3f.c(56.0f, -1));
            this.N.setVisibility(4);
            v86Var.addView(this.N, l3f.e(-1, 72, 80));
            this.P = new on0(0, new ws6(this, (byte) 0), f73.h, 320L, false);
            setBulletinDelegate(new dz(this, (byte) 13));
        } else {
            oh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(oh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(oh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        dq6 dq6Var2 = this.K;
        if (dq6Var2 != null) {
            childCount = v86Var.indexOfChild(dq6Var2);
        } else {
            childCount = v86Var.getChildCount();
        }
        v86Var.addView(view4, childCount, l3f.e(-1, 0, 80));
        oh0Var.k(v86Var, this.simpleActionBar, getResourceProvider());
        oh0Var.p = new nh0(this, v86Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        h0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(ki6.H(' ', "FoundStories", i));
        }
        c0();
        g0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            dq6 dq6Var3 = this.K;
            if (dq6Var3 != null && this.M != i2) {
                this.M = i2;
                dq6Var3.r(s55VarArr[i2], false);
            }
        }
        return v86Var;
    }

    public final void d0() {
        int i;
        int i2;
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = bm.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        dq6 dq6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        dq6Var.setVisibility(i2);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        FrameLayout frameLayout = this.N;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            ys6 ys6Var = this.S;
            if (ys6Var != null) {
                ys6Var.setUserInfo(userFull);
            }
        }
    }

    public final boolean e0() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final void f0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void g0() {
        String str;
        String str2;
        boolean z;
        int size;
        boolean z2;
        float f;
        float f2;
        int size2;
        int i;
        ys6 ys6Var = this.S;
        if (ys6Var != null && this.simpleActionBar != null) {
            int closestTab = ys6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = ki6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        f0(ki6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    f0(ki6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    f0(ki6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    f0(ki6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                f0(ki6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                f0(ki6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                f0(ki6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                f0(ki6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                f0(ki6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                f0(ki6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                oi7 L0 = oj7.s1(this.currentAccount).L0(this.e);
                                if (L0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = L0.b.size() + L0.c;
                                }
                                f0(ki6.G(size2, "Channels", new Object[0]));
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
                c8 c8Var = this.J;
                float f3 = 0.5f;
                if (c8Var != null) {
                    c8Var.setEnabled(this.S.u());
                    c8 c8Var2 = this.J;
                    if (c8Var2.isEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    c8Var2.setAlpha(f2);
                }
                c8 c8Var3 = this.I;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.S.t());
                    c8 c8Var4 = this.I;
                    if (c8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    c8Var4.setAlpha(f);
                }
                int Y = this.S.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        f0(ki6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    if (Y > 0) {
                        str2 = ki6.G(Y, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    f0(str2);
                } else {
                    if (Y > 0) {
                        str = ki6.G(Y, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    f0(str);
                }
                h0(true);
                lva lvaVar = this.s;
                if (lvaVar != null) {
                    if (Y > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    lvaVar.Y(z2, true);
                }
                o61 o61Var = this.O;
                if (o61Var != null) {
                    if (!z3 && this.V == closestTab) {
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
                        o61Var.i(ki6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        o61Var.i(ki6.M0(2131745549, null), z, true);
                    }
                    this.V = closestTab;
                }
                c8 c8Var5 = this.H;
                if (c8Var5 != null) {
                    if (Y <= 0) {
                        z4 = false;
                    }
                    c8Var5.setEnabled(z4);
                    c8 c8Var6 = this.H;
                    if (z4) {
                        f3 = 1.0f;
                    }
                    c8Var6.setAlpha(f3);
                }
            }
        }
    }

    @Override
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        if (getLastStoryViewer() != null && getLastStoryViewer().x()) {
            return getLastStoryViewer().e(navigationBarColor);
        }
        return navigationBarColor;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.S.getThemeDescriptions());
        return arrayList;
    }

    public final void h0(boolean z) {
        long j;
        String str;
        TLRPC.User user;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746276;
            if (i == 2) {
                str = ki6.M0(2131746276, null);
            } else if (i == 1) {
                ys6 ys6Var = this.S;
                if (ys6Var != null && ys6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746297;
                }
                str = ki6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = ki6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = ki6.M0(2131748014, null);
                } else if (si3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    if (a1 != null) {
                        user = getMessagesController().X1(Long.valueOf(a1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = by2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (si3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.self) {
                            str = ki6.M0(2131745541, null);
                        } else {
                            str = by2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    str = null;
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                    if (M0 != null) {
                        str = M0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = ki6.M0(2131745049, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        eva evaVar = this.simpleActionBar;
        if (z) {
            evaVar.getClass();
            f73 f73Var = f73.h;
            if (!evaVar.N()) {
                evaVar.setTitle(str2);
                return;
            } else {
                evaVar.c.f(str2, z3, 320L, f73Var);
                return;
            }
        }
        evaVar.setTitle(str2);
    }

    public final void i0(boolean z, boolean z2) {
        float f;
        this.J.setEnabled(z);
        ViewPropertyAnimator animate = this.J.animate();
        float f2 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).start();
        this.I.setEnabled(z2);
        ViewPropertyAnimator animate2 = this.I.animate();
        if (z2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).start();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.S.y0()) {
            return false;
        }
        ys6 ys6Var = this.S;
        if (ys6Var.getSelectedTab() != ys6Var.L0.getFirstTabId()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            ys6 ys6Var = this.S;
            if (ys6Var.F1) {
                if (z) {
                    ys6Var.F(false);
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
        this.T = getArguments().getInt("start_from", i);
        getNotificationCenter().b(this, uv7.G0);
        getNotificationCenter().b(this, uv7.k5);
        getNotificationCenter().b(this, uv7.c3);
        if (si3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (wlc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        lsa lsaVar = this.b;
        if (lsaVar == null) {
            lsaVar = new lsa(this);
            this.b = lsaVar;
        }
        lsaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, uv7.G0);
        getNotificationCenter().n(this, uv7.k5);
        getNotificationCenter().n(this, uv7.c3);
        sg7 sg7Var = this.R;
        if (sg7Var != null) {
            this.R = null;
            bm.f3(sg7Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
