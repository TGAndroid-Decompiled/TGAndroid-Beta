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
    public final bx3 H;
    public final bx3 I;
    public final bx3 J;
    public final bx3 K;
    public final bx3 L;
    public boolean M;
    public final String N;
    public final String O;
    public ma2 a;
    private int autoDownloadRow;
    public oo9 b;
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
        bx3 bx3Var = cx3.q(this.currentAccount).N;
        this.H = bx3Var;
        bx3 bx3Var2 = cx3.q(this.currentAccount).O;
        this.I = bx3Var2;
        bx3 bx3Var3 = cx3.q(this.currentAccount).P;
        this.J = bx3Var3;
        if (i == 0) {
            this.e = cx3.q(this.currentAccount).T;
            this.K = cx3.q(this.currentAccount).Q;
            this.L = bx3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = cx3.q(i2).U;
            this.K = cx3.q(this.currentAccount).R;
            this.L = bx3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = cx3.q(i2).V;
        this.K = cx3.q(this.currentAccount).S;
        this.L = bx3Var;
        this.N = "roamingPreset";
        this.O = "currentRoamingPreset";
    }

    public final void A0() {
        this.autoDownloadRow = 0;
        this.y = 2;
        this.n = true;
        if (this.K.g) {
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
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.H6));
        hashSet.add(Integer.valueOf(ord.G6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.a6));
        hashSet.add(Integer.valueOf(ord.Y5));
        hashSet.add(Integer.valueOf(ord.Z5));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(qo6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(qo6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(qo6.M0(2131753776, null));
        }
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 9));
        this.a = new ma2(this, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((lh3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new xh6(1, false));
        frameLayout.addView(this.b, tzg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new oq2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 16, new Class[]{or5.class, p48.class, e6b.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.I6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.J6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.K6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.L6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.M6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.N6));
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        v0();
        A0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.M) {
            cx3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.a;
        if (ma2Var != null) {
            ma2Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        bx3 bx3Var = this.H;
        arrayList.add(bx3Var);
        bx3 bx3Var2 = this.I;
        arrayList.add(bx3Var2);
        bx3 bx3Var3 = this.J;
        arrayList.add(bx3Var3);
        bx3 bx3Var4 = this.K;
        if (!bx3Var4.a(bx3Var) && !bx3Var4.a(bx3Var2) && !bx3Var4.a(bx3Var3)) {
            arrayList.add(bx3Var4);
        }
        Collections.sort(arrayList, new v43((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !bx3Var4.a(bx3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !bx3Var4.a(bx3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !bx3Var4.a(bx3Var3))) {
                    this.d = arrayList.indexOf(bx3Var4);
                } else {
                    this.d = arrayList.indexOf(bx3Var3);
                }
            } else {
                this.d = arrayList.indexOf(bx3Var2);
            }
        } else {
            this.d = arrayList.indexOf(bx3Var);
        }
        oo9 oo9Var = this.b;
        if (oo9Var != null) {
            pp9 N = oo9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof e6b) {
                    z0((e6b) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(iod iodVar, iod[] iodVarArr, int i, pz6[] pz6VarArr, lod[] lodVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            iodVar.setChecked(!iodVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < iodVarArr.length) {
                    if (iodVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && pz6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                pz6VarArr[0].a(arrayList, z);
                if (pz6VarArr[0].getSize() > 2097152) {
                    lodVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new qi2(animatorSetArr, (byte) 8));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void x0(iod[] iodVarArr, int i, pz6[] pz6VarArr, int i2, lod[] lodVarArr, int i3, String str, String str2, mgf mgfVar, View view) {
        int i4 = this.e;
        bx3 bx3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                bx3Var.c(this.H);
            } else if (i4 == 1) {
                bx3Var.c(this.I);
            } else if (i4 == 2) {
                bx3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (iodVarArr[i5].b.h) {
                int[] iArr = bx3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = bx3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        pz6 pz6Var = pz6VarArr[0];
        if (pz6Var != null) {
            pz6Var.getSize();
            bx3Var.b[i2] = (int) pz6VarArr[0].getSize();
        }
        lod lodVar = lodVarArr[0];
        if (lodVar != null) {
            int i6 = this.videosRow;
            Switch r9 = lodVar.e;
            if (i3 == i6) {
                bx3Var.c = r9.h;
            } else {
                bx3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = kq7.w1(this.currentAccount).d4.edit();
        edit.putString(str, bx3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            cx3.q(i7).T = this.e;
        } else if (i8 == 1) {
            cx3.q(i7).U = this.e;
        } else {
            cx3.q(i7).V = this.e;
        }
        edit.commit();
        ((d01) mgfVar.b).z0.run();
        pp9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        cx3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    public final void y0(float f, int i, final View view) {
        int i2;
        bx3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        pp9 W;
        final lod[] lodVarArr;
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
        bx3 bx3Var = this.J;
        bx3 bx3Var2 = this.I;
        bx3 bx3Var3 = this.H;
        int i10 = this.f;
        bx3 bx3Var4 = this.K;
        krd krdVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    bx3Var4.c(bx3Var3);
                } else if (i11 == 1) {
                    bx3Var4.c(bx3Var2);
                } else if (i11 == 2) {
                    bx3Var4.c(bx3Var);
                }
            }
            lod lodVar = (lod) view;
            boolean z8 = lodVar.e.h;
            if (!z8 && bx3Var4.g) {
                System.arraycopy(this.L.a, 0, bx3Var4.a, 0, 4);
            } else {
                bx3Var4.g = !bx3Var4.g;
            }
            if (bx3Var4.g) {
                i6 = ord.Z5;
            } else {
                i6 = ord.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (bx3Var4.g) {
                i7 = ord.Z5;
            } else {
                i7 = ord.Y5;
            }
            lodVar.b(ord.v0(null, i7, false), z9);
            A0();
            boolean z10 = bx3Var4.g;
            ma2 ma2Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                ma2Var.p(i12, 9);
            } else {
                ma2Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = kq7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, bx3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                cx3.q(i13).T = this.e;
            } else if (i10 == 1) {
                cx3.q(i13).U = this.e;
            } else {
                cx3.q(i13).V = this.e;
            }
            edit.commit();
            lodVar.setChecked(z9);
            cx3.q(this.currentAccount).g();
            this.M = true;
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
            final int x = cx3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = cx3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = cx3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = cx3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            p48 p48Var = (p48) view;
            boolean z11 = p48Var.e.h;
            if (i8 != this.storiesRow && ((!qo6.a0 || f > an.M(76.0f)) && (qo6.a0 || f < view.getMeasuredWidth() - an.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final mgf mgfVar = new mgf(getParentActivity(), (krd) null);
                Object obj = mgfVar.b;
                d01 d01Var = (d01) obj;
                d01Var.w0 = false;
                d01Var.x0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((d01) obj).Q = linearLayout;
                or5 or5Var = new or5(getParentActivity(), ord.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    or5Var.setText(qo6.M0(2131753769, null));
                } else if (i8 == this.videosRow) {
                    or5Var.setText(qo6.M0(2131753758, null));
                } else {
                    or5Var.setText(qo6.M0(2131753790, null));
                }
                linearLayout.addView(or5Var, tzg.c(-2.0f, -1));
                pz6[] pz6VarArr = new pz6[1];
                lod[] lodVarArr2 = new lod[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                iod[] iodVarArr = new iod[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = qo6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    pz6[] pz6VarArr2 = pz6VarArr;
                    qsd.X(textView, ord.d5, krdVar);
                    g19.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (qo6.a0) {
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
                    frameLayout.addView(textView, tzg.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, tzg.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    iodVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = qo6.M0(2131753730, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = qo6.M0(2131753728, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = qo6.M0(2131753729, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = qo6.M0(2131753731, null);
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
                    iodVarArr[i16].setBackgroundDrawable(ord.L0(false));
                    a54 a54Var = iodVarArr[i16];
                    bx3 bx3Var5 = o;
                    int i18 = i8;
                    iod[] iodVarArr2 = iodVarArr;
                    ib3 ib3Var = new ib3(this, (iod) frameLayout, iodVarArr2, i18, pz6VarArr2, lodVarArr2, animatorSetArr);
                    i8 = i18;
                    a54Var.setOnClickListener(ib3Var);
                    linearLayout.addView(iodVarArr2[i16], tzg.c(50.0f, -1));
                    i16++;
                    o = bx3Var5;
                    iodVarArr = iodVarArr2;
                    pz6VarArr = pz6VarArr2;
                    i15 = 4;
                    krdVar = null;
                }
                bx3 bx3Var6 = o;
                final pz6[] pz6VarArr3 = pz6VarArr;
                final iod[] iodVarArr3 = iodVarArr;
                if (i8 != this.photosRow) {
                    xod xodVar = new xod(getParentActivity());
                    kb3 kb3Var = new kb3(this, getParentActivity(), i8, xodVar, lodVarArr2, animatorSetArr);
                    lod[] lodVarArr3 = lodVarArr2;
                    pz6VarArr3[0] = kb3Var;
                    kb3Var.setSize(bx3Var6.b[x]);
                    linearLayout.addView(pz6VarArr3[0], tzg.o(-1, 50));
                    View lodVar2 = new lod(21, null, getParentActivity(), true);
                    lodVarArr3[0] = lodVar2;
                    linearLayout.addView(lodVar2, tzg.o(-1, 48));
                    lodVarArr3[0].setOnClickListener(new t91(lodVarArr3, (byte) 27));
                    qsd.h(ord.U6, null, xodVar);
                    linearLayout.addView(xodVar, tzg.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        pz6VarArr3[0].setText(qo6.M0(2131753785, null));
                        lodVarArr3[0].f(qo6.M0(2131753765, null), bx3Var6.c, false);
                        xodVar.setText(qo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, an.j0(bx3Var6.b[x], false, false)));
                        bx3Var6 = bx3Var6;
                        lodVarArr = lodVarArr3;
                    } else {
                        pz6VarArr3[0].setText(qo6.M0(2131753786, null));
                        lodVarArr3[0].f(qo6.M0(2131753767, null), bx3Var6.d, false);
                        xodVar.setText(qo6.M0(2131753766, null));
                        lodVarArr = lodVarArr3;
                    }
                } else {
                    pz6VarArr3[0] = null;
                    lodVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    qsd.h(ord.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    lodVarArr = lodVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (iodVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            pz6VarArr3[0].a(null, false);
                            lodVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (bx3Var6.b[x] <= 2097152) {
                        lodVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                linearLayout.addView(frameLayout2, tzg.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = ord.h5;
                qsd.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(an.o());
                textView2.setText(qo6.M0(2131752532, null).toUpperCase());
                textView2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                frameLayout2.addView(textView2, tzg.e(-2, 36, 51));
                textView2.setOnClickListener(new t91(mgfVar, (byte) 28));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                qsd.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(an.o());
                textView3.setText(qo6.M0(2131745508, null).toUpperCase());
                textView3.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                frameLayout2.addView(textView3, tzg.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.x0(iodVarArr3, i22, pz6VarArr3, x, lodVarArr, i21, str3, str4, mgfVar, view);
                    }
                });
                showDialog((d01) obj);
                return;
            }
            bx3 bx3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    bx3Var4.c(bx3Var3);
                } else if (i24 == 1) {
                    bx3Var4.c(bx3Var2);
                } else if (i24 == 2) {
                    bx3Var4.c(bx3Var);
                }
            }
            if (i8 == this.storiesRow) {
                bx3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < bx3Var4.a.length) {
                        if ((bx3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = bx3Var4.a;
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
            SharedPreferences.Editor edit2 = kq7.w1(this.currentAccount).d4.edit();
            edit2.putString(str5, bx3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                cx3.q(i27).T = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    cx3.q(i27).U = this.e;
                } else {
                    cx3.q(i27).V = this.e;
                }
            }
            edit2.commit();
            p48Var.setChecked(z11 ^ z2);
            oo9 oo9Var = this.b;
            View I = oo9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = oo9Var.W(I);
            }
            if (W != null) {
                this.a.t(W, i8);
            }
            cx3.q(this.currentAccount).g();
            this.M = true;
            v0();
        }
    }

    public final void z0(e6b e6bVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            bx3 bx3Var = (bx3) arrayList.get(i);
            if (bx3Var == this.H) {
                strArr[i] = qo6.M0(2131753787, null);
            } else if (bx3Var == this.I) {
                strArr[i] = qo6.M0(2131753783, null);
            } else if (bx3Var == this.J) {
                strArr[i] = qo6.M0(2131753788, null);
            } else {
                strArr[i] = qo6.M0(2131753794, null);
            }
        }
        e6bVar.b(this.d, null, strArr);
    }
}
