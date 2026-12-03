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
    public final ms3 E;
    public final ms3 F;
    public final ms3 G;
    public final ms3 H;
    public final ms3 I;
    public boolean J;
    public final String K;
    public final String L;
    public q30 a;
    private int autoDownloadRow;
    public mc9 b;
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
        ms3 ms3Var = ns3.q(this.currentAccount).K;
        this.E = ms3Var;
        ms3 ms3Var2 = ns3.q(this.currentAccount).L;
        this.F = ms3Var2;
        ms3 ms3Var3 = ns3.q(this.currentAccount).M;
        this.G = ms3Var3;
        if (i == 0) {
            this.e = ns3.q(this.currentAccount).Q;
            this.H = ns3.q(this.currentAccount).N;
            this.I = ms3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ns3.q(i2).R;
            this.H = ns3.q(this.currentAccount).O;
            this.I = ms3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = ns3.q(i2).S;
        this.H = ns3.q(this.currentAccount).P;
        this.I = ms3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.N6));
        hashSet.add(Integer.valueOf(wtb.M6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.g6));
        hashSet.add(Integer.valueOf(wtb.e6));
        hashSet.add(Integer.valueOf(wtb.f6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(qf6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(qf6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(qf6.M0(2131753807, null));
        }
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 8));
        this.a = new q30(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((zd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new w86(1, false));
        frameLayout.addView(this.b, sye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ev2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{hj5.class, qt7.class, ssa.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.O6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.P6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.Q6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.R6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.S6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.T6));
        arrayList.add(new wub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ms3 ms3Var = this.E;
        arrayList.add(ms3Var);
        ms3 ms3Var2 = this.F;
        arrayList.add(ms3Var2);
        ms3 ms3Var3 = this.G;
        arrayList.add(ms3Var3);
        ms3 ms3Var4 = this.H;
        if (!ms3Var4.a(ms3Var) && !ms3Var4.a(ms3Var2) && !ms3Var4.a(ms3Var3)) {
            arrayList.add(ms3Var4);
        }
        Collections.sort(arrayList, new c23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !ms3Var4.a(ms3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !ms3Var4.a(ms3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !ms3Var4.a(ms3Var3))) {
                    this.d = arrayList.indexOf(ms3Var4);
                } else {
                    this.d = arrayList.indexOf(ms3Var3);
                }
            } else {
                this.d = arrayList.indexOf(ms3Var2);
            }
        } else {
            this.d = arrayList.indexOf(ms3Var);
        }
        mc9 mc9Var = this.b;
        if (mc9Var != null) {
            pd9 L = mc9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof ssa) {
                    r0((ssa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(rqb rqbVar, rqb[] rqbVarArr, int i, wp6[] wp6VarArr, uqb[] uqbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            rqbVar.setChecked(!rqbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < rqbVarArr.length) {
                    if (rqbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && wp6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                wp6VarArr[0].a(arrayList, z);
                if (wp6VarArr[0].getSize() > 2097152) {
                    uqbVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new fi2(animatorSetArr, (byte) 5));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        n0();
        s0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J) {
            ns3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.a;
        if (q30Var != null) {
            q30Var.f();
        }
    }

    public final void p0(rqb[] rqbVarArr, int i, wp6[] wp6VarArr, int i2, uqb[] uqbVarArr, int i3, String str, String str2, rfd rfdVar, View view) {
        int i4 = this.e;
        ms3 ms3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ms3Var.c(this.E);
            } else if (i4 == 1) {
                ms3Var.c(this.F);
            } else if (i4 == 2) {
                ms3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (rqbVarArr[i5].b.h) {
                int[] iArr = ms3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ms3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        wp6 wp6Var = wp6VarArr[0];
        if (wp6Var != null) {
            wp6Var.getSize();
            ms3Var.b[i2] = (int) wp6VarArr[0].getSize();
        }
        uqb uqbVar = uqbVarArr[0];
        if (uqbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = uqbVar.e;
            if (i3 == i6) {
                ms3Var.c = r9.h;
            } else {
                ms3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ah7.s1(this.currentAccount).a4.edit();
        edit.putString(str, ms3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ns3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            ns3.q(i7).R = this.e;
        } else {
            ns3.q(i7).S = this.e;
        }
        edit.commit();
        ((ly0) rfdVar.a).w0.run();
        pd9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        ns3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    public final void q0(float f, int i, final View view) {
        int i2;
        ms3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        pd9 U;
        rfd rfdVar;
        final uqb[] uqbVarArr;
        ?? r15;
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
        ms3 ms3Var = this.G;
        ms3 ms3Var2 = this.F;
        ms3 ms3Var3 = this.E;
        int i10 = this.f;
        ms3 ms3Var4 = this.H;
        stb stbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    ms3Var4.c(ms3Var3);
                } else if (i11 == 1) {
                    ms3Var4.c(ms3Var2);
                } else if (i11 == 2) {
                    ms3Var4.c(ms3Var);
                }
            }
            uqb uqbVar = (uqb) view;
            boolean z8 = uqbVar.e.h;
            if (!z8 && ms3Var4.g) {
                System.arraycopy(this.I.a, 0, ms3Var4.a, 0, 4);
            } else {
                ms3Var4.g = !ms3Var4.g;
            }
            if (ms3Var4.g) {
                i6 = wtb.f6;
            } else {
                i6 = wtb.e6;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (ms3Var4.g) {
                i7 = wtb.f6;
            } else {
                i7 = wtb.e6;
            }
            uqbVar.b(wtb.w0(null, i7, false), z9);
            s0();
            boolean z10 = ms3Var4.g;
            q30 q30Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                q30Var.p(i12, 9);
            } else {
                q30Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ah7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, ms3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                ns3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                ns3.q(i13).R = this.e;
            } else {
                ns3.q(i13).S = this.e;
            }
            edit.commit();
            uqbVar.setChecked(z9);
            ns3.q(this.currentAccount).g();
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
            final int x = ns3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = ns3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = ns3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ns3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            qt7 qt7Var = (qt7) view;
            boolean z11 = qt7Var.e.h;
            if (i8 != this.storiesRow && ((!qf6.a0 || f > pl.M(76.0f)) && (qf6.a0 || f < view.getMeasuredWidth() - pl.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                rfd rfdVar2 = new rfd(getParentActivity(), null);
                ly0 ly0Var = (ly0) rfdVar2.a;
                ly0Var.t0 = false;
                ly0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((ly0) rfdVar2.a).N = linearLayout;
                hj5 hj5Var = new hj5(getParentActivity(), wtb.n5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    hj5Var.setText(qf6.M0(2131753800, null));
                } else if (i8 == this.videosRow) {
                    hj5Var.setText(qf6.M0(2131753789, null));
                } else {
                    hj5Var.setText(qf6.M0(2131753821, null));
                }
                linearLayout.addView(hj5Var, sye.c(-2.0f, -1));
                wp6[] wp6VarArr = new wp6[1];
                uqb[] uqbVarArr2 = new uqb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                rqb[] rqbVarArr = new rqb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = qf6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    uub.X(textView, wtb.j5, stbVar);
                    op8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (qf6.a0) {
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
                    frameLayout.addView(textView, sye.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, sye.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    rqbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = qf6.M0(2131753761, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = qf6.M0(2131753759, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = qf6.M0(2131753760, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = qf6.M0(2131753762, null);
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
                    rqbVarArr[i16].setBackgroundDrawable(wtb.L0(false));
                    a28 a28Var = rqbVarArr[i16];
                    ms3 ms3Var5 = o;
                    wp6[] wp6VarArr2 = wp6VarArr;
                    int i18 = i8;
                    rqb[] rqbVarArr2 = rqbVarArr;
                    l83 l83Var = new l83(this, (rqb) frameLayout, rqbVarArr2, i18, wp6VarArr2, uqbVarArr2, animatorSetArr);
                    i8 = i18;
                    a28Var.setOnClickListener(l83Var);
                    linearLayout.addView(rqbVarArr2[i16], sye.c(50.0f, -1));
                    i16++;
                    wp6VarArr = wp6VarArr2;
                    rqbVarArr = rqbVarArr2;
                    i15 = 4;
                    stbVar = null;
                    animatorSetArr = animatorSetArr;
                    o = ms3Var5;
                }
                ms3 ms3Var6 = o;
                final rqb[] rqbVarArr3 = rqbVarArr;
                AnimatorSet[] animatorSetArr2 = animatorSetArr;
                final wp6[] wp6VarArr3 = wp6VarArr;
                if (i8 != this.photosRow) {
                    grb grbVar = new grb(getParentActivity());
                    n83 n83Var = new n83(this, getParentActivity(), i8, grbVar, uqbVarArr2, animatorSetArr2);
                    uqb[] uqbVarArr3 = uqbVarArr2;
                    wp6VarArr3[0] = n83Var;
                    n83Var.setSize(ms3Var6.b[x]);
                    linearLayout.addView(wp6VarArr3[0], sye.o(-1, 50));
                    View uqbVar2 = new uqb(21, null, getParentActivity(), true);
                    uqbVarArr3[0] = uqbVar2;
                    linearLayout.addView(uqbVar2, sye.o(-1, 48));
                    uqbVarArr3[0].setOnClickListener(new s91(uqbVarArr3, (byte) 25));
                    uub.h(wtb.a7, null, grbVar);
                    linearLayout.addView(grbVar, sye.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        wp6VarArr3[0].setText(qf6.M0(2131753816, null));
                        uqbVarArr3[0].f(qf6.M0(2131753796, null), ms3Var6.c, false);
                        rfdVar = rfdVar2;
                        grbVar.setText(qf6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, pl.j0(ms3Var6.b[x], false, false)));
                        uqbVarArr = uqbVarArr3;
                    } else {
                        rfdVar = rfdVar2;
                        wp6VarArr3[0].setText(qf6.M0(2131753817, null));
                        uqbVarArr3[0].f(qf6.M0(2131753798, null), ms3Var6.d, false);
                        grbVar.setText(qf6.M0(2131753797, null));
                        uqbVarArr = uqbVarArr3;
                    }
                } else {
                    rfdVar = rfdVar2;
                    wp6VarArr3[0] = null;
                    uqbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    uub.h(wtb.d7, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    uqbVarArr = uqbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (rqbVarArr3[i19].b.h) {
                                arrayList = null;
                                r15 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r15 = 0;
                            arrayList = null;
                            wp6VarArr3[0].a(null, false);
                            uqbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (ms3Var6.b[x] <= 2097152) {
                        uqbVarArr[r15].e(arrayList, r15);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                linearLayout.addView(frameLayout2, sye.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = wtb.n5;
                uub.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(pl.o());
                textView2.setText(qf6.M0(2131752562, null).toUpperCase());
                textView2.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
                frameLayout2.addView(textView2, sye.e(-2, 36, 51));
                final rfd rfdVar3 = rfdVar;
                textView2.setOnClickListener(new s91(rfdVar3, (byte) 26));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                uub.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(pl.o());
                textView3.setText(qf6.M0(2131745658, null).toUpperCase());
                textView3.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
                frameLayout2.addView(textView3, sye.e(-2, 36, 53));
                final String str3 = str;
                final String str4 = str2;
                final int i21 = i8;
                final int i22 = i2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.p0(rqbVarArr3, i22, wp6VarArr3, x, uqbVarArr, i21, str3, str4, rfdVar3, view);
                    }
                });
                showDialog((ly0) rfdVar3.a);
                return;
            }
            ms3 ms3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    ms3Var4.c(ms3Var3);
                } else if (i24 == 1) {
                    ms3Var4.c(ms3Var2);
                } else if (i24 == 2) {
                    ms3Var4.c(ms3Var);
                }
            }
            if (i8 == this.storiesRow) {
                ms3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < ms3Var4.a.length) {
                        if ((ms3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = ms3Var4.a;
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
            SharedPreferences.Editor edit2 = ah7.s1(this.currentAccount).a4.edit();
            edit2.putString(str5, ms3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                ns3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    ns3.q(i27).R = this.e;
                } else {
                    ns3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            qt7Var.setChecked(z11 ^ z2);
            mc9 mc9Var = this.b;
            View G = mc9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = mc9Var.U(G);
            }
            if (U != null) {
                this.a.t(U, i8);
            }
            ns3.q(this.currentAccount).g();
            this.J = true;
            n0();
        }
    }

    public final void r0(ssa ssaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ms3 ms3Var = (ms3) arrayList.get(i);
            if (ms3Var == this.E) {
                strArr[i] = qf6.M0(2131753818, null);
            } else if (ms3Var == this.F) {
                strArr[i] = qf6.M0(2131753814, null);
            } else if (ms3Var == this.G) {
                strArr[i] = qf6.M0(2131753819, null);
            } else {
                strArr[i] = qf6.M0(2131753825, null);
            }
        }
        ssaVar.b(this.d, null, strArr);
    }

    public final void s0() {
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
