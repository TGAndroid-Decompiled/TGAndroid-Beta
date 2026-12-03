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
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements zr7 {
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
    public xs8 Y;
    public jga a;
    public r1a b;
    public e54 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public fga r;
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
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.p7));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        new kn4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        ara araVar = this.simpleActionBar;
        boolean z = this.w;
        if (!z) {
            araVar.setTitle(of6.M0(2131751412, null));
        } else {
            araVar.setTitle(of6.M0(2131742455, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 13));
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new jga(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.c = e54Var;
        e54Var.b();
        r1a r1aVar = new r1a((byte) 2, context, this);
        this.b = r1aVar;
        r1aVar.y1();
        this.b.setLayoutManager(new ls((byte) 16, 1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        r1a r1aVar2 = this.b;
        r1aVar2.X1 = true;
        r1aVar2.Y1 = false;
        frameLayout.addView(r1aVar2, sye.c(-1.0f, -1));
        frameLayout.addView(this.c, sye.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        this.b.setItemAnimator(yd3Var);
        this.b.setOnItemClickListener(new c99(this, (byte) 7));
        if (!z) {
            fga fgaVar = new fga(this, context);
            this.r = fgaVar;
            frameLayout.addView(fgaVar, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        r0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.u0) {
            p0(true);
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{nsb.class, fj5.class, sea.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        int i = wtb.p7;
        arrayList.add(new wub(this.b, 262148, new Class[]{nsb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 262148, new Class[]{nsb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.q6));
        arrayList.add(new wub(this.b, 262144, new Class[]{sea.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (vub) null, wtb.I6));
        arrayList.add(new wub(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    public final int i0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new aga(this, (byte) 2));
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new aga(this, (byte) 3));
    }

    public final void k0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            pd pdVar = new pd(3, null, getParentActivity());
            pdVar.j0 = false;
            pdVar.show();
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new ss8(this, pdVar, tL_authorization, (byte) 12));
                return;
            }
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
            TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
            resetwebauthorization.hash = tL_webAuthorization.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new ss8(this, pdVar, tL_webAuthorization, (byte) 13));
            if (zArr[0]) {
                yg7.s1(this.currentAccount).u(tL_webAuthorization.bot_id);
            }
        }
    }

    public final void l0(int i) {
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
                String M02 = of6.M0(2131745268, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M02;
                String[] strArr = {of6.G(1, "Weeks", new Object[0]), of6.G(3, "Months", new Object[0]), of6.G(6, "Months", new Object[0]), of6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    s79 s79Var = new s79(getParentActivity(), null);
                    float f2 = f;
                    s79Var.setPadding(ol.M(f), 0, ol.M(f2), 0);
                    s79Var.setTag(Integer.valueOf(i8));
                    s79Var.a(wtb.w0(null, wtb.g7, false), wtb.w0(null, wtb.E5, false));
                    String str2 = strArr[i8];
                    if (i6 == i8) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    s79Var.b(str2, z3);
                    linearLayout.addView(s79Var);
                    s79Var.setBackground(wtb.f0(wtb.w0(null, wtb.i6, false), 2, -1));
                    s79Var.setOnClickListener(new v29(this, alertDialog$Builder, (byte) 12));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                showDialog(pdVar);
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
                        TLRPC.User X1 = yg7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                        if (X1 != null) {
                            String p = lhc.p(X1);
                            if (!TextUtils.isEmpty(p)) {
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                                append.setSpan(new fec(z00.i("https://t.me/", p), (osb) null), 0, append.length(), 33);
                                spannableStringBuilder.append((CharSequence) append);
                            } else {
                                spannableStringBuilder.append((CharSequence) lhc.r(X1));
                            }
                        }
                    }
                    qj.f0(getParentActivity(), of6.M0(2131754056, null), of6.M0(2131754057, null), of6.V(null, null, 2131754256, spannableStringBuilder), of6.M0(2131743848, null), new yfa(this, (byte) 1), this.resourceProvider, false);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                pd pdVar2 = alertDialog$Builder2.a;
                if (!z5) {
                    pdVar2.U = of6.M0(2131754057, null);
                    pdVar2.S = of6.M0(2131754056, null);
                    M0 = of6.M0(2131743848, null);
                } else {
                    pdVar2.U = of6.M0(2131754047, null);
                    pdVar2.S = of6.M0(2131743838, null);
                    M0 = of6.M0(2131751348, null);
                }
                alertDialog$Builder2.j(M0, new dga(this, (byte) 1));
                alertDialog$Builder2.g(of6.M0(2131752562, null), null);
                showDialog(pdVar2);
                TextView textView = (TextView) pdVar2.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                }
            }
        } else if (i >= this.M && i < this.N) {
            if (getParentActivity() != null && (arrayList = this.f) != null && !arrayList.isEmpty()) {
                int i11 = i - this.M;
                new th2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new mi7(this, i11, (byte) 18), this.resourceProvider).show();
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
                    gga ggaVar = new gga(this);
                    ?? ky0Var = new ky0(getParentActivity(), false);
                    ky0Var.Q0 = true;
                    Activity parentActivity = getParentActivity();
                    ky0Var.h1 = tL_authorization;
                    ky0Var.i1 = this;
                    ky0Var.F();
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                    ?? imageView = new ImageView(parentActivity);
                    ky0Var.j1 = imageView;
                    imageView.setOnClickListener(new jea(ky0Var));
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    linearLayout2.addView((View) imageView, sye.t(70, 70, 1, 0, 16, 0, 0));
                    TextView textView2 = new TextView(parentActivity);
                    wt2.t(textView2, 2, 20.0f);
                    uub.X(textView2, wtb.G6, null);
                    textView2.setGravity(17);
                    linearLayout2.addView(textView2, sye.t(-1, -2, 1, 21, 12, 21, 0));
                    TextView textView3 = new TextView(parentActivity);
                    uub.X(textView3, wtb.y6, null);
                    textView3.setTextSize(2, 13.0f);
                    textView3.setGravity(17);
                    linearLayout2.addView(textView3, sye.t(-1, -2, 1, 21, 4, 21, 21));
                    if ((tL_authorization.flags & 1) != 0) {
                        x = of6.M0(2131747540, null);
                    } else {
                        x = of6.x(tL_authorization.date_active, true);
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
                        i4 = wtb.U7;
                        i3 = 2131624185;
                    } else if (lowerCase2.contains("edge")) {
                        i4 = wtb.U7;
                        i3 = 2131624008;
                    } else if (lowerCase2.contains("chrome")) {
                        i4 = wtb.U7;
                        i3 = 2131623986;
                    } else if (lowerCase2.contains("firefox")) {
                        i4 = wtb.O7;
                        i3 = 2131624025;
                    } else if (!lowerCase2.contains("opera") && !lowerCase2.contains("firefox") && !lowerCase2.contains("vivaldi")) {
                        if (lowerCase.contains("ubuntu")) {
                            i4 = wtb.T7;
                            i3 = 2131624311;
                        } else if (lowerCase.contains("linux")) {
                            i4 = wtb.T7;
                            i3 = 2131624081;
                        } else if (lowerCase.contains("ios")) {
                            if (lowerCase2.contains("ipad")) {
                                i5 = 2131624072;
                            } else {
                                i5 = 2131624073;
                            }
                            i3 = i5;
                            i4 = wtb.T7;
                        } else {
                            if (lowerCase.contains("windows")) {
                                i4 = wtb.S7;
                            } else if (lowerCase.contains("macos")) {
                                i4 = wtb.S7;
                                i3 = 2131624084;
                            } else if (lowerCase.contains("android")) {
                                i4 = wtb.R7;
                                i3 = 2131623937;
                            } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                                i4 = wtb.S7;
                            } else {
                                i4 = wtb.U7;
                                i3 = 2131623986;
                            }
                            i3 = 2131624361;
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
                        i4 = wtb.U7;
                        z4 = false;
                    }
                    ShapeDrawable K = wtb.K(ol.M(42.0f), wtb.w0(null, i4, false));
                    qub M3 = uub.M(i4);
                    imageView.setBackground(K);
                    uub.j(imageView, K, M3, null, null);
                    if (z4) {
                        imageView.f(i3, 50, 50, new int[]{0, wtb.w0(null, i4, false)});
                    } else {
                        imageView.setImageDrawable(ky0Var.getContext().getDrawable(i3));
                    }
                    d02 d02Var = new d02(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_name);
                    sb2.append(" ");
                    sb2.append(tL_authorization.app_version);
                    ((TextView) d02Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(2131231794).mutate();
                    View view = d02Var.c;
                    int i13 = wtb.m6;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    uub.x((ImageView) view, mutate, i13, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) d02Var.e).setText(of6.M0(2131754207, null));
                    linearLayout2.addView(d02Var);
                    if (tL_authorization.country.length() != 0) {
                        d02 d02Var2 = new d02(parentActivity, false);
                        ((TextView) d02Var2.d).setText(tL_authorization.country);
                        Drawable mutate2 = parentActivity.getDrawable(2131232217).mutate();
                        View view2 = d02Var2.c;
                        uub.x((ImageView) view2, mutate2, i13, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) d02Var2.e).setText(of6.M0(2131748500, null));
                        d02Var2.setOnClickListener(new kea(ky0Var, tL_authorization));
                        d02Var2.setOnLongClickListener(new lea(ky0Var, tL_authorization));
                        int i14 = wtb.i6;
                        eg0 f0 = wtb.f0(wtb.w0(null, i14, false), 2, -1);
                        qub M4 = uub.M(i14);
                        d02Var2.setBackground(f0);
                        uub.j(d02Var2, f0, null, M4, null);
                        linearLayout2.addView(d02Var2);
                        d02Var.b = true;
                        d02Var = d02Var2;
                    }
                    if (tL_authorization.ip.length() != 0) {
                        d02 d02Var3 = new d02(parentActivity, false);
                        ((TextView) d02Var3.d).setText(tL_authorization.ip);
                        Drawable mutate3 = parentActivity.getDrawable(2131232202).mutate();
                        View view3 = d02Var3.c;
                        uub.x((ImageView) view3, mutate3, i13, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) d02Var3.e).setText(of6.M0(2131748848, null));
                        d02Var3.setOnClickListener(new mea(ky0Var, tL_authorization));
                        d02Var3.setOnLongClickListener(new nea(ky0Var, tL_authorization));
                        int i15 = wtb.i6;
                        eg0 f02 = wtb.f0(wtb.w0(null, i15, false), 2, -1);
                        qub M5 = uub.M(i15);
                        d02Var3.setBackground(f02);
                        uub.j(d02Var3, f02, null, M5, null);
                        linearLayout2.addView(d02Var3);
                        z2 = true;
                        d02Var.b = true;
                        d02Var = d02Var3;
                    } else {
                        z2 = true;
                    }
                    int i16 = tL_authorization.api_id;
                    if (i16 != 2040 && i16 != 2496) {
                        d02 d02Var4 = new d02(parentActivity, z2);
                        ((TextView) d02Var4.d).setText(of6.M0(2131754708, null));
                        Drawable mutate4 = parentActivity.getDrawable(2131232363).mutate();
                        View view4 = d02Var4.c;
                        uub.x((ImageView) view4, mutate4, i13, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((Switch) d02Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                        int i17 = wtb.i6;
                        eg0 f03 = wtb.f0(wtb.w0(null, i17, false), 7, -1);
                        qub M6 = uub.M(i17);
                        d02Var4.setBackground(f03);
                        uub.j(d02Var4, f03, null, M6, null);
                        d02Var4.setOnClickListener(new oea(ky0Var, d02Var4, tL_authorization));
                        d02Var.b = true;
                        ((TextView) d02Var4.e).setText(of6.M0(2131754707, null));
                        linearLayout2.addView(d02Var4);
                        d02Var = d02Var4;
                    }
                    if (tL_authorization.api_id != 22) {
                        d02 d02Var5 = new d02(parentActivity, true);
                        ((TextView) d02Var5.d).setText(of6.M0(2131754710, null));
                        Drawable mutate5 = parentActivity.getDrawable(2131232091).mutate();
                        View view5 = d02Var5.c;
                        uub.x((ImageView) view5, mutate5, i13, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) d02Var5.f).c(!tL_authorization.call_requests_disabled, false);
                        int i18 = wtb.i6;
                        eg0 f04 = wtb.f0(wtb.w0(null, i18, false), 7, -1);
                        qub M7 = uub.M(i18);
                        d02Var5.setBackground(f04);
                        uub.j(d02Var5, f04, null, M7, null);
                        d02Var5.setOnClickListener(new pea(ky0Var, d02Var5, tL_authorization));
                        d02Var.b = true;
                        ((TextView) d02Var5.e).setText(of6.M0(2131754709, null));
                        linearLayout2.addView(d02Var5);
                    }
                    if (!z) {
                        TextView textView4 = new TextView(parentActivity);
                        textView4.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                        textView4.setGravity(17);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setTypeface(ol.o());
                        textView4.setText(of6.M0(2131743844, null));
                        uub.X(textView4, wtb.Ji, null);
                        int M8 = ol.M(24.0f);
                        int i19 = wtb.ka;
                        int w0 = wtb.w0(null, i19, false);
                        int i20 = wtb.d6;
                        int o = lo2.o(wtb.w0(null, i20, false), 120);
                        eg0 i0 = wtb.i0(M8, M8, M8, M8, w0, o, o);
                        qub M9 = uub.M(i19);
                        qub g = uub.g(i20, 120);
                        textView4.setBackground(i0);
                        uub.j(textView4, i0, M9, g, null);
                        linearLayout2.addView(textView4, sye.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView4.setOnClickListener(new qea(ky0Var, ggaVar, tL_authorization, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    ky0Var.N = scrollView;
                    ky0Var.show();
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            pd pdVar3 = alertDialog$Builder3.a;
            if (!z5) {
                pdVar3.U = of6.M0(2131743843, null);
                pdVar3.S = of6.M0(2131754058, null);
                charSequence = of6.M0(2131743848, null);
            } else {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                pdVar3.U = of6.a0("TerminateWebSessionText", null, 2131743840, tL_webAuthorization.domain);
                pdVar3.S = of6.M0(2131743839, null);
                CharSequence M03 = of6.M0(2131751348, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = yg7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                if (X12 != null) {
                    str = lhc.k(X12, true);
                } else {
                    str = "";
                }
                ii2 ii2Var = new ii2(getParentActivity(), 1);
                ii2Var.setBackgroundDrawable(wtb.L0(false));
                ii2Var.e(of6.a0("TerminateWebSessionStop", null, 2131743841, str), "", false, false, false);
                if (of6.a0) {
                    M = ol.M(16.0f);
                } else {
                    M = ol.M(8.0f);
                }
                if (of6.a0) {
                    M2 = ol.M(8.0f);
                } else {
                    M2 = ol.M(16.0f);
                }
                ii2Var.setPadding(M, 0, M2, 0);
                frameLayout.addView(ii2Var, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ii2Var.setOnClickListener(new ke(zArr, (byte) 13));
                pdVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            }
            alertDialog$Builder3.j(charSequence, new jf(this, i, zArr, (byte) 16));
            alertDialog$Builder3.g(of6.M0(2131752562, null), null);
            showDialog(pdVar3);
            TextView textView5 = (TextView) pdVar3.c(-1);
            if (textView5 != null) {
                uub.X(textView5, wtb.q7, null);
            }
        }
    }

    public final void m0() {
        w41.a(this.currentAccount).b();
    }

    public final void n0(Boolean bool) {
        ArrayList arrayList;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = yg7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new aga(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new aga(this, (byte) 1));
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            yg7.s1(this.currentAccount).i4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            r0();
        }
        jga jgaVar = this.a;
        if (jgaVar != null) {
            jgaVar.f();
        }
        xs8 xs8Var = this.Y;
        if (xs8Var != null) {
            xs8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                ol.e3(new bga(this, z, (byte) 0), 2500L);
            }
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        fga fgaVar = this.r;
        if (fgaVar != null) {
            fgaVar.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        r0();
        p0(false);
        if (!this.w) {
            w41.a(this.currentAccount).c(new yfa(this, (byte) 0));
        }
        ds7.f(this.currentAccount).b(this, ds7.u0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, ds7.u0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        fga fgaVar = this.r;
        if (fgaVar != null) {
            fgaVar.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        fga fgaVar = this.r;
        if (fgaVar != null) {
            fgaVar.d(0, true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                lb1.j0(getParentActivity(), 2, new iga(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = ol.T2(of6.M0(2131746217, null));
            alertDialog$Builder.j(of6.M0(2131747014, null), new dga(this, (byte) 0));
            alertDialog$Builder.g(of6.M0(2131751729, null), null);
            int i2 = wtb.L5;
            alertDialog$Builder.l(2131624119, 72, wtb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        jga jgaVar = this.a;
        if (jgaVar != null) {
            jgaVar.f();
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.X = true;
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof kga) {
                    ((kga) childAt).b.invalidate();
                }
            }
        }
    }

    public final void p0(final boolean z) {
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
                            ol.d3(new Runnable() {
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
                                                sessionsActivity2.r0();
                                                xs8 xs8Var = sessionsActivity2.Y;
                                                if (xs8Var != null) {
                                                    xs8Var.a();
                                                }
                                            }
                                            jga jgaVar = sessionsActivity2.a;
                                            if (jgaVar != null) {
                                                jgaVar.f();
                                            }
                                            xs8 xs8Var2 = sessionsActivity2.Y;
                                            if (xs8Var2 != null) {
                                                xs8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    ol.e3(new bga(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity2.o0(tLObject2, tL_error2, z3);
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            ol.d3(new Runnable() {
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
                                                sessionsActivity22.r0();
                                                xs8 xs8Var = sessionsActivity22.Y;
                                                if (xs8Var != null) {
                                                    xs8Var.a();
                                                }
                                            }
                                            jga jgaVar = sessionsActivity22.a;
                                            if (jgaVar != null) {
                                                jgaVar.f();
                                            }
                                            xs8 xs8Var2 = sessionsActivity22.Y;
                                            if (xs8Var2 != null) {
                                                xs8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    ol.e3(new bga(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity22.o0(tLObject2, tL_error2, z32);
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
                        ol.d3(new Runnable() {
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
                                            sessionsActivity22.r0();
                                            xs8 xs8Var = sessionsActivity22.Y;
                                            if (xs8Var != null) {
                                                xs8Var.a();
                                            }
                                        }
                                        jga jgaVar = sessionsActivity22.a;
                                        if (jgaVar != null) {
                                            jgaVar.f();
                                        }
                                        xs8 xs8Var2 = sessionsActivity22.Y;
                                        if (xs8Var2 != null) {
                                            xs8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                ol.e3(new bga(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.o0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        ol.d3(new Runnable() {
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
                                            sessionsActivity22.r0();
                                            xs8 xs8Var = sessionsActivity22.Y;
                                            if (xs8Var != null) {
                                                xs8Var.a();
                                            }
                                        }
                                        jga jgaVar = sessionsActivity22.a;
                                        if (jgaVar != null) {
                                            jgaVar.f();
                                        }
                                        xs8 xs8Var2 = sessionsActivity22.Y;
                                        if (xs8Var2 != null) {
                                            xs8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                ol.e3(new bga(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.o0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        }), this.classGuid);
    }

    public final void q0() {
        this.W = true;
    }

    public final void r0() {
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
        if (!this.w && getMessagesController().l4.T0.f) {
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
