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
    public final ht3 E;
    public final ht3 F;
    public final ht3 G;
    public final ht3 H;
    public final ht3 I;
    public boolean J;
    public final String K;
    public final String L;
    public t82 a;
    private int autoDownloadRow;
    public ag9 b;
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
        ht3 ht3Var = it3.q(this.currentAccount).K;
        this.E = ht3Var;
        ht3 ht3Var2 = it3.q(this.currentAccount).L;
        this.F = ht3Var2;
        ht3 ht3Var3 = it3.q(this.currentAccount).M;
        this.G = ht3Var3;
        if (i == 0) {
            this.e = it3.q(this.currentAccount).Q;
            this.H = it3.q(this.currentAccount).N;
            this.I = ht3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = it3.q(i2).R;
            this.H = it3.q(this.currentAccount).O;
            this.I = ht3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = it3.q(i2).S;
        this.H = it3.q(this.currentAccount).P;
        this.I = ht3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.H6));
        hashSet.add(Integer.valueOf(vxb.G6));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.a6));
        hashSet.add(Integer.valueOf(vxb.Y5));
        hashSet.add(Integer.valueOf(vxb.Z5));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(fi6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(fi6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(fi6.M0(2131753808, null));
        }
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 9));
        this.a = new t82(this, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ve3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new lb6(1, false));
        frameLayout.addView(this.b, x2f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ow2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 16, new Class[]{tl5.class, zw7.class, mwa.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.I6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.J6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.K6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.L6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.M6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.N6));
        arrayList.add(new zyb(this.b, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.b, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ht3 ht3Var = this.E;
        arrayList.add(ht3Var);
        ht3 ht3Var2 = this.F;
        arrayList.add(ht3Var2);
        ht3 ht3Var3 = this.G;
        arrayList.add(ht3Var3);
        ht3 ht3Var4 = this.H;
        if (!ht3Var4.a(ht3Var) && !ht3Var4.a(ht3Var2) && !ht3Var4.a(ht3Var3)) {
            arrayList.add(ht3Var4);
        }
        Collections.sort(arrayList, new v23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !ht3Var4.a(ht3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !ht3Var4.a(ht3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !ht3Var4.a(ht3Var3))) {
                    this.d = arrayList.indexOf(ht3Var4);
                } else {
                    this.d = arrayList.indexOf(ht3Var3);
                }
            } else {
                this.d = arrayList.indexOf(ht3Var2);
            }
        } else {
            this.d = arrayList.indexOf(ht3Var);
        }
        ag9 ag9Var = this.b;
        if (ag9Var != null) {
            bh9 M = ag9Var.M(this.usageProgressRow);
            if (M != null) {
                View view = M.a;
                if (view instanceof mwa) {
                    s0((mwa) view);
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
            it3.q(this.currentAccount).w(this.f);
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

    public final void p0(qub qubVar, qub[] qubVarArr, int i, ms6[] ms6VarArr, tub[] tubVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            qubVar.setChecked(!qubVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < qubVarArr.length) {
                    if (qubVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && ms6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                ms6VarArr[0].a(arrayList, z);
                if (ms6VarArr[0].getSize() > 2097152) {
                    tubVarArr[0].e(arrayList, z);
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

    public final void q0(qub[] qubVarArr, int i, ms6[] ms6VarArr, int i2, tub[] tubVarArr, int i3, String str, String str2, rjd rjdVar, View view) {
        int i4 = this.e;
        ht3 ht3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ht3Var.c(this.E);
            } else if (i4 == 1) {
                ht3Var.c(this.F);
            } else if (i4 == 2) {
                ht3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (qubVarArr[i5].b.h) {
                int[] iArr = ht3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ht3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        ms6 ms6Var = ms6VarArr[0];
        if (ms6Var != null) {
            ms6Var.getSize();
            ht3Var.b[i2] = (int) ms6VarArr[0].getSize();
        }
        tub tubVar = tubVarArr[0];
        if (tubVar != null) {
            int i6 = this.videosRow;
            Switch r9 = tubVar.e;
            if (i3 == i6) {
                ht3Var.c = r9.h;
            } else {
                ht3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ij7.s1(this.currentAccount).a4.edit();
        edit.putString(str, ht3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            it3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            it3.q(i7).R = this.e;
        } else {
            it3.q(i7).S = this.e;
        }
        edit.commit();
        ((vy0) rjdVar.a).w0.run();
        bh9 I = this.b.I(view);
        if (I != null) {
            this.h = true;
            this.a.t(I, i3);
            this.h = false;
        }
        it3.q(this.currentAccount).g();
        this.J = true;
        o0();
    }

    public final void r0(float f, int i, final View view) {
        int i2;
        ht3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        bh9 V;
        final tub[] tubVarArr;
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
        ht3 ht3Var = this.G;
        ht3 ht3Var2 = this.F;
        ht3 ht3Var3 = this.E;
        int i10 = this.f;
        ht3 ht3Var4 = this.H;
        rxb rxbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    ht3Var4.c(ht3Var3);
                } else if (i11 == 1) {
                    ht3Var4.c(ht3Var2);
                } else if (i11 == 2) {
                    ht3Var4.c(ht3Var);
                }
            }
            tub tubVar = (tub) view;
            boolean z8 = tubVar.e.h;
            if (!z8 && ht3Var4.g) {
                System.arraycopy(this.I.a, 0, ht3Var4.a, 0, 4);
            } else {
                ht3Var4.g = !ht3Var4.g;
            }
            if (ht3Var4.g) {
                i6 = vxb.Z5;
            } else {
                i6 = vxb.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (ht3Var4.g) {
                i7 = vxb.Z5;
            } else {
                i7 = vxb.Y5;
            }
            tubVar.b(vxb.v0(null, i7, false), z9);
            t0();
            boolean z10 = ht3Var4.g;
            t82 t82Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                t82Var.p(i12, 9);
            } else {
                t82Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ij7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, ht3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                it3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                it3.q(i13).R = this.e;
            } else {
                it3.q(i13).S = this.e;
            }
            edit.commit();
            tubVar.setChecked(z9);
            it3.q(this.currentAccount).g();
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
            final int x = it3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = it3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = it3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = it3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            zw7 zw7Var = (zw7) view;
            boolean z11 = zw7Var.e.h;
            if (i8 != this.storiesRow && ((!fi6.a0 || f > bm.M(76.0f)) && (fi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final rjd rjdVar = new rjd(getParentActivity(), (rxb) null);
                Object obj = rjdVar.a;
                vy0 vy0Var = (vy0) obj;
                vy0Var.t0 = false;
                vy0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((vy0) obj).N = linearLayout;
                tl5 tl5Var = new tl5(getParentActivity(), vxb.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    tl5Var.setText(fi6.M0(2131753801, null));
                } else if (i8 == this.videosRow) {
                    tl5Var.setText(fi6.M0(2131753790, null));
                } else {
                    tl5Var.setText(fi6.M0(2131753822, null));
                }
                linearLayout.addView(tl5Var, x2f.c(-2.0f, -1));
                ms6[] ms6VarArr = new ms6[1];
                tub[] tubVarArr2 = new tub[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                qub[] qubVarArr = new qub[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = fi6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    ms6[] ms6VarArr2 = ms6VarArr;
                    xyb.X(textView, vxb.d5, rxbVar);
                    zs8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (fi6.a0) {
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
                    frameLayout.addView(textView, x2f.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, x2f.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    qubVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = fi6.M0(2131753762, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = fi6.M0(2131753760, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = fi6.M0(2131753761, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = fi6.M0(2131753763, null);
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
                    qubVarArr[i16].setBackgroundDrawable(vxb.K0(false));
                    a54 a54Var = qubVarArr[i16];
                    ht3 ht3Var5 = o;
                    int i18 = i8;
                    qub[] qubVarArr2 = qubVarArr;
                    g93 g93Var = new g93(this, (qub) frameLayout, qubVarArr2, i18, ms6VarArr2, tubVarArr2, animatorSetArr);
                    i8 = i18;
                    a54Var.setOnClickListener(g93Var);
                    linearLayout.addView(qubVarArr2[i16], x2f.c(50.0f, -1));
                    i16++;
                    o = ht3Var5;
                    qubVarArr = qubVarArr2;
                    ms6VarArr = ms6VarArr2;
                    i15 = 4;
                    rxbVar = null;
                }
                ht3 ht3Var6 = o;
                final ms6[] ms6VarArr3 = ms6VarArr;
                final qub[] qubVarArr3 = qubVarArr;
                if (i8 != this.photosRow) {
                    fvb fvbVar = new fvb(getParentActivity());
                    i93 i93Var = new i93(this, getParentActivity(), i8, fvbVar, tubVarArr2, animatorSetArr);
                    tub[] tubVarArr3 = tubVarArr2;
                    ms6VarArr3[0] = i93Var;
                    i93Var.setSize(ht3Var6.b[x]);
                    linearLayout.addView(ms6VarArr3[0], x2f.o(-1, 50));
                    View tubVar2 = new tub(21, null, getParentActivity(), true);
                    tubVarArr3[0] = tubVar2;
                    linearLayout.addView(tubVar2, x2f.o(-1, 48));
                    tubVarArr3[0].setOnClickListener(new x81(tubVarArr3, (byte) 26));
                    xyb.h(vxb.U6, null, fvbVar);
                    linearLayout.addView(fvbVar, x2f.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        ms6VarArr3[0].setText(fi6.M0(2131753817, null));
                        tubVarArr3[0].f(fi6.M0(2131753797, null), ht3Var6.c, false);
                        fvbVar.setText(fi6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(ht3Var6.b[x], false, false)));
                        ht3Var6 = ht3Var6;
                        tubVarArr = tubVarArr3;
                    } else {
                        ms6VarArr3[0].setText(fi6.M0(2131753818, null));
                        tubVarArr3[0].f(fi6.M0(2131753799, null), ht3Var6.d, false);
                        fvbVar.setText(fi6.M0(2131753798, null));
                        tubVarArr = tubVarArr3;
                    }
                } else {
                    ms6VarArr3[0] = null;
                    tubVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    xyb.h(vxb.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    tubVarArr = tubVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (qubVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            ms6VarArr3[0].a(null, false);
                            tubVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (ht3Var6.b[x] <= 2097152) {
                        tubVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                linearLayout.addView(frameLayout2, x2f.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = vxb.h5;
                xyb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(bm.o());
                textView2.setText(fi6.M0(2131752564, null).toUpperCase());
                textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                frameLayout2.addView(textView2, x2f.e(-2, 36, 51));
                textView2.setOnClickListener(new x81(rjdVar, (byte) 27));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                xyb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(bm.o());
                textView3.setText(fi6.M0(2131745586, null).toUpperCase());
                textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                frameLayout2.addView(textView3, x2f.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.q0(qubVarArr3, i22, ms6VarArr3, x, tubVarArr, i21, str3, str4, rjdVar, view);
                    }
                });
                showDialog((vy0) obj);
                return;
            }
            ht3 ht3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    ht3Var4.c(ht3Var3);
                } else if (i24 == 1) {
                    ht3Var4.c(ht3Var2);
                } else if (i24 == 2) {
                    ht3Var4.c(ht3Var);
                }
            }
            if (i8 == this.storiesRow) {
                ht3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < ht3Var4.a.length) {
                        if ((ht3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = ht3Var4.a;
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
            SharedPreferences.Editor edit2 = ij7.s1(this.currentAccount).a4.edit();
            edit2.putString(str5, ht3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                it3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    it3.q(i27).R = this.e;
                } else {
                    it3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            zw7Var.setChecked(z11 ^ z2);
            ag9 ag9Var = this.b;
            View H = ag9Var.H(view);
            if (H == null) {
                V = null;
            } else {
                V = ag9Var.V(H);
            }
            if (V != null) {
                this.a.t(V, i8);
            }
            it3.q(this.currentAccount).g();
            this.J = true;
            o0();
        }
    }

    public final void s0(mwa mwaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ht3 ht3Var = (ht3) arrayList.get(i);
            if (ht3Var == this.E) {
                strArr[i] = fi6.M0(2131753819, null);
            } else if (ht3Var == this.F) {
                strArr[i] = fi6.M0(2131753815, null);
            } else if (ht3Var == this.G) {
                strArr[i] = fi6.M0(2131753820, null);
            } else {
                strArr[i] = fi6.M0(2131753826, null);
            }
        }
        mwaVar.b(this.d, null, strArr);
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
