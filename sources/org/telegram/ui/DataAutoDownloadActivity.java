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
    public final zt3 H;
    public final zt3 I;
    public final zt3 J;
    public final zt3 K;
    public final zt3 L;
    public boolean M;
    public final String N;
    public final String O;
    public m82 a;
    private int autoDownloadRow;
    public kf9 b;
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
        zt3 zt3Var = au3.q(this.currentAccount).N;
        this.H = zt3Var;
        zt3 zt3Var2 = au3.q(this.currentAccount).O;
        this.I = zt3Var2;
        zt3 zt3Var3 = au3.q(this.currentAccount).P;
        this.J = zt3Var3;
        if (i == 0) {
            this.e = au3.q(this.currentAccount).T;
            this.K = au3.q(this.currentAccount).Q;
            this.L = zt3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = au3.q(i2).U;
            this.K = au3.q(this.currentAccount).R;
            this.L = zt3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = au3.q(i2).V;
        this.K = au3.q(this.currentAccount).S;
        this.L = zt3Var;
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
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.H6));
        hashSet.add(Integer.valueOf(aje.G6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.a6));
        hashSet.add(Integer.valueOf(aje.Y5));
        hashSet.add(Integer.valueOf(aje.Z5));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ki6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ki6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ki6.M0(2131753776, null));
        }
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 9));
        this.a = new m82(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((qe3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new tb6(1, false));
        frameLayout.addView(this.b, nqh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new zn2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 16, new Class[]{zl5.class, kx7.class, cva.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.I6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.J6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.K6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.L6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.M6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.N6));
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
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
            au3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        zt3 zt3Var = this.H;
        arrayList.add(zt3Var);
        zt3 zt3Var2 = this.I;
        arrayList.add(zt3Var2);
        zt3 zt3Var3 = this.J;
        arrayList.add(zt3Var3);
        zt3 zt3Var4 = this.K;
        if (!zt3Var4.a(zt3Var) && !zt3Var4.a(zt3Var2) && !zt3Var4.a(zt3Var3)) {
            arrayList.add(zt3Var4);
        }
        Collections.sort(arrayList, new a23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !zt3Var4.a(zt3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !zt3Var4.a(zt3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !zt3Var4.a(zt3Var3))) {
                    this.d = arrayList.indexOf(zt3Var4);
                } else {
                    this.d = arrayList.indexOf(zt3Var3);
                }
            } else {
                this.d = arrayList.indexOf(zt3Var2);
            }
        } else {
            this.d = arrayList.indexOf(zt3Var);
        }
        kf9 kf9Var = this.b;
        if (kf9Var != null) {
            kg9 N = kf9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof cva) {
                    z0((cva) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(ufe ufeVar, ufe[] ufeVarArr, int i, rs6[] rs6VarArr, xfe[] xfeVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            ufeVar.setChecked(!ufeVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < ufeVarArr.length) {
                    if (ufeVarArr[i2].b.h) {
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
                    xfeVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new ch2(animatorSetArr, (byte) 7));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void x0(ufe[] ufeVarArr, int i, rs6[] rs6VarArr, int i2, xfe[] xfeVarArr, int i3, String str, String str2, i75 i75Var, View view) {
        int i4 = this.e;
        zt3 zt3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                zt3Var.c(this.H);
            } else if (i4 == 1) {
                zt3Var.c(this.I);
            } else if (i4 == 2) {
                zt3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (ufeVarArr[i5].b.h) {
                int[] iArr = zt3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = zt3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        rs6 rs6Var = rs6VarArr[0];
        if (rs6Var != null) {
            rs6Var.getSize();
            zt3Var.b[i2] = (int) rs6VarArr[0].getSize();
        }
        xfe xfeVar = xfeVarArr[0];
        if (xfeVar != null) {
            int i6 = this.videosRow;
            Switch r9 = xfeVar.e;
            if (i3 == i6) {
                zt3Var.c = r9.h;
            } else {
                zt3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = gj7.w1(this.currentAccount).d4.edit();
        edit.putString(str, zt3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            au3.q(i7).T = this.e;
        } else if (i8 == 1) {
            au3.q(i7).U = this.e;
        } else {
            au3.q(i7).V = this.e;
        }
        edit.commit();
        ((dz0) i75Var.b).z0.run();
        kg9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        au3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    public final void y0(float f, int i, final View view) {
        int i2;
        zt3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        kg9 W;
        i75 i75Var;
        final xfe[] xfeVarArr;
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
        zt3 zt3Var = this.J;
        zt3 zt3Var2 = this.I;
        zt3 zt3Var3 = this.H;
        int i10 = this.f;
        zt3 zt3Var4 = this.K;
        wie wieVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    zt3Var4.c(zt3Var3);
                } else if (i11 == 1) {
                    zt3Var4.c(zt3Var2);
                } else if (i11 == 2) {
                    zt3Var4.c(zt3Var);
                }
            }
            xfe xfeVar = (xfe) view;
            boolean z8 = xfeVar.e.h;
            if (!z8 && zt3Var4.g) {
                System.arraycopy(this.L.a, 0, zt3Var4.a, 0, 4);
            } else {
                zt3Var4.g = !zt3Var4.g;
            }
            if (zt3Var4.g) {
                i6 = aje.Z5;
            } else {
                i6 = aje.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (zt3Var4.g) {
                i7 = aje.Z5;
            } else {
                i7 = aje.Y5;
            }
            xfeVar.b(aje.v0(null, i7, false), z9);
            A0();
            boolean z10 = zt3Var4.g;
            m82 m82Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                m82Var.p(i12, 9);
            } else {
                m82Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = gj7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, zt3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                au3.q(i13).T = this.e;
            } else if (i10 == 1) {
                au3.q(i13).U = this.e;
            } else {
                au3.q(i13).V = this.e;
            }
            edit.commit();
            xfeVar.setChecked(z9);
            au3.q(this.currentAccount).g();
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
            final int x = au3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = au3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = au3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = au3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            kx7 kx7Var = (kx7) view;
            boolean z11 = kx7Var.e.h;
            if (i8 != this.storiesRow && ((!ki6.a0 || f > nm.M(76.0f)) && (ki6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                i75 i75Var2 = new i75(getParentActivity(), (wie) null);
                dz0 dz0Var = (dz0) i75Var2.b;
                dz0Var.w0 = false;
                dz0Var.x0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((dz0) i75Var2.b).Q = linearLayout;
                zl5 zl5Var = new zl5(getParentActivity(), aje.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    zl5Var.setText(ki6.M0(2131753769, null));
                } else if (i8 == this.videosRow) {
                    zl5Var.setText(ki6.M0(2131753758, null));
                } else {
                    zl5Var.setText(ki6.M0(2131753790, null));
                }
                linearLayout.addView(zl5Var, nqh.c(-2.0f, -1));
                rs6[] rs6VarArr = new rs6[1];
                xfe[] xfeVarArr2 = new xfe[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                ufe[] ufeVarArr = new ufe[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = ki6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    cke.X(textView, aje.d5, wieVar);
                    vs8.x(textView, 1, 16.0f, 1, 1);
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
                    frameLayout.addView(textView, nqh.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, nqh.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    ufeVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = ki6.M0(2131753730, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = ki6.M0(2131753728, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = ki6.M0(2131753729, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = ki6.M0(2131753731, null);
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
                    ufeVarArr[i16].setBackgroundDrawable(aje.L0(false));
                    a39 a39Var = ufeVarArr[i16];
                    zt3 zt3Var5 = o;
                    rs6[] rs6VarArr2 = rs6VarArr;
                    int i18 = i8;
                    ufe[] ufeVarArr2 = ufeVarArr;
                    l83 l83Var = new l83(this, (ufe) frameLayout, ufeVarArr2, i18, rs6VarArr2, xfeVarArr2, animatorSetArr);
                    i8 = i18;
                    a39Var.setOnClickListener(l83Var);
                    linearLayout.addView(ufeVarArr2[i16], nqh.c(50.0f, -1));
                    i16++;
                    rs6VarArr = rs6VarArr2;
                    ufeVarArr = ufeVarArr2;
                    i15 = 4;
                    wieVar = null;
                    animatorSetArr = animatorSetArr;
                    o = zt3Var5;
                }
                zt3 zt3Var6 = o;
                final ufe[] ufeVarArr3 = ufeVarArr;
                AnimatorSet[] animatorSetArr2 = animatorSetArr;
                final rs6[] rs6VarArr3 = rs6VarArr;
                if (i8 != this.photosRow) {
                    jge jgeVar = new jge(getParentActivity());
                    n83 n83Var = new n83(this, getParentActivity(), i8, jgeVar, xfeVarArr2, animatorSetArr2);
                    xfe[] xfeVarArr3 = xfeVarArr2;
                    rs6VarArr3[0] = n83Var;
                    n83Var.setSize(zt3Var6.b[x]);
                    linearLayout.addView(rs6VarArr3[0], nqh.o(-1, 50));
                    View xfeVar2 = new xfe(21, null, getParentActivity(), true);
                    xfeVarArr3[0] = xfeVar2;
                    linearLayout.addView(xfeVar2, nqh.o(-1, 48));
                    xfeVarArr3[0].setOnClickListener(new o81(xfeVarArr3, (byte) 27));
                    cke.h(aje.U6, null, jgeVar);
                    linearLayout.addView(jgeVar, nqh.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        rs6VarArr3[0].setText(ki6.M0(2131753785, null));
                        xfeVarArr3[0].f(ki6.M0(2131753765, null), zt3Var6.c, false);
                        i75Var = i75Var2;
                        jgeVar.setText(ki6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, nm.j0(zt3Var6.b[x], false, false)));
                        xfeVarArr = xfeVarArr3;
                    } else {
                        i75Var = i75Var2;
                        rs6VarArr3[0].setText(ki6.M0(2131753786, null));
                        xfeVarArr3[0].f(ki6.M0(2131753767, null), zt3Var6.d, false);
                        jgeVar.setText(ki6.M0(2131753766, null));
                        xfeVarArr = xfeVarArr3;
                    }
                } else {
                    i75Var = i75Var2;
                    rs6VarArr3[0] = null;
                    xfeVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    cke.h(aje.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    xfeVarArr = xfeVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (ufeVarArr3[i19].b.h) {
                                arrayList = null;
                                r15 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r15 = 0;
                            arrayList = null;
                            rs6VarArr3[0].a(null, false);
                            xfeVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (zt3Var6.b[x] <= 2097152) {
                        xfeVarArr[r15].e(arrayList, r15);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                linearLayout.addView(frameLayout2, nqh.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = aje.h5;
                cke.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(nm.o());
                textView2.setText(ki6.M0(2131752532, null).toUpperCase());
                textView2.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
                frameLayout2.addView(textView2, nqh.e(-2, 36, 51));
                final i75 i75Var3 = i75Var;
                textView2.setOnClickListener(new o81(i75Var3, (byte) 28));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                cke.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(nm.o());
                textView3.setText(ki6.M0(2131745508, null).toUpperCase());
                textView3.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
                frameLayout2.addView(textView3, nqh.e(-2, 36, 53));
                final String str3 = str;
                final String str4 = str2;
                final int i21 = i8;
                final int i22 = i2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.x0(ufeVarArr3, i22, rs6VarArr3, x, xfeVarArr, i21, str3, str4, i75Var3, view);
                    }
                });
                showDialog((dz0) i75Var3.b);
                return;
            }
            zt3 zt3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    zt3Var4.c(zt3Var3);
                } else if (i24 == 1) {
                    zt3Var4.c(zt3Var2);
                } else if (i24 == 2) {
                    zt3Var4.c(zt3Var);
                }
            }
            if (i8 == this.storiesRow) {
                zt3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < zt3Var4.a.length) {
                        if ((zt3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = zt3Var4.a;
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
            SharedPreferences.Editor edit2 = gj7.w1(this.currentAccount).d4.edit();
            edit2.putString(str5, zt3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                au3.q(i27).T = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    au3.q(i27).U = this.e;
                } else {
                    au3.q(i27).V = this.e;
                }
            }
            edit2.commit();
            kx7Var.setChecked(z11 ^ z2);
            kf9 kf9Var = this.b;
            View I = kf9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = kf9Var.W(I);
            }
            if (W != null) {
                this.a.t(W, i8);
            }
            au3.q(this.currentAccount).g();
            this.M = true;
            v0();
        }
    }

    public final void z0(cva cvaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            zt3 zt3Var = (zt3) arrayList.get(i);
            if (zt3Var == this.H) {
                strArr[i] = ki6.M0(2131753787, null);
            } else if (zt3Var == this.I) {
                strArr[i] = ki6.M0(2131753783, null);
            } else if (zt3Var == this.J) {
                strArr[i] = ki6.M0(2131753788, null);
            } else {
                strArr[i] = ki6.M0(2131753794, null);
            }
        }
        cvaVar.b(this.d, null, strArr);
    }
}
