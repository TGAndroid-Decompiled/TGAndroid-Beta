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
public final class zr6 extends e implements xqa, lo4, nu7 {
    public boolean E;
    public boolean F;
    public int G;
    public c8 H;
    public c8 I;
    public c8 J;
    public ep6 K;
    public final y45[] L;
    public int M;
    public FrameLayout N;
    public l61 O;
    public on0 P;
    public View Q;
    public pf7 R;
    public yr6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public wqa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public xta s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public zr6(Bundle bundle, wqa wqaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new y45[2];
        this.M = -1;
        this.b = wqaVar;
    }

    public static xv5 a0(zr6 zr6Var) {
        return zr6Var.mSystemInsets;
    }

    public static int b0(zr6 zr6Var) {
        return zr6Var.classGuid;
    }

    @Override
    public final List E() {
        String str;
        Activity parentActivity = getParentActivity();
        dr3 dr3Var = ska.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new ko4(str.concat(" shape detector learning debug"), new vr6(this, (byte) 1)));
    }

    @Override
    public final void R() {
        wqa wqaVar;
        yr6 yr6Var = this.S;
        if (yr6Var != null && (wqaVar = this.b) != null) {
            yr6Var.setNewMediaCounts(wqaVar.c);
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
            i = am.M(72.0f);
        } else {
            i = 0;
        }
        yr6 yr6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = era.y2;
        yr6Var.m1(oh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - am.M(6.666f), oh0.g(this.mSystemInsets.b), oh0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + am.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i3 < am.M(40.0f) && i <= 0) {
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
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 8));
        u76 u76Var = new u76((byte) 4, context, this);
        this.fragmentView = u76Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        yr6 yr6Var = new yr6(this, context, this.e, this.b, this.c, this.d, this.T, this, new xr6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = yr6Var;
        yr6Var.setOnTopPanelShiftChanged(new vr6(this, (byte) 0));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        u76Var.addView(this.S, b1f.c(-1.0f, -1));
        if (e0()) {
            xta a = this.simpleActionBar.D().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(jh6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, 2131232448, jh6.M0(2131748377, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final zr6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    feb febVar;
                    feb febVar2;
                    feb febVar3;
                    feb febVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zr6 zr6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zr6Var.S.T1(null, null);
                            if (T1 != null) {
                                zr6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zr6Var.S.U1(null, null);
                            if (U1 != null) {
                                zr6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zr6Var.E;
                            if (z2 && !zr6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zr6Var.x;
                                int i4 = -zr6Var.G;
                                zr6Var.G = i4;
                                am.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zr6Var.x;
                            boolean z3 = !z2;
                            zr6Var.E = z3;
                            c8Var2.setChecked(z3);
                            yr6 yr6Var2 = zr6Var.S;
                            boolean z4 = zr6Var.E;
                            boolean z5 = zr6Var.F;
                            mpa mpaVar = yr6Var2.f0;
                            if (mpaVar != null && (febVar2 = mpaVar.s) != null) {
                                febVar2.n = z4;
                                febVar2.o = z5;
                                febVar2.d(true);
                            }
                            yna ynaVar = yr6Var2.h0;
                            if (ynaVar != null && (febVar = ynaVar.s) != null) {
                                febVar.n = z4;
                                febVar.o = z5;
                                febVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zr6Var.F;
                            if (z6 && !zr6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zr6Var.y;
                                int i5 = -zr6Var.G;
                                zr6Var.G = i5;
                                am.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zr6Var.y;
                            boolean z7 = !z6;
                            zr6Var.F = z7;
                            c8Var4.setChecked(z7);
                            yr6 yr6Var3 = zr6Var.S;
                            boolean z8 = zr6Var.E;
                            boolean z9 = zr6Var.F;
                            mpa mpaVar2 = yr6Var3.f0;
                            if (mpaVar2 != null && (febVar4 = mpaVar2.s) != null) {
                                febVar4.n = z8;
                                febVar4.o = z9;
                                febVar4.d(true);
                            }
                            yna ynaVar2 = yr6Var3.h0;
                            if (ynaVar2 != null && (febVar3 = ynaVar2.s) != null) {
                                febVar3.n = z8;
                                febVar3.o = z9;
                                febVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zr6 zr6Var2 = this.b;
                            pf7 pf7Var = zr6Var2.R;
                            if (pf7Var != null) {
                                pf7Var.run();
                                zr6Var2.R = null;
                            }
                            e41.e();
                            if (zr6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zr6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zr6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((ca7) zr6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zr6Var2.S.F(false);
                            if (z) {
                                zr6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zr6Var2.getMessagesController().O1().q0(zr6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zr6Var2.R = new pf7(zr6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(zr6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(zr6Var2).L(2131623990, jh6.G(i3, "StorySavedTitle", new Object[0]), jh6.M0(2131744057, null), jh6.M0(2131743461, null), tb5Var).j();
                                } else {
                                    j = m41.b0(zr6Var2).J(2131623980, jh6.G(i3, "StoryArchived", new Object[0]), jh6.M0(2131743461, null), 5000, false, tb5Var).j();
                                }
                                j.w = new jn6(zr6Var2, zArr2, (byte) 4);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232449, jh6.M0(2131748376, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final zr6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    feb febVar;
                    feb febVar2;
                    feb febVar3;
                    feb febVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zr6 zr6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zr6Var.S.T1(null, null);
                            if (T1 != null) {
                                zr6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zr6Var.S.U1(null, null);
                            if (U1 != null) {
                                zr6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zr6Var.E;
                            if (z2 && !zr6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zr6Var.x;
                                int i4 = -zr6Var.G;
                                zr6Var.G = i4;
                                am.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zr6Var.x;
                            boolean z3 = !z2;
                            zr6Var.E = z3;
                            c8Var2.setChecked(z3);
                            yr6 yr6Var2 = zr6Var.S;
                            boolean z4 = zr6Var.E;
                            boolean z5 = zr6Var.F;
                            mpa mpaVar = yr6Var2.f0;
                            if (mpaVar != null && (febVar2 = mpaVar.s) != null) {
                                febVar2.n = z4;
                                febVar2.o = z5;
                                febVar2.d(true);
                            }
                            yna ynaVar = yr6Var2.h0;
                            if (ynaVar != null && (febVar = ynaVar.s) != null) {
                                febVar.n = z4;
                                febVar.o = z5;
                                febVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zr6Var.F;
                            if (z6 && !zr6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zr6Var.y;
                                int i5 = -zr6Var.G;
                                zr6Var.G = i5;
                                am.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zr6Var.y;
                            boolean z7 = !z6;
                            zr6Var.F = z7;
                            c8Var4.setChecked(z7);
                            yr6 yr6Var3 = zr6Var.S;
                            boolean z8 = zr6Var.E;
                            boolean z9 = zr6Var.F;
                            mpa mpaVar2 = yr6Var3.f0;
                            if (mpaVar2 != null && (febVar4 = mpaVar2.s) != null) {
                                febVar4.n = z8;
                                febVar4.o = z9;
                                febVar4.d(true);
                            }
                            yna ynaVar2 = yr6Var3.h0;
                            if (ynaVar2 != null && (febVar3 = ynaVar2.s) != null) {
                                febVar3.n = z8;
                                febVar3.o = z9;
                                febVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zr6 zr6Var2 = this.b;
                            pf7 pf7Var = zr6Var2.R;
                            if (pf7Var != null) {
                                pf7Var.run();
                                zr6Var2.R = null;
                            }
                            e41.e();
                            if (zr6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zr6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zr6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((ca7) zr6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zr6Var2.S.F(false);
                            if (z) {
                                zr6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zr6Var2.getMessagesController().O1().q0(zr6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zr6Var2.R = new pf7(zr6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(zr6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(zr6Var2).L(2131623990, jh6.G(i3, "StorySavedTitle", new Object[0]), jh6.M0(2131744057, null), jh6.M0(2131743461, null), tb5Var).j();
                                } else {
                                    j = m41.b0(zr6Var2).J(2131623980, jh6.G(i3, "StoryArchived", new Object[0]), jh6.M0(2131743461, null), 5000, false, tb5Var).j();
                                }
                                j.w = new jn6(zr6Var2, zArr2, (byte) 4);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232087, jh6.M0(2131752617, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            xta xtaVar = this.s;
            c8 d = xtaVar.d(6, 0, null, jh6.M0(2131748380, null), true, true, xtaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final zr6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    feb febVar;
                    feb febVar2;
                    feb febVar3;
                    feb febVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zr6 zr6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zr6Var.S.T1(null, null);
                            if (T1 != null) {
                                zr6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zr6Var.S.U1(null, null);
                            if (U1 != null) {
                                zr6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zr6Var.E;
                            if (z2 && !zr6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zr6Var.x;
                                int i4 = -zr6Var.G;
                                zr6Var.G = i4;
                                am.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zr6Var.x;
                            boolean z3 = !z2;
                            zr6Var.E = z3;
                            c8Var2.setChecked(z3);
                            yr6 yr6Var2 = zr6Var.S;
                            boolean z4 = zr6Var.E;
                            boolean z5 = zr6Var.F;
                            mpa mpaVar = yr6Var2.f0;
                            if (mpaVar != null && (febVar2 = mpaVar.s) != null) {
                                febVar2.n = z4;
                                febVar2.o = z5;
                                febVar2.d(true);
                            }
                            yna ynaVar = yr6Var2.h0;
                            if (ynaVar != null && (febVar = ynaVar.s) != null) {
                                febVar.n = z4;
                                febVar.o = z5;
                                febVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zr6Var.F;
                            if (z6 && !zr6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zr6Var.y;
                                int i5 = -zr6Var.G;
                                zr6Var.G = i5;
                                am.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zr6Var.y;
                            boolean z7 = !z6;
                            zr6Var.F = z7;
                            c8Var4.setChecked(z7);
                            yr6 yr6Var3 = zr6Var.S;
                            boolean z8 = zr6Var.E;
                            boolean z9 = zr6Var.F;
                            mpa mpaVar2 = yr6Var3.f0;
                            if (mpaVar2 != null && (febVar4 = mpaVar2.s) != null) {
                                febVar4.n = z8;
                                febVar4.o = z9;
                                febVar4.d(true);
                            }
                            yna ynaVar2 = yr6Var3.h0;
                            if (ynaVar2 != null && (febVar3 = ynaVar2.s) != null) {
                                febVar3.n = z8;
                                febVar3.o = z9;
                                febVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zr6 zr6Var2 = this.b;
                            pf7 pf7Var = zr6Var2.R;
                            if (pf7Var != null) {
                                pf7Var.run();
                                zr6Var2.R = null;
                            }
                            e41.e();
                            if (zr6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zr6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zr6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((ca7) zr6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zr6Var2.S.F(false);
                            if (z) {
                                zr6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zr6Var2.getMessagesController().O1().q0(zr6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zr6Var2.R = new pf7(zr6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(zr6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(zr6Var2).L(2131623990, jh6.G(i3, "StorySavedTitle", new Object[0]), jh6.M0(2131744057, null), jh6.M0(2131743461, null), tb5Var).j();
                                } else {
                                    j = m41.b0(zr6Var2).J(2131623980, jh6.G(i3, "StoryArchived", new Object[0]), jh6.M0(2131743461, null), 5000, false, tb5Var).j();
                                }
                                j.w = new jn6(zr6Var2, zArr2, (byte) 4);
                                return;
                            }
                            return;
                    }
                }
            });
            xta xtaVar2 = this.s;
            c8 d2 = xtaVar2.d(7, 0, null, jh6.M0(2131748379, null), true, true, xtaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final zr6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    feb febVar;
                    feb febVar2;
                    feb febVar3;
                    feb febVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zr6 zr6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zr6Var.S.T1(null, null);
                            if (T1 != null) {
                                zr6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zr6Var.S.U1(null, null);
                            if (U1 != null) {
                                zr6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zr6Var.E;
                            if (z2 && !zr6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zr6Var.x;
                                int i4 = -zr6Var.G;
                                zr6Var.G = i4;
                                am.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zr6Var.x;
                            boolean z3 = !z2;
                            zr6Var.E = z3;
                            c8Var2.setChecked(z3);
                            yr6 yr6Var2 = zr6Var.S;
                            boolean z4 = zr6Var.E;
                            boolean z5 = zr6Var.F;
                            mpa mpaVar = yr6Var2.f0;
                            if (mpaVar != null && (febVar2 = mpaVar.s) != null) {
                                febVar2.n = z4;
                                febVar2.o = z5;
                                febVar2.d(true);
                            }
                            yna ynaVar = yr6Var2.h0;
                            if (ynaVar != null && (febVar = ynaVar.s) != null) {
                                febVar.n = z4;
                                febVar.o = z5;
                                febVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zr6Var.F;
                            if (z6 && !zr6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zr6Var.y;
                                int i5 = -zr6Var.G;
                                zr6Var.G = i5;
                                am.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zr6Var.y;
                            boolean z7 = !z6;
                            zr6Var.F = z7;
                            c8Var4.setChecked(z7);
                            yr6 yr6Var3 = zr6Var.S;
                            boolean z8 = zr6Var.E;
                            boolean z9 = zr6Var.F;
                            mpa mpaVar2 = yr6Var3.f0;
                            if (mpaVar2 != null && (febVar4 = mpaVar2.s) != null) {
                                febVar4.n = z8;
                                febVar4.o = z9;
                                febVar4.d(true);
                            }
                            yna ynaVar2 = yr6Var3.h0;
                            if (ynaVar2 != null && (febVar3 = ynaVar2.s) != null) {
                                febVar3.n = z8;
                                febVar3.o = z9;
                                febVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zr6 zr6Var2 = this.b;
                            pf7 pf7Var = zr6Var2.R;
                            if (pf7Var != null) {
                                pf7Var.run();
                                zr6Var2.R = null;
                            }
                            e41.e();
                            if (zr6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zr6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < zr6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((ca7) zr6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            zr6Var2.S.F(false);
                            if (z) {
                                zr6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zr6Var2.getMessagesController().O1().q0(zr6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zr6Var2.R = new pf7(zr6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(zr6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(zr6Var2).L(2131623990, jh6.G(i3, "StorySavedTitle", new Object[0]), jh6.M0(2131744057, null), jh6.M0(2131743461, null), tb5Var).j();
                                } else {
                                    j = m41.b0(zr6Var2).J(2131623980, jh6.G(i3, "StoryArchived", new Object[0]), jh6.M0(2131743461, null), 5000, false, tb5Var).j();
                                }
                                j.w = new jn6(zr6Var2, zArr2, (byte) 4);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        y45[] y45VarArr = this.L;
        if (i3 == 1) {
            ep6 ep6Var = new ep6(context, getResourceProvider());
            this.K = ep6Var;
            ep6Var.setClipChildren(false);
            this.K.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
            y45VarArr[0] = y45.c(context, getResourceProvider(), x45.S, 2131746309);
            y45VarArr[1] = y45.c(context, getResourceProvider(), x45.T, 2131746285);
            for (int i4 = 0; i4 < y45VarArr.length; i4++) {
                y45VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 12));
                this.K.addView(y45VarArr[i4]);
                this.K.j(y45VarArr[i4], true, false);
            }
            oh0Var = baseSimpleGlass;
            rm0 c = oh0Var.c.c(this.K, o2e.g(getResourceProvider()), false);
            zr8.r(c, am.M(28.0f), 7.666f);
            this.K.setBackground(c);
            u76Var.addView(this.K, b1f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(am.M(16.0f), am.M(8.0f), am.M(16.0f), am.M(8.0f));
            l61 l61Var = new l61(getResourceProvider(), context, true);
            this.O = l61Var;
            l61Var.i(jh6.M0(2131745565, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final zr6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    feb febVar;
                    feb febVar2;
                    feb febVar3;
                    feb febVar4;
                    boolean z;
                    int i32;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    zr6 zr6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = zr6Var.S.T1(null, null);
                            if (T1 != null) {
                                zr6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = zr6Var.S.U1(null, null);
                            if (U1 != null) {
                                zr6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = zr6Var.E;
                            if (z2 && !zr6Var.F) {
                                gy0Var.a();
                                c8 c8Var = zr6Var.x;
                                int i42 = -zr6Var.G;
                                zr6Var.G = i42;
                                am.D3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = zr6Var.x;
                            boolean z3 = !z2;
                            zr6Var.E = z3;
                            c8Var2.setChecked(z3);
                            yr6 yr6Var2 = zr6Var.S;
                            boolean z4 = zr6Var.E;
                            boolean z5 = zr6Var.F;
                            mpa mpaVar = yr6Var2.f0;
                            if (mpaVar != null && (febVar2 = mpaVar.s) != null) {
                                febVar2.n = z4;
                                febVar2.o = z5;
                                febVar2.d(true);
                            }
                            yna ynaVar = yr6Var2.h0;
                            if (ynaVar != null && (febVar = ynaVar.s) != null) {
                                febVar.n = z4;
                                febVar.o = z5;
                                febVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = zr6Var.F;
                            if (z6 && !zr6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = zr6Var.y;
                                int i5 = -zr6Var.G;
                                zr6Var.G = i5;
                                am.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = zr6Var.y;
                            boolean z7 = !z6;
                            zr6Var.F = z7;
                            c8Var4.setChecked(z7);
                            yr6 yr6Var3 = zr6Var.S;
                            boolean z8 = zr6Var.E;
                            boolean z9 = zr6Var.F;
                            mpa mpaVar2 = yr6Var3.f0;
                            if (mpaVar2 != null && (febVar4 = mpaVar2.s) != null) {
                                febVar4.n = z8;
                                febVar4.o = z9;
                                febVar4.d(true);
                            }
                            yna ynaVar2 = yr6Var3.h0;
                            if (ynaVar2 != null && (febVar3 = ynaVar2.s) != null) {
                                febVar3.n = z8;
                                febVar3.o = z9;
                                febVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            zr6 zr6Var2 = this.b;
                            pf7 pf7Var = zr6Var2.R;
                            if (pf7Var != null) {
                                pf7Var.run();
                                zr6Var2.R = null;
                            }
                            e41.e();
                            if (zr6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (zr6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < zr6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((ca7) zr6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            zr6Var2.S.F(false);
                            if (z) {
                                zr6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                zr6Var2.getMessagesController().O1().q0(zr6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zr6Var2.R = new pf7(zr6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(zr6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(zr6Var2).L(2131623990, jh6.G(i32, "StorySavedTitle", new Object[0]), jh6.M0(2131744057, null), jh6.M0(2131743461, null), tb5Var).j();
                                } else {
                                    j = m41.b0(zr6Var2).J(2131623980, jh6.G(i32, "StoryArchived", new Object[0]), jh6.M0(2131743461, null), 5000, false, tb5Var).j();
                                }
                                j.w = new jn6(zr6Var2, zArr2, (byte) 4);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, b1f.c(56.0f, -1));
            this.N.setVisibility(4);
            u76Var.addView(this.N, b1f.e(-1, 72, 80));
            this.P = new on0(0, new cp6(this, (byte) 1), r63.h, 320L, false);
            setBulletinDelegate(new cz(this, (byte) 13));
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
        ep6 ep6Var2 = this.K;
        if (ep6Var2 != null) {
            childCount = u76Var.indexOfChild(ep6Var2);
        } else {
            childCount = u76Var.getChildCount();
        }
        u76Var.addView(view4, childCount, b1f.e(-1, 0, 80));
        oh0Var.k(u76Var, this.simpleActionBar, getResourceProvider());
        oh0Var.p = new nh0(this, u76Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        h0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(jh6.H(' ', "FoundStories", i));
        }
        c0();
        g0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            ep6 ep6Var3 = this.K;
            if (ep6Var3 != null && this.M != i2) {
                this.M = i2;
                ep6Var3.r(y45VarArr[i2], false);
            }
        }
        return u76Var;
    }

    public final void d0() {
        int i;
        int i2;
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = am.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        ep6 ep6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ep6Var.setVisibility(i2);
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
        if (i == ru7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            yr6 yr6Var = this.S;
            if (yr6Var != null) {
                yr6Var.setUserInfo(userFull);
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
        yr6 yr6Var = this.S;
        if (yr6Var != null && this.simpleActionBar != null) {
            int closestTab = yr6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = jh6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        f0(jh6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    f0(jh6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    f0(jh6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    f0(jh6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                f0(jh6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                f0(jh6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                f0(jh6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                f0(jh6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                f0(jh6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                f0(jh6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                lh7 L0 = li7.s1(this.currentAccount).L0(this.e);
                                if (L0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = L0.b.size() + L0.c;
                                }
                                f0(jh6.G(size2, "Channels", new Object[0]));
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
                        f0(jh6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    if (Y > 0) {
                        str2 = jh6.G(Y, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    f0(str2);
                } else {
                    if (Y > 0) {
                        str = jh6.G(Y, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    f0(str);
                }
                h0(true);
                xta xtaVar = this.s;
                if (xtaVar != null) {
                    if (Y > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xtaVar.Y(z2, true);
                }
                l61 l61Var = this.O;
                if (l61Var != null) {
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
                        l61Var.i(jh6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        l61Var.i(jh6.M0(2131745565, null), z, true);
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
            int i2 = 2131746292;
            if (i == 2) {
                str = jh6.M0(2131746292, null);
            } else if (i == 1) {
                yr6 yr6Var = this.S;
                if (yr6Var != null && yr6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746313;
                }
                str = jh6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = jh6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = jh6.M0(2131748030, null);
                } else if (fi3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    if (a1 != null) {
                        user = getMessagesController().X1(Long.valueOf(a1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = px2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (fi3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.self) {
                            str = jh6.M0(2131745557, null);
                        } else {
                            str = px2.m(0, X1.first_name, X1.last_name);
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
                    str = jh6.M0(2131745065, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        qta qtaVar = this.simpleActionBar;
        if (z) {
            qtaVar.getClass();
            r63 r63Var = r63.h;
            if (!qtaVar.N()) {
                qtaVar.setTitle(str2);
                return;
            } else {
                qtaVar.c.e(str2, z3, 320L, r63Var);
                return;
            }
        }
        qtaVar.setTitle(str2);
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
        yr6 yr6Var = this.S;
        if (yr6Var.getSelectedTab() != yr6Var.L0.getFirstTabId()) {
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
            yr6 yr6Var = this.S;
            if (yr6Var.F1) {
                if (z) {
                    yr6Var.F(false);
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
        getNotificationCenter().b(this, ru7.G0);
        getNotificationCenter().b(this, ru7.k5);
        getNotificationCenter().b(this, ru7.c3);
        if (fi3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (rjc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        wqa wqaVar = this.b;
        if (wqaVar == null) {
            wqaVar = new wqa(this);
            this.b = wqaVar;
        }
        wqaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.G0);
        getNotificationCenter().n(this, ru7.k5);
        getNotificationCenter().n(this, ru7.c3);
        pf7 pf7Var = this.R;
        if (pf7Var != null) {
            this.R = null;
            am.f3(pf7Var);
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
