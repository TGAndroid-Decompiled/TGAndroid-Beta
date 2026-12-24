package org.telegram.ui;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final nt3 E;
    public final nt3 F;
    public final nt3 G;
    public final nt3 H;
    public final nt3 I;
    public boolean J;
    public final String K;
    public final String L;
    public o82 a;
    private int autoDownloadRow;
    public bi9 b;
    public final ArrayList c;
    public int d;
    public int e;
    public final int f;
    private int filesRow;
    public boolean h;
    public boolean n;
    private int photosRow;
    public int r;
    public int s;
    private int storiesRow;
    private int usageProgressRow;
    private int videosRow;
    public int w;
    public int x;
    public int y;

    public DataAutoDownloadActivity(int i) {
        super(null);
        this.c = new ArrayList();
        this.d = 1;
        this.f = i;
        nt3 nt3Var = ot3.q(this.currentAccount).K;
        this.E = nt3Var;
        nt3 nt3Var2 = ot3.q(this.currentAccount).L;
        this.F = nt3Var2;
        nt3 nt3Var3 = ot3.q(this.currentAccount).M;
        this.G = nt3Var3;
        if (i == 0) {
            this.e = ot3.q(this.currentAccount).Q;
            this.H = ot3.q(this.currentAccount).N;
            this.I = nt3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ot3.q(i2).R;
            this.H = ot3.q(this.currentAccount).O;
            this.I = nt3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = ot3.q(i2).S;
        this.H = ot3.q(this.currentAccount).P;
        this.I = nt3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.H6));
        hashSet.add(Integer.valueOf(p0c.G6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.a6));
        hashSet.add(Integer.valueOf(p0c.Y5));
        hashSet.add(Integer.valueOf(p0c.Z5));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(wi6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(wi6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(wi6.M0(2131753808, null));
        }
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 9));
        this.a = new o82(this, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((qe3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new cc6(1, false));
        frameLayout.addView(this.b, o6f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 16, new Class[]{jm5.class, iy7.class, rya.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.I6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.J6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.K6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.L6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.M6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.N6));
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        nt3 nt3Var = this.E;
        arrayList.add(nt3Var);
        nt3 nt3Var2 = this.F;
        arrayList.add(nt3Var2);
        nt3 nt3Var3 = this.G;
        arrayList.add(nt3Var3);
        nt3 nt3Var4 = this.H;
        if (!nt3Var4.a(nt3Var) && !nt3Var4.a(nt3Var2) && !nt3Var4.a(nt3Var3)) {
            arrayList.add(nt3Var4);
        }
        Collections.sort(arrayList, new t23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !nt3Var4.a(nt3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !nt3Var4.a(nt3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !nt3Var4.a(nt3Var3))) {
                    this.d = arrayList.indexOf(nt3Var4);
                } else {
                    this.d = arrayList.indexOf(nt3Var3);
                }
            } else {
                this.d = arrayList.indexOf(nt3Var2);
            }
        } else {
            this.d = arrayList.indexOf(nt3Var);
        }
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            cj9 N = bi9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof rya) {
                    s0((rya) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        n0();
        t0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J) {
            ot3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.a;
        if (o82Var != null) {
            o82Var.f();
        }
    }

    public final void p0(hxb hxbVar, hxb[] hxbVarArr, int i, ut6[] ut6VarArr, kxb[] kxbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            hxbVar.setChecked(!hxbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < hxbVarArr.length) {
                    if (hxbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && ut6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                ut6VarArr[0].a(arrayList, z);
                if (ut6VarArr[0].getSize() > 2097152) {
                    kxbVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new zi2(animatorSetArr, (byte) 5));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void q0(hxb[] hxbVarArr, int i, ut6[] ut6VarArr, int i2, kxb[] kxbVarArr, int i3, String str, String str2, mnd mndVar, View view) {
        int i4 = this.e;
        nt3 nt3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                nt3Var.c(this.E);
            } else if (i4 == 1) {
                nt3Var.c(this.F);
            } else if (i4 == 2) {
                nt3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (hxbVarArr[i5].b.h) {
                int[] iArr = nt3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = nt3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        ut6 ut6Var = ut6VarArr[0];
        if (ut6Var != null) {
            ut6Var.getSize();
            nt3Var.b[i2] = (int) ut6VarArr[0].getSize();
        }
        kxb kxbVar = kxbVarArr[0];
        if (kxbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = kxbVar.e;
            if (i3 == i6) {
                nt3Var.c = r9.h;
            } else {
                nt3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).a4.edit();
        edit.putString(str, nt3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ot3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            ot3.q(i7).R = this.e;
        } else {
            ot3.q(i7).S = this.e;
        }
        edit.commit();
        ((ry0) mndVar.b).w0.run();
        cj9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        ot3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    public final void r0(float f, int i, final View view) {
        int i2;
        nt3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        cj9 W;
        final kxb[] kxbVarArr;
        ?? r12;
        ArrayList arrayList;
        int i3;
        int i4;
        float f2;
        float f3;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        int i7;
        int i8 = i;
        int i9 = this.autoDownloadRow;
        nt3 nt3Var = this.G;
        nt3 nt3Var2 = this.F;
        nt3 nt3Var3 = this.E;
        int i10 = this.f;
        nt3 nt3Var4 = this.H;
        k0c k0cVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    nt3Var4.c(nt3Var3);
                } else if (i11 == 1) {
                    nt3Var4.c(nt3Var2);
                } else if (i11 == 2) {
                    nt3Var4.c(nt3Var);
                }
            }
            kxb kxbVar = (kxb) view;
            boolean z8 = kxbVar.e.h;
            if (!z8 && nt3Var4.g) {
                System.arraycopy(this.I.a, 0, nt3Var4.a, 0, 4);
            } else {
                nt3Var4.g = !nt3Var4.g;
            }
            if (nt3Var4.g) {
                i6 = p0c.Z5;
            } else {
                i6 = p0c.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (nt3Var4.g) {
                i7 = p0c.Z5;
            } else {
                i7 = p0c.Y5;
            }
            kxbVar.b(p0c.v0(null, i7, false), z9);
            t0();
            boolean z10 = nt3Var4.g;
            o82 o82Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                o82Var.p(i12, 9);
            } else {
                o82Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = pk7.u1(this.currentAccount).a4.edit();
            edit.putString(this.K, nt3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                ot3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                ot3.q(i13).R = this.e;
            } else {
                ot3.q(i13).S = this.e;
            }
            edit.commit();
            kxbVar.setChecked(z9);
            ot3.q(this.currentAccount).g();
            this.J = true;
        } else if ((i8 == this.photosRow || i8 == this.videosRow || i8 == this.filesRow || i8 == this.storiesRow) && view.isEnabled()) {
            if (i8 == this.photosRow) {
                i2 = 1;
            } else if (i8 == this.videosRow) {
                i2 = 4;
            } else if (i8 == this.storiesRow) {
                i2 = -1;
            } else {
                i2 = 8;
            }
            final int x = ot3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = ot3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = ot3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ot3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            iy7 iy7Var = (iy7) view;
            boolean z11 = iy7Var.e.h;
            if (i8 != this.storiesRow && ((!wi6.a0 || f > bm.M(76.0f)) && (wi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final mnd mndVar = new mnd(getParentActivity(), (k0c) null);
                Object obj = mndVar.b;
                ry0 ry0Var = (ry0) obj;
                ry0Var.t0 = false;
                ry0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((ry0) obj).N = linearLayout;
                jm5 jm5Var = new jm5(getParentActivity(), p0c.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    jm5Var.setText(wi6.M0(2131753801, null));
                } else if (i8 == this.videosRow) {
                    jm5Var.setText(wi6.M0(2131753790, null));
                } else {
                    jm5Var.setText(wi6.M0(2131753822, null));
                }
                linearLayout.addView(jm5Var, o6f.c(-2.0f, -1));
                ut6[] ut6VarArr = new ut6[1];
                kxb[] kxbVarArr2 = new kxb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                hxb[] hxbVarArr = new hxb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = wi6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    ut6[] ut6VarArr2 = ut6VarArr;
                    r1c.X(textView, p0c.d5, k0cVar);
                    vu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (wi6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    if (z12) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i17 = i4 | 48;
                    if (z12) {
                        f2 = 66.0f;
                    } else {
                        f2 = 21.0f;
                    }
                    if (z12) {
                        f3 = 21.0f;
                    } else {
                        f3 = 66.0f;
                    }
                    frameLayout.addView(textView, o6f.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
                    CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                    frameLayout.b = checkBoxSquare;
                    checkBoxSquare.setDuplicateParentStateEnabled(false);
                    checkBoxSquare.setFocusable(false);
                    checkBoxSquare.setFocusableInTouchMode(false);
                    checkBoxSquare.setClickable(false);
                    if (z12) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    frameLayout.addView(checkBoxSquare, o6f.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    hxbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = wi6.M0(2131753762, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = wi6.M0(2131753760, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = wi6.M0(2131753761, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = wi6.M0(2131753763, null);
                        if ((o.a[3] & i2) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i8 != this.photosRow) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        frameLayout.a(M04, z3, z4);
                    }
                    hxbVarArr[i16].setBackgroundDrawable(p0c.L0(false));
                    a34 a34Var = hxbVarArr[i16];
                    nt3 nt3Var5 = o;
                    int i18 = i8;
                    hxb[] hxbVarArr2 = hxbVarArr;
                    b93 b93Var = new b93(this, (hxb) frameLayout, hxbVarArr2, i18, ut6VarArr2, kxbVarArr2, animatorSetArr);
                    i8 = i18;
                    a34Var.setOnClickListener(b93Var);
                    linearLayout.addView(hxbVarArr2[i16], o6f.c(50.0f, -1));
                    i16++;
                    o = nt3Var5;
                    hxbVarArr = hxbVarArr2;
                    ut6VarArr = ut6VarArr2;
                    i15 = 4;
                    k0cVar = null;
                }
                nt3 nt3Var6 = o;
                final ut6[] ut6VarArr3 = ut6VarArr;
                final hxb[] hxbVarArr3 = hxbVarArr;
                if (i8 != this.photosRow) {
                    wxb wxbVar = new wxb(getParentActivity());
                    d93 d93Var = new d93(this, getParentActivity(), i8, wxbVar, kxbVarArr2, animatorSetArr);
                    kxb[] kxbVarArr3 = kxbVarArr2;
                    ut6VarArr3[0] = d93Var;
                    d93Var.setSize(nt3Var6.b[x]);
                    linearLayout.addView(ut6VarArr3[0], o6f.o(-1, 50));
                    View kxbVar2 = new kxb(21, null, getParentActivity(), true);
                    kxbVarArr3[0] = kxbVar2;
                    linearLayout.addView(kxbVar2, o6f.o(-1, 48));
                    kxbVarArr3[0].setOnClickListener(new u81(kxbVarArr3, (byte) 26));
                    r1c.h(p0c.U6, null, wxbVar);
                    linearLayout.addView(wxbVar, o6f.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        ut6VarArr3[0].setText(wi6.M0(2131753817, null));
                        kxbVarArr3[0].f(wi6.M0(2131753797, null), nt3Var6.c, false);
                        wxbVar.setText(wi6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(nt3Var6.b[x], false, false)));
                        nt3Var6 = nt3Var6;
                        kxbVarArr = kxbVarArr3;
                    } else {
                        ut6VarArr3[0].setText(wi6.M0(2131753818, null));
                        kxbVarArr3[0].f(wi6.M0(2131753799, null), nt3Var6.d, false);
                        wxbVar.setText(wi6.M0(2131753798, null));
                        kxbVarArr = kxbVarArr3;
                    }
                } else {
                    ut6VarArr3[0] = null;
                    kxbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    r1c.h(p0c.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    kxbVarArr = kxbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (hxbVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            ut6VarArr3[0].a(null, false);
                            kxbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (nt3Var6.b[x] <= 2097152) {
                        kxbVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                linearLayout.addView(frameLayout2, o6f.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = p0c.h5;
                r1c.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(bm.o());
                textView2.setText(wi6.M0(2131752564, null).toUpperCase());
                textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                frameLayout2.addView(textView2, o6f.e(-2, 36, 51));
                textView2.setOnClickListener(new u81(mndVar, (byte) 27));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                r1c.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(bm.o());
                textView3.setText(wi6.M0(2131745536, null).toUpperCase());
                textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                frameLayout2.addView(textView3, o6f.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.q0(hxbVarArr3, i22, ut6VarArr3, x, kxbVarArr, i21, str3, str4, mndVar, view);
                    }
                });
                showDialog((ry0) obj);
                return;
            }
            nt3 nt3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    nt3Var4.c(nt3Var3);
                } else if (i24 == 1) {
                    nt3Var4.c(nt3Var2);
                } else if (i24 == 2) {
                    nt3Var4.c(nt3Var);
                }
            }
            if (i8 == this.storiesRow) {
                nt3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < nt3Var4.a.length) {
                        if ((nt3Var7.a[i25] & i23) != 0) {
                            z = true;
                            break;
                        }
                        i25++;
                    } else {
                        z = false;
                        break;
                    }
                }
                int i26 = 0;
                while (true) {
                    int[] iArr = nt3Var4.a;
                    if (i26 >= iArr.length) {
                        break;
                    }
                    if (z11) {
                        iArr[i26] = iArr[i26] & (~i23);
                    } else if (!z) {
                        iArr[i26] = iArr[i26] | i23;
                    }
                    i26++;
                }
            }
            SharedPreferences.Editor edit2 = pk7.u1(this.currentAccount).a4.edit();
            edit2.putString(str5, nt3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                ot3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    ot3.q(i27).R = this.e;
                } else {
                    ot3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            iy7Var.setChecked(z11 ^ z2);
            bi9 bi9Var = this.b;
            View I = bi9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = bi9Var.W(I);
            }
            if (W != null) {
                this.a.t(W, i8);
            }
            ot3.q(this.currentAccount).g();
            this.J = true;
            n0();
        }
    }

    public final void s0(rya ryaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            nt3 nt3Var = (nt3) arrayList.get(i);
            if (nt3Var == this.E) {
                strArr[i] = wi6.M0(2131753819, null);
            } else if (nt3Var == this.F) {
                strArr[i] = wi6.M0(2131753815, null);
            } else if (nt3Var == this.G) {
                strArr[i] = wi6.M0(2131753820, null);
            } else {
                strArr[i] = wi6.M0(2131753826, null);
            }
        }
        ryaVar.b(this.d, null, strArr);
    }

    public final void t0() {
        this.autoDownloadRow = 0;
        this.y = 2;
        this.n = true;
        if (this.H.g) {
            this.r = 2;
            this.usageProgressRow = 3;
            this.s = 4;
            this.w = 5;
            this.photosRow = 6;
            this.videosRow = 7;
            this.filesRow = 8;
            this.storiesRow = 9;
            this.y = 11;
            this.x = 10;
            return;
        }
        this.r = -1;
        this.usageProgressRow = -1;
        this.s = -1;
        this.w = -1;
        this.photosRow = -1;
        this.videosRow = -1;
        this.filesRow = -1;
        this.storiesRow = -1;
        this.x = -1;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
