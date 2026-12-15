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
    public eg9 b;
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
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.H6));
        hashSet.add(Integer.valueOf(eyb.G6));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.a6));
        hashSet.add(Integer.valueOf(eyb.Y5));
        hashSet.add(Integer.valueOf(eyb.Z5));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ii6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ii6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ii6.M0(2131753808, null));
        }
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 9));
        this.a = new t82(this, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ve3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new ob6(1, false));
        frameLayout.addView(this.b, j3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ow2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.b, 16, new Class[]{wl5.class, dx7.class, qwa.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.I6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.J6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.K6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.L6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.M6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.N6));
        arrayList.add(new izb(this.b, 0, new Class[]{dx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.G6));
        arrayList.add(new izb(this.b, 0, new Class[]{dx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.H6));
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
        eg9 eg9Var = this.b;
        if (eg9Var != null) {
            fh9 M = eg9Var.M(this.usageProgressRow);
            if (M != null) {
                View view = M.a;
                if (view instanceof qwa) {
                    s0((qwa) view);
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

    public final void p0(zub zubVar, zub[] zubVarArr, int i, ps6[] ps6VarArr, cvb[] cvbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            zubVar.setChecked(!zubVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < zubVarArr.length) {
                    if (zubVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && ps6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                ps6VarArr[0].a(arrayList, z);
                if (ps6VarArr[0].getSize() > 2097152) {
                    cvbVarArr[0].e(arrayList, z);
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

    public final void q0(zub[] zubVarArr, int i, ps6[] ps6VarArr, int i2, cvb[] cvbVarArr, int i3, String str, String str2, ckd ckdVar, View view) {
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
            if (zubVarArr[i5].b.h) {
                int[] iArr = kt3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = kt3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        ps6 ps6Var = ps6VarArr[0];
        if (ps6Var != null) {
            ps6Var.getSize();
            kt3Var.b[i2] = (int) ps6VarArr[0].getSize();
        }
        cvb cvbVar = cvbVarArr[0];
        if (cvbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = cvbVar.e;
            if (i3 == i6) {
                kt3Var.c = r9.h;
            } else {
                kt3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = mj7.s1(this.currentAccount).a4.edit();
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
        ((vy0) ckdVar.a).w0.run();
        fh9 I = this.b.I(view);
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
        fh9 V;
        final cvb[] cvbVarArr;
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
        ayb aybVar = null;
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
            cvb cvbVar = (cvb) view;
            boolean z8 = cvbVar.e.h;
            if (!z8 && kt3Var4.g) {
                System.arraycopy(this.I.a, 0, kt3Var4.a, 0, 4);
            } else {
                kt3Var4.g = !kt3Var4.g;
            }
            if (kt3Var4.g) {
                i6 = eyb.Z5;
            } else {
                i6 = eyb.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (kt3Var4.g) {
                i7 = eyb.Z5;
            } else {
                i7 = eyb.Y5;
            }
            cvbVar.b(eyb.v0(null, i7, false), z9);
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
            SharedPreferences.Editor edit = mj7.s1(this.currentAccount).a4.edit();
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
            cvbVar.setChecked(z9);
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
            dx7 dx7Var = (dx7) view;
            boolean z11 = dx7Var.e.h;
            if (i8 != this.storiesRow && ((!ii6.a0 || f > bm.M(76.0f)) && (ii6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final ckd ckdVar = new ckd(getParentActivity(), (ayb) null);
                Object obj = ckdVar.a;
                vy0 vy0Var = (vy0) obj;
                vy0Var.t0 = false;
                vy0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((vy0) obj).N = linearLayout;
                wl5 wl5Var = new wl5(getParentActivity(), eyb.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    wl5Var.setText(ii6.M0(2131753801, null));
                } else if (i8 == this.videosRow) {
                    wl5Var.setText(ii6.M0(2131753790, null));
                } else {
                    wl5Var.setText(ii6.M0(2131753822, null));
                }
                linearLayout.addView(wl5Var, j3f.c(-2.0f, -1));
                ps6[] ps6VarArr = new ps6[1];
                cvb[] cvbVarArr2 = new cvb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                zub[] zubVarArr = new zub[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = ii6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    ps6[] ps6VarArr2 = ps6VarArr;
                    gzb.X(textView, eyb.d5, aybVar);
                    dt8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (ii6.a0) {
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
                    frameLayout.addView(textView, j3f.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, j3f.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    zubVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = ii6.M0(2131753762, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = ii6.M0(2131753760, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = ii6.M0(2131753761, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = ii6.M0(2131753763, null);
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
                    zubVarArr[i16].setBackgroundDrawable(eyb.K0(false));
                    a3b a3bVar = zubVarArr[i16];
                    kt3 kt3Var5 = o;
                    int i18 = i8;
                    zub[] zubVarArr2 = zubVarArr;
                    g93 g93Var = new g93(this, (zub) frameLayout, zubVarArr2, i18, ps6VarArr2, cvbVarArr2, animatorSetArr);
                    i8 = i18;
                    a3bVar.setOnClickListener(g93Var);
                    linearLayout.addView(zubVarArr2[i16], j3f.c(50.0f, -1));
                    i16++;
                    o = kt3Var5;
                    zubVarArr = zubVarArr2;
                    ps6VarArr = ps6VarArr2;
                    i15 = 4;
                    aybVar = null;
                }
                kt3 kt3Var6 = o;
                final ps6[] ps6VarArr3 = ps6VarArr;
                final zub[] zubVarArr3 = zubVarArr;
                if (i8 != this.photosRow) {
                    ovb ovbVar = new ovb(getParentActivity());
                    i93 i93Var = new i93(this, getParentActivity(), i8, ovbVar, cvbVarArr2, animatorSetArr);
                    cvb[] cvbVarArr3 = cvbVarArr2;
                    ps6VarArr3[0] = i93Var;
                    i93Var.setSize(kt3Var6.b[x]);
                    linearLayout.addView(ps6VarArr3[0], j3f.o(-1, 50));
                    View cvbVar2 = new cvb(21, null, getParentActivity(), true);
                    cvbVarArr3[0] = cvbVar2;
                    linearLayout.addView(cvbVar2, j3f.o(-1, 48));
                    cvbVarArr3[0].setOnClickListener(new x81(cvbVarArr3, (byte) 26));
                    gzb.h(eyb.U6, null, ovbVar);
                    linearLayout.addView(ovbVar, j3f.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        ps6VarArr3[0].setText(ii6.M0(2131753817, null));
                        cvbVarArr3[0].f(ii6.M0(2131753797, null), kt3Var6.c, false);
                        ovbVar.setText(ii6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(kt3Var6.b[x], false, false)));
                        kt3Var6 = kt3Var6;
                        cvbVarArr = cvbVarArr3;
                    } else {
                        ps6VarArr3[0].setText(ii6.M0(2131753818, null));
                        cvbVarArr3[0].f(ii6.M0(2131753799, null), kt3Var6.d, false);
                        ovbVar.setText(ii6.M0(2131753798, null));
                        cvbVarArr = cvbVarArr3;
                    }
                } else {
                    ps6VarArr3[0] = null;
                    cvbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    gzb.h(eyb.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    cvbVarArr = cvbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (zubVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            ps6VarArr3[0].a(null, false);
                            cvbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (kt3Var6.b[x] <= 2097152) {
                        cvbVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                linearLayout.addView(frameLayout2, j3f.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = eyb.h5;
                gzb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(bm.o());
                textView2.setText(ii6.M0(2131752564, null).toUpperCase());
                textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                frameLayout2.addView(textView2, j3f.e(-2, 36, 51));
                textView2.setOnClickListener(new x81(ckdVar, (byte) 27));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                gzb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(bm.o());
                textView3.setText(ii6.M0(2131745586, null).toUpperCase());
                textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                frameLayout2.addView(textView3, j3f.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.q0(zubVarArr3, i22, ps6VarArr3, x, cvbVarArr, i21, str3, str4, ckdVar, view);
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
            SharedPreferences.Editor edit2 = mj7.s1(this.currentAccount).a4.edit();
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
            dx7Var.setChecked(z11 ^ z2);
            eg9 eg9Var = this.b;
            View H = eg9Var.H(view);
            if (H == null) {
                V = null;
            } else {
                V = eg9Var.V(H);
            }
            if (V != null) {
                this.a.t(V, i8);
            }
            lt3.q(this.currentAccount).g();
            this.J = true;
            o0();
        }
    }

    public final void s0(qwa qwaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            kt3 kt3Var = (kt3) arrayList.get(i);
            if (kt3Var == this.E) {
                strArr[i] = ii6.M0(2131753819, null);
            } else if (kt3Var == this.F) {
                strArr[i] = ii6.M0(2131753815, null);
            } else if (kt3Var == this.G) {
                strArr[i] = ii6.M0(2131753820, null);
            } else {
                strArr[i] = ii6.M0(2131753826, null);
            }
        }
        qwaVar.b(this.d, null, strArr);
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
