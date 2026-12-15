package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public ow8 Y;
    public gka a;
    public zc9 b;
    public c64 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public cka r;
    public int s;
    private int terminateAllSessionsRow;
    private int ttlRow;
    public final boolean w;
    public int x;
    public int y;

    public SessionsActivity(int i) {
        super(null);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.V = 0;
        this.w = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.qj));
        hashSet.add(Integer.valueOf(gyb.j7));
        hashSet.add(Integer.valueOf(gyb.oj));
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        new ro4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        eva evaVar = this.simpleActionBar;
        boolean z = this.w;
        if (!z) {
            evaVar.setTitle(ki6.M0(2131751414, null));
        } else {
            evaVar.setTitle(ki6.M0(2131742368, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 13));
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new gka(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.c = c64Var;
        c64Var.b();
        zc9 zc9Var = new zc9((byte) 4, context, this);
        this.b = zc9Var;
        zc9Var.y1();
        this.b.setLayoutManager(new ys((byte) 16, 1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        zc9 zc9Var2 = this.b;
        zc9Var2.X1 = true;
        zc9Var2.Y1 = false;
        frameLayout.addView(zc9Var2, l3f.c(-1.0f, -1));
        frameLayout.addView(this.c, l3f.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        this.b.setItemAnimator(ve3Var);
        this.b.setOnItemClickListener(new jc9(this, (byte) 8));
        if (!z) {
            cka ckaVar = new cka(this, context);
            this.r = ckaVar;
            frameLayout.addView(ckaVar, l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        s0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.w0) {
            q0(true);
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.b, 16, new Class[]{ywb.class, yl5.class, oia.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        int i = gyb.j7;
        arrayList.add(new kzb(this.b, 262148, new Class[]{ywb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.b, 262148, new Class[]{ywb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.k6));
        arrayList.add(new kzb(this.b, 262144, new Class[]{oia.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (jzb) null, gyb.C6));
        arrayList.add(new kzb(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (jzb) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final void k0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new xja(this, (byte) 2));
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new xja(this, (byte) 3));
    }

    public final void l0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.j0 = false;
            deVar.show();
            int i2 = this.K;
            ArrayList arrayList = this.d;
            if (!this.w) {
                if (i >= i2 && i < this.L) {
                    tL_authorization = (TLRPC.TL_authorization) arrayList.get(i - i2);
                } else {
                    tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.G);
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new kw8(this, deVar, tL_authorization, (byte) 13));
                return;
            }
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
            TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
            resetwebauthorization.hash = tL_webAuthorization.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new kw8(this, deVar, tL_webAuthorization, (byte) 14));
            if (zArr[0]) {
                oj7.s1(this.currentAccount).u(tL_webAuthorization.bot_id);
            }
        }
    }

    public final void m0(int i) {
        String str;
        int M;
        int M2;
        CharSequence charSequence;
        TLRPC.TL_authorization tL_authorization;
        boolean z;
        String x;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        ArrayList arrayList;
        String M0;
        int i6;
        boolean z3;
        float f = 4.0f;
        boolean z4 = true;
        if (i == this.ttlRow) {
            if (getParentActivity() != null) {
                int i7 = this.s;
                if (i7 <= 7) {
                    i6 = 0;
                } else if (i7 <= 93) {
                    i6 = 1;
                } else if (i7 <= 183) {
                    i6 = 2;
                } else {
                    i6 = 3;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M02 = ki6.M0(2131745187, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                String[] strArr = {ki6.G(1, "Weeks", new Object[0]), ki6.G(3, "Months", new Object[0]), ki6.G(6, "Months", new Object[0]), ki6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    ob9 ob9Var = new ob9(getParentActivity(), null);
                    float f2 = f;
                    ob9Var.setPadding(bm.M(f), 0, bm.M(f2), 0);
                    ob9Var.setTag(Integer.valueOf(i8));
                    ob9Var.a(gyb.v0(null, gyb.a7, false), gyb.v0(null, gyb.y5, false));
                    String str2 = strArr[i8];
                    if (i6 == i8) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ob9Var.b(str2, z3);
                    linearLayout.addView(ob9Var);
                    ob9Var.setBackground(gyb.c0(gyb.v0(null, gyb.c6, false), 2, -1));
                    ob9Var.setOnClickListener(new ny8(this, alertDialog$Builder, (byte) 14));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                showDialog(deVar);
                return;
            }
            return;
        }
        int i9 = this.terminateAllSessionsRow;
        boolean z5 = this.w;
        if (i == i9) {
            if (getParentActivity() != null) {
                ArrayList arrayList2 = this.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    ArrayList arrayList3 = this.f;
                    int size = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.User X1 = oj7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                        if (X1 != null) {
                            String p = wlc.p(X1);
                            if (!TextUtils.isEmpty(p)) {
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                                append.setSpan(new oic(o40.j("https://t.me/", p), (zwb) null), 0, append.length(), 33);
                                spannableStringBuilder.append((CharSequence) append);
                            } else {
                                spannableStringBuilder.append((CharSequence) wlc.r(X1));
                            }
                        }
                    }
                    dk.f0(getParentActivity(), ki6.M0(2131754056, null), ki6.M0(2131754057, null), ki6.V(null, null, 2131754256, spannableStringBuilder), ki6.M0(2131743765, null), new vja(this, (byte) 1), this.resourceProvider, false);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                de deVar2 = alertDialog$Builder2.a;
                if (!z5) {
                    deVar2.U = ki6.M0(2131754057, null);
                    deVar2.S = ki6.M0(2131754056, null);
                    M0 = ki6.M0(2131743765, null);
                } else {
                    deVar2.U = ki6.M0(2131754047, null);
                    deVar2.S = ki6.M0(2131743755, null);
                    M0 = ki6.M0(2131751350, null);
                }
                alertDialog$Builder2.j(M0, new aka(this, (byte) 1));
                alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                showDialog(deVar2);
                TextView textView = (TextView) deVar2.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, null);
                }
            }
        } else if (i >= this.M && i < this.N) {
            if (getParentActivity() != null && (arrayList = this.f) != null && !arrayList.isEmpty()) {
                int i11 = i - this.M;
                new ni2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new mi7(this, i11, (byte) 21), this.resourceProvider).show();
            }
        } else if (((i >= this.K && i < this.L) || ((i >= this.G && i < this.H) || i == this.y)) && getParentActivity() != null) {
            ArrayList arrayList4 = this.d;
            if (!z5) {
                if (i == this.y) {
                    tL_authorization = this.h;
                    z = true;
                } else {
                    int i12 = this.K;
                    if (i >= i12 && i < this.L) {
                        tL_authorization = (TLRPC.TL_authorization) arrayList4.get(i - i12);
                    } else {
                        tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.G);
                    }
                    z = false;
                }
                if (tL_authorization != null) {
                    dka dkaVar = new dka(this);
                    ?? vy0Var = new vy0(getParentActivity(), false);
                    vy0Var.Q0 = true;
                    Activity parentActivity = getParentActivity();
                    vy0Var.h1 = tL_authorization;
                    vy0Var.i1 = this;
                    vy0Var.G();
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    ?? imageView = new ImageView(parentActivity);
                    vy0Var.j1 = imageView;
                    imageView.setOnClickListener(new fia(vy0Var));
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    linearLayout2.addView((View) imageView, l3f.t(70, 70, 1, 0, 16, 0, 0));
                    TextView textView2 = new TextView(parentActivity);
                    zu2.r(textView2, 2, 20.0f);
                    izb.X(textView2, gyb.A6, null);
                    textView2.setGravity(17);
                    linearLayout2.addView(textView2, l3f.t(-1, -2, 1, 21, 12, 21, 0));
                    TextView textView3 = new TextView(parentActivity);
                    izb.X(textView3, gyb.s6, null);
                    textView3.setTextSize(2, 13.0f);
                    textView3.setGravity(17);
                    linearLayout2.addView(textView3, l3f.t(-1, -2, 1, 21, 4, 21, 21));
                    if ((tL_authorization.flags & 1) != 0) {
                        x = ki6.M0(2131747468, null);
                    } else {
                        x = ki6.x(tL_authorization.date_active, true);
                    }
                    textView3.setText(x);
                    StringBuilder sb = new StringBuilder();
                    if (tL_authorization.device_model.length() != 0) {
                        sb.append(tL_authorization.device_model);
                    }
                    if (sb.length() == 0) {
                        if (tL_authorization.platform.length() != 0) {
                            sb.append(tL_authorization.platform);
                        }
                        if (tL_authorization.system_version.length() != 0) {
                            if (tL_authorization.platform.length() != 0) {
                                sb.append(" ");
                            }
                            sb.append(tL_authorization.system_version);
                        }
                    }
                    textView2.setText(sb);
                    String lowerCase = tL_authorization.platform.toLowerCase();
                    if (lowerCase.isEmpty()) {
                        lowerCase = tL_authorization.system_version.toLowerCase();
                    }
                    String lowerCase2 = tL_authorization.device_model.toLowerCase();
                    if (lowerCase2.contains("safari")) {
                        i4 = gyb.O7;
                        i3 = 2131624186;
                    } else if (lowerCase2.contains("edge")) {
                        i4 = gyb.O7;
                        i3 = 2131624008;
                    } else if (lowerCase2.contains("chrome")) {
                        i4 = gyb.O7;
                        i3 = 2131623986;
                    } else if (lowerCase2.contains("firefox")) {
                        i4 = gyb.I7;
                        i3 = 2131624025;
                    } else if (!lowerCase2.contains("opera") && !lowerCase2.contains("firefox") && !lowerCase2.contains("vivaldi")) {
                        if (lowerCase.contains("ubuntu")) {
                            i4 = gyb.N7;
                            i3 = 2131624312;
                        } else if (lowerCase.contains("linux")) {
                            i4 = gyb.N7;
                            i3 = 2131624082;
                        } else if (lowerCase.contains("ios")) {
                            if (lowerCase2.contains("ipad")) {
                                i5 = 2131624073;
                            } else {
                                i5 = 2131624074;
                            }
                            i3 = i5;
                            i4 = gyb.N7;
                        } else {
                            if (lowerCase.contains("windows")) {
                                i4 = gyb.M7;
                            } else if (lowerCase.contains("macos")) {
                                i4 = gyb.M7;
                                i3 = 2131624085;
                            } else if (lowerCase.contains("android")) {
                                i4 = gyb.L7;
                                i3 = 2131623937;
                            } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                                i4 = gyb.M7;
                            } else {
                                i4 = gyb.O7;
                                i3 = 2131623986;
                            }
                            i3 = 2131624362;
                        }
                        z4 = true;
                    } else {
                        if (lowerCase2.contains("opera")) {
                            i2 = 2131231048;
                        } else if (lowerCase2.contains("firefox")) {
                            i2 = 2131231047;
                        } else {
                            i2 = 2131231049;
                        }
                        i3 = i2;
                        i4 = gyb.O7;
                        z4 = false;
                    }
                    ShapeDrawable H = gyb.H(bm.M(42.0f), gyb.v0(null, i4, false));
                    ezb M3 = izb.M(i4);
                    imageView.setBackground(H);
                    izb.j(imageView, H, M3, null, null);
                    if (z4) {
                        imageView.f(i3, 50, 50, new int[]{0, gyb.v0(null, i4, false)});
                    } else {
                        imageView.setImageDrawable(vy0Var.getContext().getDrawable(i3));
                    }
                    j02 j02Var = new j02(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_name);
                    sb2.append(" ");
                    sb2.append(tL_authorization.app_version);
                    ((TextView) j02Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(2131231795).mutate();
                    View view = j02Var.c;
                    int i13 = gyb.g6;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    izb.x((ImageView) view, mutate, i13, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) j02Var.e).setText(ki6.M0(2131754207, null));
                    linearLayout2.addView(j02Var);
                    if (tL_authorization.country.length() != 0) {
                        j02 j02Var2 = new j02(parentActivity, false);
                        ((TextView) j02Var2.d).setText(tL_authorization.country);
                        Drawable mutate2 = parentActivity.getDrawable(2131232219).mutate();
                        View view2 = j02Var2.c;
                        izb.x((ImageView) view2, mutate2, i13, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) j02Var2.e).setText(ki6.M0(2131748475, null));
                        j02Var2.setOnClickListener(new gia(vy0Var, tL_authorization));
                        j02Var2.setOnLongClickListener(new hia(vy0Var, tL_authorization));
                        int i14 = gyb.c6;
                        zv9 c0 = gyb.c0(gyb.v0(null, i14, false), 2, -1);
                        ezb M4 = izb.M(i14);
                        j02Var2.setBackground(c0);
                        izb.j(j02Var2, c0, null, M4, null);
                        linearLayout2.addView(j02Var2);
                        j02Var.b = true;
                        j02Var = j02Var2;
                    }
                    if (tL_authorization.ip.length() != 0) {
                        j02 j02Var3 = new j02(parentActivity, false);
                        ((TextView) j02Var3.d).setText(tL_authorization.ip);
                        Drawable mutate3 = parentActivity.getDrawable(2131232204).mutate();
                        View view3 = j02Var3.c;
                        izb.x((ImageView) view3, mutate3, i13, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) j02Var3.e).setText(ki6.M0(2131748823, null));
                        j02Var3.setOnClickListener(new iia(vy0Var, tL_authorization));
                        j02Var3.setOnLongClickListener(new jia(vy0Var, tL_authorization));
                        int i15 = gyb.c6;
                        zv9 c02 = gyb.c0(gyb.v0(null, i15, false), 2, -1);
                        ezb M5 = izb.M(i15);
                        j02Var3.setBackground(c02);
                        izb.j(j02Var3, c02, null, M5, null);
                        linearLayout2.addView(j02Var3);
                        z2 = true;
                        j02Var.b = true;
                        j02Var = j02Var3;
                    } else {
                        z2 = true;
                    }
                    int i16 = tL_authorization.api_id;
                    if (i16 != 2040 && i16 != 2496) {
                        j02 j02Var4 = new j02(parentActivity, z2);
                        ((TextView) j02Var4.d).setText(ki6.M0(2131754708, null));
                        Drawable mutate4 = parentActivity.getDrawable(2131232365).mutate();
                        View view4 = j02Var4.c;
                        izb.x((ImageView) view4, mutate4, i13, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((Switch) j02Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                        int i17 = gyb.c6;
                        zv9 c03 = gyb.c0(gyb.v0(null, i17, false), 7, -1);
                        ezb M6 = izb.M(i17);
                        j02Var4.setBackground(c03);
                        izb.j(j02Var4, c03, null, M6, null);
                        j02Var4.setOnClickListener(new kia(vy0Var, j02Var4, tL_authorization));
                        j02Var.b = true;
                        ((TextView) j02Var4.e).setText(ki6.M0(2131754707, null));
                        linearLayout2.addView(j02Var4);
                        j02Var = j02Var4;
                    }
                    if (tL_authorization.api_id != 22) {
                        j02 j02Var5 = new j02(parentActivity, true);
                        ((TextView) j02Var5.d).setText(ki6.M0(2131754710, null));
                        Drawable mutate5 = parentActivity.getDrawable(2131232093).mutate();
                        View view5 = j02Var5.c;
                        izb.x((ImageView) view5, mutate5, i13, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) j02Var5.f).c(!tL_authorization.call_requests_disabled, false);
                        int i18 = gyb.c6;
                        zv9 c04 = gyb.c0(gyb.v0(null, i18, false), 7, -1);
                        ezb M7 = izb.M(i18);
                        j02Var5.setBackground(c04);
                        izb.j(j02Var5, c04, null, M7, null);
                        j02Var5.setOnClickListener(new lia(vy0Var, j02Var5, tL_authorization));
                        j02Var.b = true;
                        ((TextView) j02Var5.e).setText(ki6.M0(2131754709, null));
                        linearLayout2.addView(j02Var5);
                    }
                    if (!z) {
                        TextView textView4 = new TextView(parentActivity);
                        textView4.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                        textView4.setGravity(17);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setTypeface(bm.o());
                        textView4.setText(ki6.M0(2131743761, null));
                        izb.X(textView4, gyb.Bi, null);
                        int M8 = bm.M(24.0f);
                        int i19 = gyb.ea;
                        int v0 = gyb.v0(null, i19, false);
                        int i20 = gyb.X5;
                        int o = hp2.o(gyb.v0(null, i20, false), 120);
                        zv9 g0 = gyb.g0(M8, M8, M8, M8, v0, o, o);
                        ezb M9 = izb.M(i19);
                        ezb g = izb.g(i20, 120);
                        textView4.setBackground(g0);
                        izb.j(textView4, g0, M9, g, null);
                        linearLayout2.addView(textView4, l3f.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView4.setOnClickListener(new mia(vy0Var, dkaVar, tL_authorization, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    vy0Var.N = scrollView;
                    vy0Var.show();
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            de deVar3 = alertDialog$Builder3.a;
            if (!z5) {
                deVar3.U = ki6.M0(2131743760, null);
                deVar3.S = ki6.M0(2131754058, null);
                charSequence = ki6.M0(2131743765, null);
            } else {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                deVar3.U = ki6.a0("TerminateWebSessionText", null, 2131743757, tL_webAuthorization.domain);
                deVar3.S = ki6.M0(2131743756, null);
                CharSequence M03 = ki6.M0(2131751350, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = oj7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                if (X12 != null) {
                    str = wlc.k(X12, true);
                } else {
                    str = "";
                }
                dj2 dj2Var = new dj2(getParentActivity(), 1);
                dj2Var.setBackgroundDrawable(gyb.K0(false));
                dj2Var.e(ki6.a0("TerminateWebSessionStop", null, 2131743758, str), "", false, false, false);
                if (ki6.a0) {
                    M = bm.M(16.0f);
                } else {
                    M = bm.M(8.0f);
                }
                if (ki6.a0) {
                    M2 = bm.M(8.0f);
                } else {
                    M2 = bm.M(16.0f);
                }
                dj2Var.setPadding(M, 0, M2, 0);
                frameLayout.addView(dj2Var, l3f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                dj2Var.setOnClickListener(new xe(zArr, (byte) 13));
                deVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            }
            alertDialog$Builder3.j(charSequence, new wf(this, i, zArr, (byte) 16));
            alertDialog$Builder3.g(ki6.M0(2131752564, null), null);
            showDialog(deVar3);
            TextView textView5 = (TextView) deVar3.d(-1);
            if (textView5 != null) {
                izb.X(textView5, gyb.k7, null);
            }
        }
    }

    public final void n0() {
        h51.a(this.currentAccount).b();
    }

    public final void o0(Boolean bool) {
        ArrayList arrayList;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = oj7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new xja(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new xja(this, (byte) 1));
    }

    @Override
    public final void onBecomeFullyHidden() {
        cka ckaVar = this.r;
        if (ckaVar != null) {
            ckaVar.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        s0();
        q0(false);
        if (!this.w) {
            h51.a(this.currentAccount).c(new vja(this, (byte) 0));
        }
        uv7.f(this.currentAccount).b(this, uv7.w0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.f(this.currentAccount).n(this, uv7.w0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        cka ckaVar = this.r;
        if (ckaVar != null) {
            ckaVar.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        cka ckaVar = this.r;
        if (ckaVar != null) {
            ckaVar.d(0, true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                zb1.k0(getParentActivity(), 2, new fka(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = bm.V2(ki6.M0(2131746145, null));
            alertDialog$Builder.j(ki6.M0(2131746942, null), new aka(this, (byte) 0));
            alertDialog$Builder.g(ki6.M0(2131751731, null), null);
            int i2 = gyb.F5;
            alertDialog$Builder.l(2131624120, 72, gyb.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gka gkaVar = this.a;
        if (gkaVar != null) {
            gkaVar.f();
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.X = true;
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof hka) {
                    ((hka) childAt).b.invalidate();
                }
            }
        }
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            oj7.s1(this.currentAccount).k4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            s0();
        }
        gka gkaVar = this.a;
        if (gkaVar != null) {
            gkaVar.f();
        }
        ow8 ow8Var = this.Y;
        if (ow8Var != null) {
            ow8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                bm.g3(new yja(this, z, (byte) 0), 2500L);
            }
        }
    }

    public final void q0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) {
                public final SessionsActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (r3) {
                        case 0:
                            final SessionsActivity sessionsActivity = this.b;
                            final boolean z2 = z;
                            bm.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r5;
                                    boolean z3 = z2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    SessionsActivity sessionsActivity2 = sessionsActivity;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity2.e;
                                            ArrayList arrayList2 = sessionsActivity2.d;
                                            sessionsActivity2.n = false;
                                            if (tL_error2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                                int size = authorizationsVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                    if ((tL_authorization.flags & 1) != 0) {
                                                        sessionsActivity2.h = tL_authorization;
                                                    } else if (tL_authorization.password_pending) {
                                                        arrayList.add(tL_authorization);
                                                    } else {
                                                        arrayList2.add(tL_authorization);
                                                    }
                                                }
                                                sessionsActivity2.s = authorizationsVar.authorization_ttl_days;
                                                sessionsActivity2.s0();
                                                ow8 ow8Var = sessionsActivity2.Y;
                                                if (ow8Var != null) {
                                                    ow8Var.a();
                                                }
                                            }
                                            gka gkaVar = sessionsActivity2.a;
                                            if (gkaVar != null) {
                                                gkaVar.f();
                                            }
                                            ow8 ow8Var2 = sessionsActivity2.Y;
                                            if (ow8Var2 != null) {
                                                ow8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    bm.g3(new yja(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity2.p0(tLObject2, tL_error2, z3);
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            bm.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r5;
                                    boolean z32 = z3;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    SessionsActivity sessionsActivity22 = sessionsActivity2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity22.e;
                                            ArrayList arrayList2 = sessionsActivity22.d;
                                            sessionsActivity22.n = false;
                                            if (tL_error2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                                int size = authorizationsVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                    if ((tL_authorization.flags & 1) != 0) {
                                                        sessionsActivity22.h = tL_authorization;
                                                    } else if (tL_authorization.password_pending) {
                                                        arrayList.add(tL_authorization);
                                                    } else {
                                                        arrayList2.add(tL_authorization);
                                                    }
                                                }
                                                sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                                sessionsActivity22.s0();
                                                ow8 ow8Var = sessionsActivity22.Y;
                                                if (ow8Var != null) {
                                                    ow8Var.a();
                                                }
                                            }
                                            gka gkaVar = sessionsActivity22.a;
                                            if (gkaVar != null) {
                                                gkaVar.f();
                                            }
                                            ow8 ow8Var2 = sessionsActivity22.Y;
                                            if (ow8Var2 != null) {
                                                ow8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    bm.g3(new yja(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity22.p0(tLObject2, tL_error2, z32);
                                            return;
                                    }
                                }
                            });
                            return;
                    }
                }
            }), this.classGuid);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) {
            public final SessionsActivity b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (r3) {
                    case 0:
                        final SessionsActivity sessionsActivity = this.b;
                        final boolean z2 = z;
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r5;
                                boolean z32 = z2;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                SessionsActivity sessionsActivity22 = sessionsActivity;
                                switch (b) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (tL_error2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                            int size = authorizationsVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                if ((tL_authorization.flags & 1) != 0) {
                                                    sessionsActivity22.h = tL_authorization;
                                                } else if (tL_authorization.password_pending) {
                                                    arrayList.add(tL_authorization);
                                                } else {
                                                    arrayList2.add(tL_authorization);
                                                }
                                            }
                                            sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                            sessionsActivity22.s0();
                                            ow8 ow8Var = sessionsActivity22.Y;
                                            if (ow8Var != null) {
                                                ow8Var.a();
                                            }
                                        }
                                        gka gkaVar = sessionsActivity22.a;
                                        if (gkaVar != null) {
                                            gkaVar.f();
                                        }
                                        ow8 ow8Var2 = sessionsActivity22.Y;
                                        if (ow8Var2 != null) {
                                            ow8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                bm.g3(new yja(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.p0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r5;
                                boolean z32 = z3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                SessionsActivity sessionsActivity22 = sessionsActivity2;
                                switch (b) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (tL_error2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                            int size = authorizationsVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                if ((tL_authorization.flags & 1) != 0) {
                                                    sessionsActivity22.h = tL_authorization;
                                                } else if (tL_authorization.password_pending) {
                                                    arrayList.add(tL_authorization);
                                                } else {
                                                    arrayList2.add(tL_authorization);
                                                }
                                            }
                                            sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                            sessionsActivity22.s0();
                                            ow8 ow8Var = sessionsActivity22.Y;
                                            if (ow8Var != null) {
                                                ow8Var.a();
                                            }
                                        }
                                        gka gkaVar = sessionsActivity22.a;
                                        if (gkaVar != null) {
                                            gkaVar.f();
                                        }
                                        ow8 ow8Var2 = sessionsActivity22.Y;
                                        if (ow8Var2 != null) {
                                            ow8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                bm.g3(new yja(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.p0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        }), this.classGuid);
    }

    public final void r0() {
        this.W = true;
    }

    public final void s0() {
        this.S = 0;
        this.x = -1;
        this.y = -1;
        this.terminateAllSessionsRow = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.T = -1;
        this.ttlRow = -1;
        this.U = -1;
        if (!this.w && getMessagesController().n4.S0.f) {
            int i = this.S;
            this.Q = i;
            this.S = i + 2;
            this.R = i + 1;
        }
        if (this.n) {
            if (!this.w) {
                int i2 = this.S;
                this.x = i2;
                this.S = i2 + 2;
                this.y = i2 + 1;
                return;
            }
            return;
        }
        if (this.h != null) {
            int i3 = this.S;
            this.x = i3;
            this.S = i3 + 2;
            this.y = i3 + 1;
        }
        if (this.e.isEmpty() && this.d.isEmpty()) {
            this.terminateAllSessionsRow = -1;
            this.E = -1;
            if (!this.w && this.h == null) {
                this.P = -1;
            } else {
                int i4 = this.S;
                this.S = i4 + 1;
                this.P = i4;
            }
        } else {
            int i5 = this.S;
            this.terminateAllSessionsRow = i5;
            this.S = i5 + 2;
            this.E = i5 + 1;
            this.P = -1;
        }
        if (!this.e.isEmpty()) {
            int i6 = this.S;
            int i7 = i6 + 1;
            this.S = i7;
            this.F = i6;
            this.G = i7;
            int size = this.e.size() + i7;
            this.H = size;
            this.S = size + 1;
            this.I = size;
        }
        if (!this.d.isEmpty()) {
            int i8 = this.S;
            this.S = i8 + 1;
            this.J = i8;
            ArrayList arrayList = this.f;
            if (arrayList != null && !arrayList.isEmpty()) {
                int i9 = this.S;
                this.M = i9;
                int size2 = this.f.size() + i9;
                this.S = size2;
                this.N = size2;
            }
            int i10 = this.S;
            this.K = i10;
            this.L = this.d.size() + i10;
            int size3 = this.d.size() + this.S;
            this.S = size3 + 1;
            this.O = size3;
        } else {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                int i11 = this.S;
                int i12 = i11 + 1;
                this.S = i12;
                this.J = i11;
                this.M = i12;
                int size4 = this.f.size() + i12;
                this.N = size4;
                this.S = size4 + 1;
                this.O = size4;
            }
        }
        if (this.s > 0) {
            int i13 = this.S;
            this.T = i13;
            this.ttlRow = i13 + 1;
            this.S = i13 + 3;
            this.U = i13 + 2;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
