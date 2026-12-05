package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class w0d extends e {
    public byte a;
    public kyc b;
    public LinearLayout c;
    public b61 d;
    public ImageView e;
    public ScrollView f;
    public ya6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public w0d() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder a0(String str) {
        char c;
        if (str == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (i3 > 0 && i3 % 4 == 0) {
                int i4 = i3 % 24;
                if (i4 == 0) {
                    c = '\n';
                } else {
                    c = ' ';
                }
                spannableStringBuilder.append(c);
                if (i4 == 0) {
                    i2++;
                }
                i = spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i3));
            if (i3 % 4 == 3) {
                int i5 = i2 + 1;
                if (i2 % 2 == 1) {
                    al alVar = new al(false);
                    alVar.b = 191;
                    spannableStringBuilder.setSpan(alVar, i, spannableStringBuilder.length(), 33);
                }
                i = spannableStringBuilder.length();
                i2 = i5;
            }
        }
        return spannableStringBuilder;
    }

    public final void Z(Context context) {
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((b3d) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            b3d b3dVar = new b3d(i3, this.resourceProvider, context, z);
            b3dVar.setOnTextChangedListener(new v0d(this, (byte) 1));
            b3dVar.setOnPasteListener(new eqc(this, i3, (byte) 5));
            b3dVar.setOnNextListener(new yic(this, i3, b3dVar, (byte) 4));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(b3dVar, j0f.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(b3dVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((b3d) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void b0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                c41.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.y())) {
                new m75(this.currentAccount, getParentActivity(), str).C();
            }
            pl.f3(new ixc(this, eVar, (byte) 8), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ag6.M0(2131742674, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131742673, null);
        a10.u(null, 2131742654, alertDialog$Builder, null);
    }

    public final void c0() {
        byte[] bArr;
        String str;
        FrameLayout frameLayout;
        byte[] bytes;
        if (this.d.R) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((b3d) obj).getWord().toLowerCase().trim());
        }
        int max = Math.max(0, arrayList.size() - 1);
        ArrayList arrayList3 = new ArrayList();
        try {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                arrayList3.add(((String) obj2).getBytes(StandardCharsets.UTF_8));
                long length = max + bytes.length;
                max = (int) length;
                if (length != max) {
                    throw new ArithmeticException();
                }
            }
            byte[] bArr2 = new byte[max];
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                if (i4 > 0) {
                    bArr2[i3] = 32;
                    i3++;
                }
                byte[] bArr3 = (byte[]) arrayList3.get(i4);
                System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
                i3 += bArr3.length;
            }
            v65 v65Var = new v65(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(v65Var);
                    } catch (Exception e) {
                        ef4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = ag6.M0(2131742674, null);
                        qdVar.U = ag6.M0(2131742673, null);
                        alertDialog$Builder.j(ag6.M0(2131742654, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(v65Var);
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            jwb.X(textView, lvb.G6, this.resourceProvider);
                            textView.setText(a0(str));
                            textView.setPadding(pl.M(10.0f), pl.M(12.0f), pl.M(10.0f), pl.M(12.0f));
                            textView.setTypeface(pl.p1("fonts/rmono.ttf"));
                            int M = pl.M(10.0f);
                            int i5 = lvb.a7;
                            ShapeDrawable b0 = lvb.b0(M, lvb.v0(i5, this.resourceProvider));
                            fwb M2 = jwb.M(i5);
                            hvb hvbVar = this.resourceProvider;
                            textView.setBackground(b0);
                            jwb.j(textView, b0, M2, null, hvbVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, j0f.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        qd qdVar2 = alertDialog$Builder2.a;
                        qdVar2.S = ag6.M0(2131742456, null);
                        qdVar2.U = ag6.M0(2131742455, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(ag6.M0(2131747505, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c D = c.D(this.currentAccount);
                        D.c.q(nic.h(this.currentAccount).e(), bArr, v65Var, new xx9(this, D, (byte) 22));
                    }
                } else {
                    this.d.setLoading(true);
                    c D2 = c.D(this.currentAccount);
                    e eVar = null;
                    String y = D2.y();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    D2.K(false, true, v65Var, new jv0((Object) this, y, (Object) D2, (Object) eVar, (byte) 23));
                }
                v65Var.close();
            } catch (Throwable th) {
                try {
                    v65Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } finally {
            int size3 = arrayList3.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList3.get(i6);
                i6++;
                Arrays.fill((byte[]) obj3, (byte) 0);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        bua buaVar = new bua(context, null);
        this.fragmentView = buaVar;
        jwb.h(lvb.d6, this.resourceProvider, buaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, pl.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new ql1(this, (byte) 12));
        ((FrameLayout) this.fragmentView).addView(scrollView, j0f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(36.0f), 0, pl.M(36.0f), pl.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, j0f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = lvb.G6;
        jwb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231247);
        ImageView imageView3 = this.e;
        int i3 = lvb.i6;
        jwb.R(imageView3, lvb.f0(lvb.v0(i3, this.resourceProvider), 3, -1), null, jwb.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final w0d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w0d w0dVar = this.b;
                switch (b) {
                    case 0:
                        w0dVar.finishFragment();
                        return;
                    default:
                        w0dVar.c0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, j0f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        bf0Var.setAspectFit(true);
        bf0Var.getImageReceiver().d = pl.u0();
        sw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "📝", "100_100");
        bf0Var.getImageReceiver().N(1);
        linearLayout.addView(bf0Var, j0f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        jwb.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742596;
        } else {
            i = 2131742686;
        }
        textView.setText(ag6.M0(i, null));
        linearLayout.addView(textView, j0f.t(-1, -2, 1, 32, 0, 32, 10));
        ya6 ya6Var = new ya6(context, null);
        this.h = ya6Var;
        ya6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        jwb.X(this.h, lvb.z6, this.resourceProvider);
        jwb.G(this.h, lvb.Xc, this.resourceProvider);
        byte[] bArr = this.s;
        ya6 ya6Var2 = this.h;
        if (bArr != null) {
            ya6Var2.setText(pl.P2(ag6.M0(2131742717, null), -1, 0, new v0d(this, (byte) 0), null));
        } else {
            ya6Var2.setText(ag6.V(null, null, 2131742682, 12));
        }
        linearLayout.addView(this.h, j0f.t(-1, -2, 1, 32, 0, 32, 8));
        kyc kycVar = new kyc(context, new CharSequence[]{ag6.G(12, "WalletPhraseWords", new Object[0]), ag6.G(24, "WalletPhraseWords", new Object[0])}, new pw9(this, (byte) 27), this.resourceProvider);
        this.b = kycVar;
        kycVar.e = true;
        kycVar.updateColors();
        this.b.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, j0f.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, j0f.t(-1, -2, 1, 0, 16, 0, 0));
        b61 b61Var = new b61(this.resourceProvider, context, true);
        this.d = b61Var;
        b61Var.f();
        this.d.setText(ag6.M0(2131742685, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final w0d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w0d w0dVar = this.b;
                switch (b) {
                    case 0:
                        w0dVar.finishFragment();
                        return;
                    default:
                        w0dVar.c0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, j0f.t(-1, 48, 1, 0, 24, 0, 0));
        Z(context);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((b3d) obj).getWord().isEmpty()) {
                    break;
                }
            } else {
                z = true;
                break;
            }
        }
        this.d.setEnabled(z);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams;
        ScrollView scrollView = this.f;
        if (scrollView != null) {
            scrollView.setPadding(i, pl.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = pl.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final tad onInsetsInternal(View view, tad tadVar) {
        this.n = tadVar.a.f(8).d;
        return super.onInsetsInternal(view, tadVar);
    }
}
