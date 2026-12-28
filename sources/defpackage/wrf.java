package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class wrf extends q4f {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public j1b Q;
    public l7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public v61 d0;
    public TL_wallet.nftItem e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public y79 h0;
    public r45 n;
    public boolean r;
    public v3a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final jx2 M = new jx2(this, (byte) 7);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final z59 Y = new z59(this, (byte) 1);

    public static void l0(View view, boolean z, boolean z2) {
        float f;
        float f2;
        view.animate().cancel();
        view.setEnabled(z);
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 0.5f;
        }
        int i = 0;
        if (!z2) {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
            return;
        }
        view.setVisibility(0);
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(h63.h).withEndAction(new dc8(view, z, (byte) 25)).start();
    }

    public static boolean m0(qzc qzcVar) {
        if (qzcVar != null && !qzcVar.bot && !qzcVar.self && !n6f.z(qzcVar) && !n6f.C(qzcVar.id)) {
            return true;
        }
        return false;
    }

    public static String t0(String str) {
        Uri y1 = cof.y1(str);
        if ("ton".equalsIgnoreCase(y1.getScheme())) {
            if ("transfer".equalsIgnoreCase(y1.getAuthority()) && y1.getPathSegments().size() == 1) {
                String str2 = y1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!cof.F0(y1)) {
            return null;
        } else {
            String z1 = cof.z1(y1);
            if (z1 != null) {
                return "@".concat(z1);
            }
            String queryParameter = y1.getQueryParameter("to");
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            if (!queryParameter.startsWith("@") && !queryParameter.matches("[a-zA-Z0-9_]{1,32}")) {
                if (!WalletEngine2.isValidRecipientAddress(queryParameter)) {
                    return null;
                }
                return queryParameter;
            }
            if (queryParameter.startsWith("@")) {
                queryParameter = queryParameter.substring(1);
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            return "@".concat(queryParameter);
        }
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.a.z1();
        boolean z = true;
        this.a.setSectionsDrawBackground(true);
        xa xaVar = this.a;
        xaVar.j3.r = false;
        xaVar.l(new hsa(this, (byte) 24));
        j1b j1bVar = new j1b((byte) 13, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        l7 l7Var = new l7(context);
        this.R = l7Var;
        cke.X(l7Var, aje.A6, getResourceProvider());
        l7 l7Var2 = this.R;
        yje K = cke.K(0.72f, aje.B6);
        cke.n(l7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(ki6.M0(2131742641, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        j1bVar.addView(this.R, nqh.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(ki6.M0(2131742478, null));
        TextView textView2 = this.S;
        int i = aje.h6;
        cke.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(nm.o());
        this.S.setGravity(17);
        this.S.setSingleLine(true);
        this.S.setMinWidth(nm.M(58.0f));
        this.S.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        int q1 = aje.q1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = nm.M(16.0f);
        int q12 = aje.q1(0.18f, getThemedColor(i));
        cke.R(textView3, aje.h0(M, M, M, M, q1, q12, q12), cke.K(0.1f, i), cke.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new rrf(this, (byte) 2));
        cxh.b(this.S, 0.04f, 1.2f);
        j1bVar.addView(this.S, nqh.d(-2, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new e2f(this, (byte) 6));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(2131232709);
        cke.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        cke.R(this.T, aje.d0(aje.q1(0.12f, getThemedColor(i)), 1, -1), null, cke.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(ki6.M0(2131742449, null));
        this.T.setOnClickListener(new rrf(this, (byte) 3));
        j1bVar.addView(this.T, nqh.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        s0(false);
        this.Q = j1bVar;
        v3a v3aVar = new v3a(true);
        this.x = v3aVar;
        v3aVar.a = new vrf(this, (byte) 0);
        getNotificationCenter().b(this.M, yv7.U0);
        sy6.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        xl7.b0(i2).a.b(new mu(i2, 0, new qrf(this), (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(nm.M(14.0f), nm.M(10.0f), nm.M(14.0f), nm.M(10.0f));
        int themedColor = getThemedColor(aje.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, themedColor), themedColor, themedColor}));
        v61 v61Var = new v61(getResourceProvider(), context, true);
        v61Var.setRoundRadius(24);
        this.d0 = v61Var;
        v61Var.setText(ki6.M0(2131742597, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new rrf(this, (byte) 1));
        v61 v61Var2 = this.d0;
        if (v61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            v61Var2.setEnabled(z);
        }
        this.Z.addView(this.d0, nqh.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.Z, nqh.e(-1, 68, 87));
        this.a.j3.O(false);
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        float f;
        ArrayList arrayList2;
        int i;
        int i2;
        int i3;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (this.Q != null) {
            arrayList.add(d3f.F(nm.M(4.0f)));
            o4fVar.V();
            arrayList.add(d3f.v(ki6.M0(2131742462, null)));
            j1b j1bVar = this.Q;
            d3f d3fVar = new d3f(-1);
            d3fVar.c = j1bVar;
            d3fVar.A = 50;
            arrayList.add(d3fVar);
            o4fVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            int i4 = 0;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(aje.d0(getThemedColor(aje.c6), 2, -1));
                    boolean z = ki6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable I = aje.I(nm.M(46.0f), getThemedColor(aje.xi));
                    this.b0 = I;
                    imageView.setImageDrawable(new vo2(I, getParentActivity().getResources().getDrawable(2131231842).mutate()));
                    int i5 = i3 | 16;
                    if (z) {
                        f2 = 0.0f;
                    } else {
                        f2 = 11.0f;
                    }
                    if (z) {
                        f3 = 11.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    frameLayout.addView(imageView, nqh.d(46, 46.0f, i5, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    rh4.u(16.0f, 2131742541, 1, textView, null);
                    cke.X(textView, aje.A6, getResourceProvider());
                    textView.setTypeface(nm.o());
                    textView.setSingleLine();
                    textView.setGravity(i3);
                    if (z) {
                        f4 = 16.0f;
                    } else {
                        f4 = 72.0f;
                    }
                    if (z) {
                        f5 = 72.0f;
                    } else {
                        f5 = 16.0f;
                    }
                    frameLayout.addView(textView, nqh.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    cke.X(this.L, aje.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i3);
                    TextView textView3 = this.L;
                    if (z) {
                        f6 = 16.0f;
                    } else {
                        f6 = 72.0f;
                    }
                    if (z) {
                        f7 = 72.0f;
                    } else {
                        f7 = 16.0f;
                    }
                    frameLayout.addView(textView3, nqh.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new rrf(this, (byte) 0));
                    this.K = frameLayout;
                }
                TextView textView4 = this.J;
                String str = this.H;
                if (str == null) {
                    str = ki6.M0(2131742541, null);
                }
                textView4.setText(str);
                this.L.setText(this.y);
                arrayList.add(d3f.F(nm.M(12.0f)));
                o4fVar.V();
                FrameLayout frameLayout2 = this.K;
                d3f d3fVar2 = new d3f(-1);
                d3fVar2.c = frameLayout2;
                d3fVar2.A = 60;
                arrayList.add(d3fVar2);
                o4fVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = sy6.e0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList3.get(i6);
                    i6++;
                    float f9 = f8;
                    qzc b2 = getMessagesController().b2(Long.valueOf(((tsc) obj).peer.user_id));
                    if (m0(b2) && hashSet.add(Long.valueOf(b2.id))) {
                        arrayList2.add(b2);
                    }
                    f8 = f9;
                }
                f = f8;
                ArrayList arrayList4 = this.s;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    qzc qzcVar = (qzc) obj2;
                    if (hashSet.add(Long.valueOf(qzcVar.id))) {
                        arrayList2.add(qzcVar);
                    }
                }
            } else {
                f = 12.0f;
                arrayList2 = this.w;
            }
            int size3 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                qzc qzcVar2 = (qzc) obj3;
                if (i8 == 0) {
                    arrayList.add(d3f.F(nm.M(f)));
                    o4fVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(d3f.v(ki6.M0(2131745934, null)));
                    }
                }
                d3f x = d3f.x(qzcVar2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = nm.s0(qzcVar2.first_name, qzcVar2.last_name, trim);
                    String p = n6f.p(qzcVar2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = nm.s0(h50.i("@", p), null, "@".concat(trim));
                    }
                    i2 = i4;
                    x.G = new bg7(qzcVar2, x.m, x.n, (byte) 21);
                } else {
                    i2 = i4;
                }
                arrayList.add(x);
                i8++;
                i4 = i2;
            }
            int i10 = i4;
            if (this.P) {
                if (i8 == 0) {
                    arrayList.add(d3f.F(nm.M(f)));
                    o4fVar.V();
                }
                if (this.H != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i11 = i10; i11 < i; i11++) {
                    arrayList.add(d3f.q((-1) - i11, 18));
                }
            }
            if (i8 > 0 || this.P) {
                o4fVar.U();
            }
            if (!this.P && i8 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                String M0 = ki6.M0(2131745363, null);
                Object[] objArr = new Object[1];
                objArr[i10] = lowerCase;
                arrayList.add(d32.i(ki6.a0(null, null, 2131742447, objArr), M0));
            }
        }
    }

    @Override
    public final CharSequence i0() {
        int i;
        if (this.e == null) {
            i = 2131742442;
        } else {
            i = 2131742340;
        }
        return ki6.M0(i, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        Object obj = d3fVar.H;
        if (obj instanceof qzc) {
            qzc qzcVar = (qzc) obj;
            int i = this.currentAccount;
            xl7.b0(i).a.b(new bo0(i, qzcVar.id, (byte) 2));
            nm.x1(this.R);
            u0(qzcVar, null);
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void n0(String str) {
        String t0 = t0(str);
        if (!this.isFinished && this.R != null && t0 != null) {
            if (t0.startsWith("@")) {
                int i = this.currentAccount;
                gj7.w1(i).e2().a(t0.substring(1), null, new fs0(i, new srf(this, (byte) 1), (byte) 6));
                return;
            }
            this.R.setText(t0);
            l7 l7Var = this.R;
            l7Var.setSelection(l7Var.length());
            nm.x1(this.R);
            u0(null, t0);
        }
    }

    public final void o0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        fs0 fs0Var = new fs0(this, i, (byte) 7);
        ?? tLMethod = new TLMethod();
        tLMethod.endpoint = "/api/v3/dns/records";
        tLMethod.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new jg2(str, fs0Var, (byte) 22), gj7.w1(i2).x3, 0);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        y79 y79Var = this.h0;
        if (y79Var != null) {
            if (z) {
                y79Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        y79 y79Var = this.h0;
        if (y79Var != null) {
            y79Var.g();
            nm.F2(this.h0);
            this.h0 = null;
        }
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        TextView textView = this.S;
        if (textView != null) {
            textView.animate().cancel();
        }
        ImageView imageView = this.T;
        if (imageView != null) {
            imageView.animate().cancel();
        }
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
        }
        getNotificationCenter().n(this.M, yv7.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            nm.r(runnable);
        }
        r45 r45Var = this.n;
        if (r45Var != null) {
            r45Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        w0();
    }

    @Override
    public final g0g onInsetsInternal(View view, g0g g0gVar) {
        this.f0 = g0gVar.a.f(8).d;
        return super.onInsetsInternal(view, g0gVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        y79 y79Var = this.h0;
        if (y79Var != null) {
            y79Var.g();
            nm.F2(this.h0);
            this.h0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                q0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = nm.X2(ki6.M0(2131746067, null));
            alertDialog$Builder.j(ki6.M0(2131746865, null), new qrf(this));
            alertDialog$Builder.g(ki6.M0(2131751695, null), null);
            int i2 = aje.F5;
            alertDialog$Builder.l(2131624137, 72, aje.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            z59 z59Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(z59Var);
            this.X.addPrimaryClipChangedListener(z59Var);
        }
        s0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(aje.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{aje.q1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                aje.B1(getThemedColor(aje.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        nm.F2(this.navigationBarFadeView);
        this.navigationBarFadeView = null;
        w0();
    }

    public final void p0(c cVar, qzc qzcVar, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.d0.setLoading(false);
        if (wallettransaction != null && c.b(this.f, cVar.A())) {
            if (qzcVar != null) {
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                wallettransactionpeeruser.user_id = qzcVar.id;
                wallettransactionpeeruser.address = str;
                wallettransaction.peer = wallettransactionpeeruser;
            }
            cof.V0(getParentActivity(), this.currentAccount, wallettransaction, new ex1(this, cVar, qzcVar, str, (byte) 2), new o7b(this, (byte) 17), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        u41 b0 = u41.b0(this);
        if (str2 == null) {
            str2 = ki6.M0(2131742615, null);
        }
        b0.f0(str2, false);
    }

    public final void q0() {
        if (getParentActivity() != null && this.h0 == null && this.T != null) {
            nm.x1(this.R);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.h0 = y79.k(this, this.T, new tb((byte) 15), new srf(this, (byte) 0), new trf(this, (byte) 0));
            }
        }
    }

    public final void r0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (!TextUtils.isEmpty(str) && this.y == null && this.H == null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = getMessagesController().N;
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                yxb yxbVar = (yxb) obj;
                if (yxbVar != null && yxbVar.id > 0) {
                    qzc b2 = getMessagesController().b2(Long.valueOf(yxbVar.id));
                    if (m0(b2) && (((r = n6f.r(b2)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = n6f.p(b2)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                        if (hashSet.add(Long.valueOf(b2.id))) {
                            arrayList.add(b2);
                        }
                    }
                }
            }
            ArrayList arrayList3 = this.x.e;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TLObject tLObject = (TLObject) obj2;
                if (tLObject instanceof qzc) {
                    qzc qzcVar = (qzc) tLObject;
                    if (m0(qzcVar) && hashSet.add(Long.valueOf(qzcVar.id))) {
                        arrayList.add(qzcVar);
                    }
                }
            }
            xa xaVar = this.a;
            if (xaVar != null) {
                xaVar.j3.O(true);
                return;
            }
            return;
        }
        xa xaVar2 = this.a;
        if (xaVar2 != null) {
            xaVar2.j3.O(true);
        }
    }

    public final void s0(boolean z) {
        if (!this.r && this.R != null && this.T != null) {
            ClipboardManager clipboardManager = this.X;
            if (clipboardManager != null) {
                this.W = clipboardManager.hasPrimaryClip();
            } else {
                this.W = false;
            }
            x0(z);
        }
    }

    public final void u0(qzc qzcVar, String str) {
        String str2;
        nrf nrfVar;
        if (this.e == null) {
            if (qzcVar != null) {
                nrfVar = new nrf(qzcVar);
            } else {
                nrf nrfVar2 = new nrf(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.H;
                } else {
                    str2 = null;
                }
                nrfVar2.I0(str2);
                nrfVar = nrfVar2;
            }
            presentFragment(nrfVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.d0.setLoading(true);
            c F = c.F(this.currentAccount);
            bg7 bg7Var = new bg7(this, F, qzcVar, (byte) 22);
            if (qzcVar != null) {
                F.p0(qzcVar, new yf7(this, bg7Var, (byte) 22));
            } else {
                bg7Var.a(str);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.F(this.currentAccount).A();
    }

    public final void w0() {
        int max = Math.max(0, this.f0 - this.e0);
        xa xaVar = this.a;
        if (xaVar != null) {
            di0.i(xaVar, getSimpleGlassTopInset(), this.e0, a.getCurrentActionBarHeight(), nm.M(68.0f) + max);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(nm.M(14.0f), nm.M(10.0f), nm.M(14.0f), nm.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = nm.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(h63.h).start();
                this.g0 = max;
            }
        }
    }

    public final void x0(boolean z) {
        boolean z2;
        float f;
        int M;
        if (this.T != null) {
            boolean z3 = true;
            if (this.R.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 || !this.W) {
                z3 = false;
            }
            if (this.U != z3 || !z) {
                this.U = z3;
                l0(this.S, z3, z);
            }
            if (this.V != z2 || !z) {
                this.V = z2;
                l0(this.T, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.R.getLayoutParams();
            if (this.U) {
                this.S.measure(0, 0);
                M = this.S.getMeasuredWidth() + nm.M(70.0f);
            } else {
                if (this.V) {
                    f = 60.0f;
                } else {
                    f = 8.0f;
                }
                M = nm.M(f);
            }
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
