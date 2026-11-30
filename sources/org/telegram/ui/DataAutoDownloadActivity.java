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
    public final uq3 E;
    public final uq3 F;
    public final uq3 G;
    public final uq3 H;
    public final uq3 I;
    public boolean J;
    public final String K;
    public final String L;
    public s20 a;
    private int autoDownloadRow;
    public l99 b;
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
        uq3 uq3Var = vq3.q(this.currentAccount).K;
        this.E = uq3Var;
        uq3 uq3Var2 = vq3.q(this.currentAccount).L;
        this.F = uq3Var2;
        uq3 uq3Var3 = vq3.q(this.currentAccount).M;
        this.G = uq3Var3;
        if (i == 0) {
            this.e = vq3.q(this.currentAccount).Q;
            this.H = vq3.q(this.currentAccount).N;
            this.I = uq3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = vq3.q(i2).R;
            this.H = vq3.q(this.currentAccount).O;
            this.I = uq3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = vq3.q(i2).S;
        this.H = vq3.q(this.currentAccount).P;
        this.I = uq3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.N6));
        hashSet.add(Integer.valueOf(pqb.M6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.g6));
        hashSet.add(Integer.valueOf(pqb.e6));
        hashSet.add(Integer.valueOf(pqb.f6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(sc6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(sc6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(sc6.M0(2131753807, null));
        }
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 9));
        this.a = new s20(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ic3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new a66(1, false));
        frameLayout.addView(this.b, que.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new qt2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 16, new Class[]{kg5.class, pq7.class, mpa.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.O6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.P6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.Q6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.R6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.S6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.T6));
        arrayList.add(new prb(this.b, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.b, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        uq3 uq3Var = this.E;
        arrayList.add(uq3Var);
        uq3 uq3Var2 = this.F;
        arrayList.add(uq3Var2);
        uq3 uq3Var3 = this.G;
        arrayList.add(uq3Var3);
        uq3 uq3Var4 = this.H;
        if (!uq3Var4.a(uq3Var) && !uq3Var4.a(uq3Var2) && !uq3Var4.a(uq3Var3)) {
            arrayList.add(uq3Var4);
        }
        Collections.sort(arrayList, new o03((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !uq3Var4.a(uq3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !uq3Var4.a(uq3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !uq3Var4.a(uq3Var3))) {
                    this.d = arrayList.indexOf(uq3Var4);
                } else {
                    this.d = arrayList.indexOf(uq3Var3);
                }
            } else {
                this.d = arrayList.indexOf(uq3Var2);
            }
        } else {
            this.d = arrayList.indexOf(uq3Var);
        }
        l99 l99Var = this.b;
        if (l99Var != null) {
            na9 L = l99Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof mpa) {
                    p0((mpa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void m0(inb inbVar, inb[] inbVarArr, int i, bn6[] bn6VarArr, lnb[] lnbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            inbVar.setChecked(!inbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < inbVarArr.length) {
                    if (inbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && bn6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                bn6VarArr[0].a(arrayList, z);
                if (bn6VarArr[0].getSize() > 2097152) {
                    lnbVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new ln2(animatorSetArr, (byte) 3));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void n0(inb[] inbVarArr, int i, bn6[] bn6VarArr, int i2, lnb[] lnbVarArr, int i3, String str, String str2, wbd wbdVar, View view) {
        int i4 = this.e;
        uq3 uq3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                uq3Var.c(this.E);
            } else if (i4 == 1) {
                uq3Var.c(this.F);
            } else if (i4 == 2) {
                uq3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (inbVarArr[i5].b.h) {
                int[] iArr = uq3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = uq3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        bn6 bn6Var = bn6VarArr[0];
        if (bn6Var != null) {
            bn6Var.getSize();
            uq3Var.b[i2] = (int) bn6VarArr[0].getSize();
        }
        lnb lnbVar = lnbVarArr[0];
        if (lnbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = lnbVar.e;
            if (i3 == i6) {
                uq3Var.c = r9.h;
            } else {
                uq3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ce7.s1(this.currentAccount).Y3.edit();
        edit.putString(str, uq3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            vq3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            vq3.q(i7).R = this.e;
        } else {
            vq3.q(i7).S = this.e;
        }
        edit.commit();
        ((nx0) wbdVar.b).y0.run();
        na9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        vq3.q(this.currentAccount).g();
        this.J = true;
        l0();
    }

    public final void o0(float f, int i, final View view) {
        int i2;
        uq3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        na9 U;
        wbd wbdVar;
        final lnb[] lnbVarArr;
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
        uq3 uq3Var = this.G;
        uq3 uq3Var2 = this.F;
        uq3 uq3Var3 = this.E;
        int i10 = this.f;
        uq3 uq3Var4 = this.H;
        kqb kqbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    uq3Var4.c(uq3Var3);
                } else if (i11 == 1) {
                    uq3Var4.c(uq3Var2);
                } else if (i11 == 2) {
                    uq3Var4.c(uq3Var);
                }
            }
            lnb lnbVar = (lnb) view;
            boolean z8 = lnbVar.e.h;
            if (!z8 && uq3Var4.g) {
                System.arraycopy(this.I.a, 0, uq3Var4.a, 0, 4);
            } else {
                uq3Var4.g = !uq3Var4.g;
            }
            if (uq3Var4.g) {
                i6 = pqb.f6;
            } else {
                i6 = pqb.e6;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (uq3Var4.g) {
                i7 = pqb.f6;
            } else {
                i7 = pqb.e6;
            }
            lnbVar.b(pqb.w0(null, i7, false), z9);
            q0();
            boolean z10 = uq3Var4.g;
            s20 s20Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                s20Var.p(i12, 9);
            } else {
                s20Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ce7.s1(this.currentAccount).Y3.edit();
            edit.putString(this.K, uq3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                vq3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                vq3.q(i13).R = this.e;
            } else {
                vq3.q(i13).S = this.e;
            }
            edit.commit();
            lnbVar.setChecked(z9);
            vq3.q(this.currentAccount).g();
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
            final int x = vq3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = vq3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = vq3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = vq3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            pq7 pq7Var = (pq7) view;
            boolean z11 = pq7Var.e.h;
            if (i8 != this.storiesRow && ((!sc6.a0 || f > gl.M(76.0f)) && (sc6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                wbd wbdVar2 = new wbd(getParentActivity(), (kqb) null);
                nx0 nx0Var = (nx0) wbdVar2.b;
                nx0Var.v0 = false;
                nx0Var.w0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((nx0) wbdVar2.b).O = linearLayout;
                kg5 kg5Var = new kg5(getParentActivity(), pqb.n5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    kg5Var.setText(sc6.M0(2131753800, null));
                } else if (i8 == this.videosRow) {
                    kg5Var.setText(sc6.M0(2131753789, null));
                } else {
                    kg5Var.setText(sc6.M0(2131753821, null));
                }
                linearLayout.addView(kg5Var, que.c(-2.0f, -1));
                bn6[] bn6VarArr = new bn6[1];
                lnb[] lnbVarArr2 = new lnb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                inb[] inbVarArr = new inb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = sc6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    nrb.X(textView, pqb.j5, kqbVar);
                    km8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (sc6.a0) {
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
                    frameLayout.addView(textView, que.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, que.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    inbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = sc6.M0(2131753761, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = sc6.M0(2131753759, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = sc6.M0(2131753760, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = sc6.M0(2131753762, null);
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
                    inbVarArr[i16].setBackgroundDrawable(pqb.L0(false));
                    a42 a42Var = inbVarArr[i16];
                    uq3 uq3Var5 = o;
                    bn6[] bn6VarArr2 = bn6VarArr;
                    int i18 = i8;
                    inb[] inbVarArr2 = inbVarArr;
                    u63 u63Var = new u63(this, (inb) frameLayout, inbVarArr2, i18, bn6VarArr2, lnbVarArr2, animatorSetArr);
                    i8 = i18;
                    a42Var.setOnClickListener(u63Var);
                    linearLayout.addView(inbVarArr2[i16], que.c(50.0f, -1));
                    i16++;
                    bn6VarArr = bn6VarArr2;
                    inbVarArr = inbVarArr2;
                    i15 = 4;
                    kqbVar = null;
                    animatorSetArr = animatorSetArr;
                    o = uq3Var5;
                }
                uq3 uq3Var6 = o;
                final inb[] inbVarArr3 = inbVarArr;
                AnimatorSet[] animatorSetArr2 = animatorSetArr;
                final bn6[] bn6VarArr3 = bn6VarArr;
                if (i8 != this.photosRow) {
                    xnb xnbVar = new xnb(getParentActivity());
                    w63 w63Var = new w63(this, getParentActivity(), i8, xnbVar, lnbVarArr2, animatorSetArr2);
                    lnb[] lnbVarArr3 = lnbVarArr2;
                    bn6VarArr3[0] = w63Var;
                    w63Var.setSize(uq3Var6.b[x]);
                    linearLayout.addView(bn6VarArr3[0], que.o(-1, 50));
                    View lnbVar2 = new lnb(21, null, getParentActivity(), true);
                    lnbVarArr3[0] = lnbVar2;
                    linearLayout.addView(lnbVar2, que.o(-1, 48));
                    lnbVarArr3[0].setOnClickListener(new t81(lnbVarArr3, (byte) 25));
                    nrb.h(pqb.a7, null, xnbVar);
                    linearLayout.addView(xnbVar, que.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        bn6VarArr3[0].setText(sc6.M0(2131753816, null));
                        lnbVarArr3[0].f(sc6.M0(2131753796, null), uq3Var6.c, false);
                        wbdVar = wbdVar2;
                        xnbVar.setText(sc6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, gl.j0(uq3Var6.b[x], false, false)));
                        lnbVarArr = lnbVarArr3;
                    } else {
                        wbdVar = wbdVar2;
                        bn6VarArr3[0].setText(sc6.M0(2131753817, null));
                        lnbVarArr3[0].f(sc6.M0(2131753798, null), uq3Var6.d, false);
                        xnbVar.setText(sc6.M0(2131753797, null));
                        lnbVarArr = lnbVarArr3;
                    }
                } else {
                    wbdVar = wbdVar2;
                    bn6VarArr3[0] = null;
                    lnbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    nrb.h(pqb.d7, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    lnbVarArr = lnbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (inbVarArr3[i19].b.h) {
                                arrayList = null;
                                r15 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r15 = 0;
                            arrayList = null;
                            bn6VarArr3[0].a(null, false);
                            lnbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (uq3Var6.b[x] <= 2097152) {
                        lnbVarArr[r15].e(arrayList, r15);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                linearLayout.addView(frameLayout2, que.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = pqb.n5;
                nrb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(gl.o());
                textView2.setText(sc6.M0(2131752562, null).toUpperCase());
                textView2.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
                frameLayout2.addView(textView2, que.e(-2, 36, 51));
                final wbd wbdVar3 = wbdVar;
                textView2.setOnClickListener(new t81(wbdVar3, (byte) 26));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                nrb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(gl.o());
                textView3.setText(sc6.M0(2131745666, null).toUpperCase());
                textView3.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
                frameLayout2.addView(textView3, que.e(-2, 36, 53));
                final String str3 = str;
                final String str4 = str2;
                final int i21 = i8;
                final int i22 = i2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.n0(inbVarArr3, i22, bn6VarArr3, x, lnbVarArr, i21, str3, str4, wbdVar3, view);
                    }
                });
                showDialog((nx0) wbdVar3.b);
                return;
            }
            uq3 uq3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    uq3Var4.c(uq3Var3);
                } else if (i24 == 1) {
                    uq3Var4.c(uq3Var2);
                } else if (i24 == 2) {
                    uq3Var4.c(uq3Var);
                }
            }
            if (i8 == this.storiesRow) {
                uq3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < uq3Var4.a.length) {
                        if ((uq3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = uq3Var4.a;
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
            SharedPreferences.Editor edit2 = ce7.s1(this.currentAccount).Y3.edit();
            edit2.putString(str5, uq3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                vq3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    vq3.q(i27).R = this.e;
                } else {
                    vq3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            pq7Var.setChecked(z11 ^ z2);
            l99 l99Var = this.b;
            View G = l99Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = l99Var.U(G);
            }
            if (U != null) {
                this.a.t(U, i8);
            }
            vq3.q(this.currentAccount).g();
            this.J = true;
            l0();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0();
        q0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J) {
            vq3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.f();
        }
    }

    public final void p0(mpa mpaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            uq3 uq3Var = (uq3) arrayList.get(i);
            if (uq3Var == this.E) {
                strArr[i] = sc6.M0(2131753818, null);
            } else if (uq3Var == this.F) {
                strArr[i] = sc6.M0(2131753814, null);
            } else if (uq3Var == this.G) {
                strArr[i] = sc6.M0(2131753819, null);
            } else {
                strArr[i] = sc6.M0(2131753825, null);
            }
        }
        mpaVar.b(this.d, null, strArr);
    }

    public final void q0() {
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
