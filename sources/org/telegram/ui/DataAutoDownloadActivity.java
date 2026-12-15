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
    public final kt3 E;
    public final kt3 F;
    public final kt3 G;
    public final kt3 H;
    public final kt3 I;
    public boolean J;
    public final String K;
    public final String L;
    public t82 a;
    private int autoDownloadRow;
    public gg9 b;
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
        kt3 kt3Var = lt3.q(this.currentAccount).K;
        this.E = kt3Var;
        kt3 kt3Var2 = lt3.q(this.currentAccount).L;
        this.F = kt3Var2;
        kt3 kt3Var3 = lt3.q(this.currentAccount).M;
        this.G = kt3Var3;
        if (i == 0) {
            this.e = lt3.q(this.currentAccount).Q;
            this.H = lt3.q(this.currentAccount).N;
            this.I = kt3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = lt3.q(i2).R;
            this.H = lt3.q(this.currentAccount).O;
            this.I = kt3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = lt3.q(i2).S;
        this.H = lt3.q(this.currentAccount).P;
        this.I = kt3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.H6));
        hashSet.add(Integer.valueOf(gyb.G6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.a6));
        hashSet.add(Integer.valueOf(gyb.Y5));
        hashSet.add(Integer.valueOf(gyb.Z5));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ki6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ki6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ki6.M0(2131753808, null));
        }
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 9));
        this.a = new t82(this, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ve3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new qb6(1, false));
        frameLayout.addView(this.b, l3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ow2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.b, 16, new Class[]{yl5.class, fx7.class, swa.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.I6));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.J6));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.K6));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.L6));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.M6));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.N6));
        arrayList.add(new kzb(this.b, 0, new Class[]{fx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.G6));
        arrayList.add(new kzb(this.b, 0, new Class[]{fx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        kt3 kt3Var = this.E;
        arrayList.add(kt3Var);
        kt3 kt3Var2 = this.F;
        arrayList.add(kt3Var2);
        kt3 kt3Var3 = this.G;
        arrayList.add(kt3Var3);
        kt3 kt3Var4 = this.H;
        if (!kt3Var4.a(kt3Var) && !kt3Var4.a(kt3Var2) && !kt3Var4.a(kt3Var3)) {
            arrayList.add(kt3Var4);
        }
        Collections.sort(arrayList, new v23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !kt3Var4.a(kt3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !kt3Var4.a(kt3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !kt3Var4.a(kt3Var3))) {
                    this.d = arrayList.indexOf(kt3Var4);
                } else {
                    this.d = arrayList.indexOf(kt3Var3);
                }
            } else {
                this.d = arrayList.indexOf(kt3Var2);
            }
        } else {
            this.d = arrayList.indexOf(kt3Var);
        }
        gg9 gg9Var = this.b;
        if (gg9Var != null) {
            hh9 M = gg9Var.M(this.usageProgressRow);
            if (M != null) {
                View view = M.a;
                if (view instanceof swa) {
                    s0((swa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        o0();
        t0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J) {
            lt3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.f();
        }
    }

    public final void p0(bvb bvbVar, bvb[] bvbVarArr, int i, rs6[] rs6VarArr, evb[] evbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            bvbVar.setChecked(!bvbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < bvbVarArr.length) {
                    if (bvbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && rs6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                rs6VarArr[0].a(arrayList, z);
                if (rs6VarArr[0].getSize() > 2097152) {
                    evbVarArr[0].e(arrayList, z);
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

    public final void q0(bvb[] bvbVarArr, int i, rs6[] rs6VarArr, int i2, evb[] evbVarArr, int i3, String str, String str2, ekd ekdVar, View view) {
        int i4 = this.e;
        kt3 kt3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                kt3Var.c(this.E);
            } else if (i4 == 1) {
                kt3Var.c(this.F);
            } else if (i4 == 2) {
                kt3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (bvbVarArr[i5].b.h) {
                int[] iArr = kt3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = kt3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        rs6 rs6Var = rs6VarArr[0];
        if (rs6Var != null) {
            rs6Var.getSize();
            kt3Var.b[i2] = (int) rs6VarArr[0].getSize();
        }
        evb evbVar = evbVarArr[0];
        if (evbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = evbVar.e;
            if (i3 == i6) {
                kt3Var.c = r9.h;
            } else {
                kt3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = oj7.s1(this.currentAccount).a4.edit();
        edit.putString(str, kt3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            lt3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            lt3.q(i7).R = this.e;
        } else {
            lt3.q(i7).S = this.e;
        }
        edit.commit();
        ((vy0) ekdVar.a).w0.run();
        hh9 I = this.b.I(view);
        if (I != null) {
            this.h = true;
            this.a.t(I, i3);
            this.h = false;
        }
        lt3.q(this.currentAccount).g();
        this.J = true;
        o0();
    }

    public final void r0(float f, int i, final View view) {
        int i2;
        kt3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        hh9 V;
        final evb[] evbVarArr;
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
        kt3 kt3Var = this.G;
        kt3 kt3Var2 = this.F;
        kt3 kt3Var3 = this.E;
        int i10 = this.f;
        kt3 kt3Var4 = this.H;
        cyb cybVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    kt3Var4.c(kt3Var3);
                } else if (i11 == 1) {
                    kt3Var4.c(kt3Var2);
                } else if (i11 == 2) {
                    kt3Var4.c(kt3Var);
                }
            }
            evb evbVar = (evb) view;
            boolean z8 = evbVar.e.h;
            if (!z8 && kt3Var4.g) {
                System.arraycopy(this.I.a, 0, kt3Var4.a, 0, 4);
            } else {
                kt3Var4.g = !kt3Var4.g;
            }
            if (kt3Var4.g) {
                i6 = gyb.Z5;
            } else {
                i6 = gyb.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (kt3Var4.g) {
                i7 = gyb.Z5;
            } else {
                i7 = gyb.Y5;
            }
            evbVar.b(gyb.v0(null, i7, false), z9);
            t0();
            boolean z10 = kt3Var4.g;
            t82 t82Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                t82Var.p(i12, 9);
            } else {
                t82Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = oj7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, kt3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                lt3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                lt3.q(i13).R = this.e;
            } else {
                lt3.q(i13).S = this.e;
            }
            edit.commit();
            evbVar.setChecked(z9);
            lt3.q(this.currentAccount).g();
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
            final int x = lt3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = lt3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = lt3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = lt3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            fx7 fx7Var = (fx7) view;
            boolean z11 = fx7Var.e.h;
            if (i8 != this.storiesRow && ((!ki6.a0 || f > bm.M(76.0f)) && (ki6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final ekd ekdVar = new ekd(getParentActivity(), (cyb) null);
                Object obj = ekdVar.a;
                vy0 vy0Var = (vy0) obj;
                vy0Var.t0 = false;
                vy0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((vy0) obj).N = linearLayout;
                yl5 yl5Var = new yl5(getParentActivity(), gyb.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    yl5Var.setText(ki6.M0(2131753801, null));
                } else if (i8 == this.videosRow) {
                    yl5Var.setText(ki6.M0(2131753790, null));
                } else {
                    yl5Var.setText(ki6.M0(2131753822, null));
                }
                linearLayout.addView(yl5Var, l3f.c(-2.0f, -1));
                rs6[] rs6VarArr = new rs6[1];
                evb[] evbVarArr2 = new evb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                bvb[] bvbVarArr = new bvb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = ki6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    rs6[] rs6VarArr2 = rs6VarArr;
                    izb.X(textView, gyb.d5, cybVar);
                    ft8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (ki6.a0) {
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
                    frameLayout.addView(textView, l3f.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, l3f.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    bvbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = ki6.M0(2131753762, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = ki6.M0(2131753760, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = ki6.M0(2131753761, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = ki6.M0(2131753763, null);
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
                    bvbVarArr[i16].setBackgroundDrawable(gyb.K0(false));
                    a32 a32Var = bvbVarArr[i16];
                    kt3 kt3Var5 = o;
                    int i18 = i8;
                    bvb[] bvbVarArr2 = bvbVarArr;
                    g93 g93Var = new g93(this, (bvb) frameLayout, bvbVarArr2, i18, rs6VarArr2, evbVarArr2, animatorSetArr);
                    i8 = i18;
                    a32Var.setOnClickListener(g93Var);
                    linearLayout.addView(bvbVarArr2[i16], l3f.c(50.0f, -1));
                    i16++;
                    o = kt3Var5;
                    bvbVarArr = bvbVarArr2;
                    rs6VarArr = rs6VarArr2;
                    i15 = 4;
                    cybVar = null;
                }
                kt3 kt3Var6 = o;
                final rs6[] rs6VarArr3 = rs6VarArr;
                final bvb[] bvbVarArr3 = bvbVarArr;
                if (i8 != this.photosRow) {
                    qvb qvbVar = new qvb(getParentActivity());
                    i93 i93Var = new i93(this, getParentActivity(), i8, qvbVar, evbVarArr2, animatorSetArr);
                    evb[] evbVarArr3 = evbVarArr2;
                    rs6VarArr3[0] = i93Var;
                    i93Var.setSize(kt3Var6.b[x]);
                    linearLayout.addView(rs6VarArr3[0], l3f.o(-1, 50));
                    View evbVar2 = new evb(21, null, getParentActivity(), true);
                    evbVarArr3[0] = evbVar2;
                    linearLayout.addView(evbVar2, l3f.o(-1, 48));
                    evbVarArr3[0].setOnClickListener(new x81(evbVarArr3, (byte) 26));
                    izb.h(gyb.U6, null, qvbVar);
                    linearLayout.addView(qvbVar, l3f.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        rs6VarArr3[0].setText(ki6.M0(2131753817, null));
                        evbVarArr3[0].f(ki6.M0(2131753797, null), kt3Var6.c, false);
                        qvbVar.setText(ki6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(kt3Var6.b[x], false, false)));
                        kt3Var6 = kt3Var6;
                        evbVarArr = evbVarArr3;
                    } else {
                        rs6VarArr3[0].setText(ki6.M0(2131753818, null));
                        evbVarArr3[0].f(ki6.M0(2131753799, null), kt3Var6.d, false);
                        qvbVar.setText(ki6.M0(2131753798, null));
                        evbVarArr = evbVarArr3;
                    }
                } else {
                    rs6VarArr3[0] = null;
                    evbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    izb.h(gyb.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    evbVarArr = evbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (bvbVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            rs6VarArr3[0].a(null, false);
                            evbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (kt3Var6.b[x] <= 2097152) {
                        evbVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                linearLayout.addView(frameLayout2, l3f.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = gyb.h5;
                izb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(bm.o());
                textView2.setText(ki6.M0(2131752564, null).toUpperCase());
                textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                frameLayout2.addView(textView2, l3f.e(-2, 36, 51));
                textView2.setOnClickListener(new x81(ekdVar, (byte) 27));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                izb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(bm.o());
                textView3.setText(ki6.M0(2131745586, null).toUpperCase());
                textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                frameLayout2.addView(textView3, l3f.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.q0(bvbVarArr3, i22, rs6VarArr3, x, evbVarArr, i21, str3, str4, ekdVar, view);
                    }
                });
                showDialog((vy0) obj);
                return;
            }
            kt3 kt3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    kt3Var4.c(kt3Var3);
                } else if (i24 == 1) {
                    kt3Var4.c(kt3Var2);
                } else if (i24 == 2) {
                    kt3Var4.c(kt3Var);
                }
            }
            if (i8 == this.storiesRow) {
                kt3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < kt3Var4.a.length) {
                        if ((kt3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = kt3Var4.a;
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
            SharedPreferences.Editor edit2 = oj7.s1(this.currentAccount).a4.edit();
            edit2.putString(str5, kt3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                lt3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    lt3.q(i27).R = this.e;
                } else {
                    lt3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            fx7Var.setChecked(z11 ^ z2);
            gg9 gg9Var = this.b;
            View H = gg9Var.H(view);
            if (H == null) {
                V = null;
            } else {
                V = gg9Var.V(H);
            }
            if (V != null) {
                this.a.t(V, i8);
            }
            lt3.q(this.currentAccount).g();
            this.J = true;
            o0();
        }
    }

    public final void s0(swa swaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            kt3 kt3Var = (kt3) arrayList.get(i);
            if (kt3Var == this.E) {
                strArr[i] = ki6.M0(2131753819, null);
            } else if (kt3Var == this.F) {
                strArr[i] = ki6.M0(2131753815, null);
            } else if (kt3Var == this.G) {
                strArr[i] = ki6.M0(2131753820, null);
            } else {
                strArr[i] = ki6.M0(2131753826, null);
            }
        }
        swaVar.b(this.d, null, strArr);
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
