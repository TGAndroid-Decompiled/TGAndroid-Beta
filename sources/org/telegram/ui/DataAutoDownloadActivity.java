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
    public final au3 H;
    public final au3 I;
    public final au3 J;
    public final au3 K;
    public final au3 L;
    public boolean M;
    public final String N;
    public final String O;
    public n82 a;
    private int autoDownloadRow;
    public ch9 b;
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
        au3 au3Var = bu3.q(this.currentAccount).N;
        this.H = au3Var;
        au3 au3Var2 = bu3.q(this.currentAccount).O;
        this.I = au3Var2;
        au3 au3Var3 = bu3.q(this.currentAccount).P;
        this.J = au3Var3;
        if (i == 0) {
            this.e = bu3.q(this.currentAccount).T;
            this.K = bu3.q(this.currentAccount).Q;
            this.L = au3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = bu3.q(i2).U;
            this.K = bu3.q(this.currentAccount).R;
            this.L = au3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = bu3.q(i2).V;
        this.K = bu3.q(this.currentAccount).S;
        this.L = au3Var;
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
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.H6));
        hashSet.add(Integer.valueOf(yle.G6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.a6));
        hashSet.add(Integer.valueOf(yle.Y5));
        hashSet.add(Integer.valueOf(yle.Z5));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(fj6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(fj6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(fj6.M0(2131753776, null));
        }
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 9));
        this.a = new n82(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((re3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new xb6(1, false));
        frameLayout.addView(this.b, euh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ao2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{bm5.class, qy7.class, xwa.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.I6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.J6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.K6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.L6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.M6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.N6));
        arrayList.add(new cne(this.b, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.b, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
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
            bu3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        au3 au3Var = this.H;
        arrayList.add(au3Var);
        au3 au3Var2 = this.I;
        arrayList.add(au3Var2);
        au3 au3Var3 = this.J;
        arrayList.add(au3Var3);
        au3 au3Var4 = this.K;
        if (!au3Var4.a(au3Var) && !au3Var4.a(au3Var2) && !au3Var4.a(au3Var3)) {
            arrayList.add(au3Var4);
        }
        Collections.sort(arrayList, new b23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !au3Var4.a(au3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !au3Var4.a(au3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !au3Var4.a(au3Var3))) {
                    this.d = arrayList.indexOf(au3Var4);
                } else {
                    this.d = arrayList.indexOf(au3Var3);
                }
            } else {
                this.d = arrayList.indexOf(au3Var2);
            }
        } else {
            this.d = arrayList.indexOf(au3Var);
        }
        ch9 ch9Var = this.b;
        if (ch9Var != null) {
            ci9 N = ch9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof xwa) {
                    z0((xwa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(qie qieVar, qie[] qieVarArr, int i, yt6[] yt6VarArr, tie[] tieVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            qieVar.setChecked(!qieVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < qieVarArr.length) {
                    if (qieVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && yt6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                yt6VarArr[0].a(arrayList, z);
                if (yt6VarArr[0].getSize() > 2097152) {
                    tieVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new dh2(animatorSetArr, (byte) 7));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void x0(qie[] qieVarArr, int i, yt6[] yt6VarArr, int i2, tie[] tieVarArr, int i3, String str, String str2, j75 j75Var, View view) {
        int i4 = this.e;
        au3 au3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                au3Var.c(this.H);
            } else if (i4 == 1) {
                au3Var.c(this.I);
            } else if (i4 == 2) {
                au3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (qieVarArr[i5].b.h) {
                int[] iArr = au3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = au3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        yt6 yt6Var = yt6VarArr[0];
        if (yt6Var != null) {
            yt6Var.getSize();
            au3Var.b[i2] = (int) yt6VarArr[0].getSize();
        }
        tie tieVar = tieVarArr[0];
        if (tieVar != null) {
            int i6 = this.videosRow;
            Switch r9 = tieVar.e;
            if (i3 == i6) {
                au3Var.c = r9.h;
            } else {
                au3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).d4.edit();
        edit.putString(str, au3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            bu3.q(i7).T = this.e;
        } else if (i8 == 1) {
            bu3.q(i7).U = this.e;
        } else {
            bu3.q(i7).V = this.e;
        }
        edit.commit();
        ((dz0) j75Var.b).z0.run();
        ci9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        bu3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    public final void y0(float f, int i, final View view) {
        int i2;
        au3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        ci9 W;
        j75 j75Var;
        final tie[] tieVarArr;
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
        au3 au3Var = this.J;
        au3 au3Var2 = this.I;
        au3 au3Var3 = this.H;
        int i10 = this.f;
        au3 au3Var4 = this.K;
        ule uleVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    au3Var4.c(au3Var3);
                } else if (i11 == 1) {
                    au3Var4.c(au3Var2);
                } else if (i11 == 2) {
                    au3Var4.c(au3Var);
                }
            }
            tie tieVar = (tie) view;
            boolean z8 = tieVar.e.h;
            if (!z8 && au3Var4.g) {
                System.arraycopy(this.L.a, 0, au3Var4.a, 0, 4);
            } else {
                au3Var4.g = !au3Var4.g;
            }
            if (au3Var4.g) {
                i6 = yle.Z5;
            } else {
                i6 = yle.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (au3Var4.g) {
                i7 = yle.Z5;
            } else {
                i7 = yle.Y5;
            }
            tieVar.b(yle.v0(null, i7, false), z9);
            A0();
            boolean z10 = au3Var4.g;
            n82 n82Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                n82Var.p(i12, 9);
            } else {
                n82Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = mk7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, au3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                bu3.q(i13).T = this.e;
            } else if (i10 == 1) {
                bu3.q(i13).U = this.e;
            } else {
                bu3.q(i13).V = this.e;
            }
            edit.commit();
            tieVar.setChecked(z9);
            bu3.q(this.currentAccount).g();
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
            final int x = bu3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = bu3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = bu3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = bu3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            qy7 qy7Var = (qy7) view;
            boolean z11 = qy7Var.e.h;
            if (i8 != this.storiesRow && ((!fj6.a0 || f > nm.M(76.0f)) && (fj6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                j75 j75Var2 = new j75(getParentActivity(), (ule) null);
                dz0 dz0Var = (dz0) j75Var2.b;
                dz0Var.w0 = false;
                dz0Var.x0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((dz0) j75Var2.b).Q = linearLayout;
                bm5 bm5Var = new bm5(getParentActivity(), yle.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    bm5Var.setText(fj6.M0(2131753769, null));
                } else if (i8 == this.videosRow) {
                    bm5Var.setText(fj6.M0(2131753758, null));
                } else {
                    bm5Var.setText(fj6.M0(2131753790, null));
                }
                linearLayout.addView(bm5Var, euh.c(-2.0f, -1));
                yt6[] yt6VarArr = new yt6[1];
                tie[] tieVarArr2 = new tie[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                qie[] qieVarArr = new qie[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = fj6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    ane.X(textView, yle.d5, uleVar);
                    nu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (fj6.a0) {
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
                    frameLayout.addView(textView, euh.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, euh.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    qieVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = fj6.M0(2131753730, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = fj6.M0(2131753728, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = fj6.M0(2131753729, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = fj6.M0(2131753731, null);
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
                    qieVarArr[i16].setBackgroundDrawable(yle.L0(false));
                    a36 a36Var = qieVarArr[i16];
                    au3 au3Var5 = o;
                    yt6[] yt6VarArr2 = yt6VarArr;
                    int i18 = i8;
                    qie[] qieVarArr2 = qieVarArr;
                    m83 m83Var = new m83(this, (qie) frameLayout, qieVarArr2, i18, yt6VarArr2, tieVarArr2, animatorSetArr);
                    i8 = i18;
                    a36Var.setOnClickListener(m83Var);
                    linearLayout.addView(qieVarArr2[i16], euh.c(50.0f, -1));
                    i16++;
                    yt6VarArr = yt6VarArr2;
                    qieVarArr = qieVarArr2;
                    i15 = 4;
                    uleVar = null;
                    animatorSetArr = animatorSetArr;
                    o = au3Var5;
                }
                au3 au3Var6 = o;
                final qie[] qieVarArr3 = qieVarArr;
                AnimatorSet[] animatorSetArr2 = animatorSetArr;
                final yt6[] yt6VarArr3 = yt6VarArr;
                if (i8 != this.photosRow) {
                    fje fjeVar = new fje(getParentActivity());
                    o83 o83Var = new o83(this, getParentActivity(), i8, fjeVar, tieVarArr2, animatorSetArr2);
                    tie[] tieVarArr3 = tieVarArr2;
                    yt6VarArr3[0] = o83Var;
                    o83Var.setSize(au3Var6.b[x]);
                    linearLayout.addView(yt6VarArr3[0], euh.o(-1, 50));
                    View tieVar2 = new tie(21, null, getParentActivity(), true);
                    tieVarArr3[0] = tieVar2;
                    linearLayout.addView(tieVar2, euh.o(-1, 48));
                    tieVarArr3[0].setOnClickListener(new p81(tieVarArr3, (byte) 27));
                    ane.h(yle.U6, null, fjeVar);
                    linearLayout.addView(fjeVar, euh.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        yt6VarArr3[0].setText(fj6.M0(2131753785, null));
                        tieVarArr3[0].f(fj6.M0(2131753765, null), au3Var6.c, false);
                        j75Var = j75Var2;
                        fjeVar.setText(fj6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, nm.j0(au3Var6.b[x], false, false)));
                        tieVarArr = tieVarArr3;
                    } else {
                        j75Var = j75Var2;
                        yt6VarArr3[0].setText(fj6.M0(2131753786, null));
                        tieVarArr3[0].f(fj6.M0(2131753767, null), au3Var6.d, false);
                        fjeVar.setText(fj6.M0(2131753766, null));
                        tieVarArr = tieVarArr3;
                    }
                } else {
                    j75Var = j75Var2;
                    yt6VarArr3[0] = null;
                    tieVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    ane.h(yle.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    tieVarArr = tieVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (qieVarArr3[i19].b.h) {
                                arrayList = null;
                                r15 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r15 = 0;
                            arrayList = null;
                            yt6VarArr3[0].a(null, false);
                            tieVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (au3Var6.b[x] <= 2097152) {
                        tieVarArr[r15].e(arrayList, r15);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                linearLayout.addView(frameLayout2, euh.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = yle.h5;
                ane.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(nm.o());
                textView2.setText(fj6.M0(2131752532, null).toUpperCase());
                textView2.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
                frameLayout2.addView(textView2, euh.e(-2, 36, 51));
                final j75 j75Var3 = j75Var;
                textView2.setOnClickListener(new p81(j75Var3, (byte) 28));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                ane.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(nm.o());
                textView3.setText(fj6.M0(2131745475, null).toUpperCase());
                textView3.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
                frameLayout2.addView(textView3, euh.e(-2, 36, 53));
                final String str3 = str;
                final String str4 = str2;
                final int i21 = i8;
                final int i22 = i2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.x0(qieVarArr3, i22, yt6VarArr3, x, tieVarArr, i21, str3, str4, j75Var3, view);
                    }
                });
                showDialog((dz0) j75Var3.b);
                return;
            }
            au3 au3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    au3Var4.c(au3Var3);
                } else if (i24 == 1) {
                    au3Var4.c(au3Var2);
                } else if (i24 == 2) {
                    au3Var4.c(au3Var);
                }
            }
            if (i8 == this.storiesRow) {
                au3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < au3Var4.a.length) {
                        if ((au3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = au3Var4.a;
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
            SharedPreferences.Editor edit2 = mk7.w1(this.currentAccount).d4.edit();
            edit2.putString(str5, au3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                bu3.q(i27).T = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    bu3.q(i27).U = this.e;
                } else {
                    bu3.q(i27).V = this.e;
                }
            }
            edit2.commit();
            qy7Var.setChecked(z11 ^ z2);
            ch9 ch9Var = this.b;
            View I = ch9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = ch9Var.W(I);
            }
            if (W != null) {
                this.a.t(W, i8);
            }
            bu3.q(this.currentAccount).g();
            this.M = true;
            v0();
        }
    }

    public final void z0(xwa xwaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            au3 au3Var = (au3) arrayList.get(i);
            if (au3Var == this.H) {
                strArr[i] = fj6.M0(2131753787, null);
            } else if (au3Var == this.I) {
                strArr[i] = fj6.M0(2131753783, null);
            } else if (au3Var == this.J) {
                strArr[i] = fj6.M0(2131753788, null);
            } else {
                strArr[i] = fj6.M0(2131753794, null);
            }
        }
        xwaVar.b(this.d, null, strArr);
    }
}
