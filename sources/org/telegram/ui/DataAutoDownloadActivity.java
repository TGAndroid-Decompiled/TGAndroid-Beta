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
    public final rr3 E;
    public final rr3 F;
    public final rr3 G;
    public final rr3 H;
    public final rr3 I;
    public boolean J;
    public final String K;
    public final String L;
    public s30 a;
    private int autoDownloadRow;
    public u99 b;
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
        rr3 rr3Var = sr3.q(this.currentAccount).K;
        this.E = rr3Var;
        rr3 rr3Var2 = sr3.q(this.currentAccount).L;
        this.F = rr3Var2;
        rr3 rr3Var3 = sr3.q(this.currentAccount).M;
        this.G = rr3Var3;
        if (i == 0) {
            this.e = sr3.q(this.currentAccount).Q;
            this.H = sr3.q(this.currentAccount).N;
            this.I = rr3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = sr3.q(i2).R;
            this.H = sr3.q(this.currentAccount).O;
            this.I = rr3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = sr3.q(i2).S;
        this.H = sr3.q(this.currentAccount).P;
        this.I = rr3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.N6));
        hashSet.add(Integer.valueOf(brb.M6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.g6));
        hashSet.add(Integer.valueOf(brb.e6));
        hashSet.add(Integer.valueOf(brb.f6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(nd6.M0(2131753785, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(nd6.M0(2131753780, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(nd6.M0(2131753783, null));
        }
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 9));
        this.a = new s30(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((hd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new v66(1, false));
        frameLayout.addView(this.b, dve.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uh2(this, (byte) 15));
        return this.fragmentView;
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 16, new Class[]{fh5.class, zq7.class, upa.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.O6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.P6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.Q6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.R6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.S6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.T6));
        arrayList.add(new csb(this.b, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.b, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        rr3 rr3Var = this.E;
        arrayList.add(rr3Var);
        rr3 rr3Var2 = this.F;
        arrayList.add(rr3Var2);
        rr3 rr3Var3 = this.G;
        arrayList.add(rr3Var3);
        rr3 rr3Var4 = this.H;
        if (!rr3Var4.a(rr3Var) && !rr3Var4.a(rr3Var2) && !rr3Var4.a(rr3Var3)) {
            arrayList.add(rr3Var4);
        }
        Collections.sort(arrayList, new k13((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !rr3Var4.a(rr3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !rr3Var4.a(rr3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !rr3Var4.a(rr3Var3))) {
                    this.d = arrayList.indexOf(rr3Var4);
                } else {
                    this.d = arrayList.indexOf(rr3Var3);
                }
            } else {
                this.d = arrayList.indexOf(rr3Var2);
            }
        } else {
            this.d = arrayList.indexOf(rr3Var);
        }
        u99 u99Var = this.b;
        if (u99Var != null) {
            xa9 L = u99Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof upa) {
                    r0((upa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(unb unbVar, unb[] unbVarArr, int i, vn6[] vn6VarArr, xnb[] xnbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            unbVar.setChecked(!unbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < unbVarArr.length) {
                    if (unbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && vn6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                vn6VarArr[0].a(arrayList, z);
                if (vn6VarArr[0].getSize() > 2097152) {
                    xnbVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new wh2(animatorSetArr, (byte) 5));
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
            sr3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.a;
        if (s30Var != null) {
            s30Var.f();
        }
    }

    public final void p0(unb[] unbVarArr, int i, vn6[] vn6VarArr, int i2, xnb[] xnbVarArr, int i3, String str, String str2, jcd jcdVar, View view) {
        int i4 = this.e;
        rr3 rr3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                rr3Var.c(this.E);
            } else if (i4 == 1) {
                rr3Var.c(this.F);
            } else if (i4 == 2) {
                rr3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (unbVarArr[i5].b.h) {
                int[] iArr = rr3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = rr3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        vn6 vn6Var = vn6VarArr[0];
        if (vn6Var != null) {
            vn6Var.getSize();
            rr3Var.b[i2] = (int) vn6VarArr[0].getSize();
        }
        xnb xnbVar = xnbVarArr[0];
        if (xnbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = xnbVar.e;
            if (i3 == i6) {
                rr3Var.c = r9.h;
            } else {
                rr3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ye7.t1(this.currentAccount).Y3.edit();
        edit.putString(str, rr3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            sr3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            sr3.q(i7).R = this.e;
        } else {
            sr3.q(i7).S = this.e;
        }
        edit.commit();
        ((my0) jcdVar.b).y0.run();
        xa9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        sr3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    public final void q0(float f, int i, final View view) {
        int i2;
        rr3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        xa9 U;
        final xnb[] xnbVarArr;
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
        rr3 rr3Var = this.G;
        rr3 rr3Var2 = this.F;
        rr3 rr3Var3 = this.E;
        int i10 = this.f;
        rr3 rr3Var4 = this.H;
        wqb wqbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    rr3Var4.c(rr3Var3);
                } else if (i11 == 1) {
                    rr3Var4.c(rr3Var2);
                } else if (i11 == 2) {
                    rr3Var4.c(rr3Var);
                }
            }
            xnb xnbVar = (xnb) view;
            boolean z8 = xnbVar.e.h;
            if (!z8 && rr3Var4.g) {
                System.arraycopy(this.I.a, 0, rr3Var4.a, 0, 4);
            } else {
                rr3Var4.g = !rr3Var4.g;
            }
            if (rr3Var4.g) {
                i6 = brb.f6;
            } else {
                i6 = brb.e6;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (rr3Var4.g) {
                i7 = brb.f6;
            } else {
                i7 = brb.e6;
            }
            xnbVar.b(brb.w0(null, i7, false), z9);
            s0();
            boolean z10 = rr3Var4.g;
            s30 s30Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                s30Var.p(i12, 9);
            } else {
                s30Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ye7.t1(this.currentAccount).Y3.edit();
            edit.putString(this.K, rr3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                sr3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                sr3.q(i13).R = this.e;
            } else {
                sr3.q(i13).S = this.e;
            }
            edit.commit();
            xnbVar.setChecked(z9);
            sr3.q(this.currentAccount).g();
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
            final int x = sr3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = sr3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = sr3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = sr3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            zq7 zq7Var = (zq7) view;
            boolean z11 = zq7Var.e.h;
            if (i8 != this.storiesRow && ((!nd6.a0 || f > hm.L(76.0f)) && (nd6.a0 || f < view.getMeasuredWidth() - hm.L(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final jcd jcdVar = new jcd(getParentActivity(), (wqb) null);
                Object obj = jcdVar.b;
                my0 my0Var = (my0) obj;
                my0Var.v0 = false;
                my0Var.w0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((my0) obj).O = linearLayout;
                fh5 fh5Var = new fh5(getParentActivity(), brb.n5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    fh5Var.setText(nd6.M0(2131753776, null));
                } else if (i8 == this.videosRow) {
                    fh5Var.setText(nd6.M0(2131753765, null));
                } else {
                    fh5Var.setText(nd6.M0(2131753797, null));
                }
                linearLayout.addView(fh5Var, dve.c(-2.0f, -1));
                vn6[] vn6VarArr = new vn6[1];
                xnb[] xnbVarArr2 = new xnb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                unb[] unbVarArr = new unb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = nd6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    vn6[] vn6VarArr2 = vn6VarArr;
                    asb.X(textView, brb.j5, wqbVar);
                    um8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (nd6.a0) {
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
                    frameLayout.addView(textView, dve.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, dve.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    unbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = nd6.M0(2131753737, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = nd6.M0(2131753735, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = nd6.M0(2131753736, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = nd6.M0(2131753738, null);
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
                    unbVarArr[i16].setBackgroundDrawable(brb.L0(false));
                    a37 a37Var = unbVarArr[i16];
                    rr3 rr3Var5 = o;
                    int i18 = i8;
                    unb[] unbVarArr2 = unbVarArr;
                    t73 t73Var = new t73(this, (unb) frameLayout, unbVarArr2, i18, vn6VarArr2, xnbVarArr2, animatorSetArr);
                    i8 = i18;
                    a37Var.setOnClickListener(t73Var);
                    linearLayout.addView(unbVarArr2[i16], dve.c(50.0f, -1));
                    i16++;
                    o = rr3Var5;
                    unbVarArr = unbVarArr2;
                    vn6VarArr = vn6VarArr2;
                    i15 = 4;
                    wqbVar = null;
                }
                rr3 rr3Var6 = o;
                final vn6[] vn6VarArr3 = vn6VarArr;
                final unb[] unbVarArr3 = unbVarArr;
                if (i8 != this.photosRow) {
                    job jobVar = new job(getParentActivity());
                    v73 v73Var = new v73(this, getParentActivity(), i8, jobVar, xnbVarArr2, animatorSetArr);
                    xnb[] xnbVarArr3 = xnbVarArr2;
                    vn6VarArr3[0] = v73Var;
                    v73Var.setSize(rr3Var6.b[x]);
                    linearLayout.addView(vn6VarArr3[0], dve.o(-1, 50));
                    View xnbVar2 = new xnb(21, null, getParentActivity(), true);
                    xnbVarArr3[0] = xnbVar2;
                    linearLayout.addView(xnbVar2, dve.o(-1, 48));
                    xnbVarArr3[0].setOnClickListener(new l81(xnbVarArr3, (byte) 26));
                    asb.h(brb.a7, null, jobVar);
                    linearLayout.addView(jobVar, dve.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        vn6VarArr3[0].setText(nd6.M0(2131753792, null));
                        xnbVarArr3[0].f(nd6.M0(2131753772, null), rr3Var6.c, false);
                        jobVar.setText(nd6.a0("AutoDownloadPreloadVideoInfo", null, 2131753771, hm.i0(rr3Var6.b[x], false, false)));
                        rr3Var6 = rr3Var6;
                        xnbVarArr = xnbVarArr3;
                    } else {
                        vn6VarArr3[0].setText(nd6.M0(2131753793, null));
                        xnbVarArr3[0].f(nd6.M0(2131753774, null), rr3Var6.d, false);
                        jobVar.setText(nd6.M0(2131753773, null));
                        xnbVarArr = xnbVarArr3;
                    }
                } else {
                    vn6VarArr3[0] = null;
                    xnbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    asb.h(brb.d7, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    xnbVarArr = xnbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (unbVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            vn6VarArr3[0].a(null, false);
                            xnbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (rr3Var6.b[x] <= 2097152) {
                        xnbVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                linearLayout.addView(frameLayout2, dve.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = brb.n5;
                asb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(hm.o());
                textView2.setText(nd6.M0(2131752538, null).toUpperCase());
                textView2.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
                frameLayout2.addView(textView2, dve.e(-2, 36, 51));
                textView2.setOnClickListener(new l81(jcdVar, (byte) 27));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                asb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(hm.o());
                textView3.setText(nd6.M0(2131745642, null).toUpperCase());
                textView3.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
                frameLayout2.addView(textView3, dve.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.p0(unbVarArr3, i22, vn6VarArr3, x, xnbVarArr, i21, str3, str4, jcdVar, view);
                    }
                });
                showDialog((my0) obj);
                return;
            }
            rr3 rr3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    rr3Var4.c(rr3Var3);
                } else if (i24 == 1) {
                    rr3Var4.c(rr3Var2);
                } else if (i24 == 2) {
                    rr3Var4.c(rr3Var);
                }
            }
            if (i8 == this.storiesRow) {
                rr3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < rr3Var4.a.length) {
                        if ((rr3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = rr3Var4.a;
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
            SharedPreferences.Editor edit2 = ye7.t1(this.currentAccount).Y3.edit();
            edit2.putString(str5, rr3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                sr3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    sr3.q(i27).R = this.e;
                } else {
                    sr3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            zq7Var.setChecked(z11 ^ z2);
            u99 u99Var = this.b;
            View G = u99Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = u99Var.U(G);
            }
            if (U != null) {
                this.a.t(U, i8);
            }
            sr3.q(this.currentAccount).g();
            this.J = true;
            n0();
        }
    }

    public final void r0(upa upaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            rr3 rr3Var = (rr3) arrayList.get(i);
            if (rr3Var == this.E) {
                strArr[i] = nd6.M0(2131753794, null);
            } else if (rr3Var == this.F) {
                strArr[i] = nd6.M0(2131753790, null);
            } else if (rr3Var == this.G) {
                strArr[i] = nd6.M0(2131753795, null);
            } else {
                strArr[i] = nd6.M0(2131753801, null);
            }
        }
        upaVar.b(this.d, null, strArr);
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
