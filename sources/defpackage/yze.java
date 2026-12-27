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
public final class yze extends e {
    public byte a;
    public jxe b;
    public LinearLayout c;
    public z71 d;
    public ImageView e;
    public ScrollView f;
    public pj6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public yze() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder i0(String str) {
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
                    lm lmVar = new lm(false);
                    lmVar.b = 191;
                    spannableStringBuilder.setSpan(lmVar, i, spannableStringBuilder.length(), 33);
                }
                i = spannableStringBuilder.length();
                i2 = i5;
            }
        }
        return spannableStringBuilder;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        b6b b6bVar = new b6b(context, null);
        this.fragmentView = b6bVar;
        qsd.h(ord.X5, this.resourceProvider, b6bVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, an.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new pn1(this, (byte) 15));
        ((FrameLayout) this.fragmentView).addView(scrollView, tzg.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, tzg.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = ord.A6;
        qsd.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231250);
        ImageView imageView3 = this.e;
        int i3 = ord.c6;
        qsd.R(imageView3, ord.d0(ord.u0(i3, this.resourceProvider), 3, -1), null, qsd.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final yze b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yze yzeVar = this.b;
                switch (b) {
                    case 0:
                        yzeVar.finishFragment();
                        return;
                    default:
                        yzeVar.k0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, tzg.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setAspectFit(true);
        vg0Var.getImageReceiver().d = an.u0();
        q57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "📝", "100_100");
        vg0Var.getImageReceiver().M(1);
        linearLayout.addView(vg0Var, tzg.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        qsd.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742446;
        } else {
            i = 2131742537;
        }
        textView.setText(qo6.M0(i, null));
        linearLayout.addView(textView, tzg.t(-1, -2, 1, 32, 0, 32, 10));
        pj6 pj6Var = new pj6(context, null);
        this.h = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        qsd.X(this.h, ord.t6, this.resourceProvider);
        qsd.G(this.h, ord.Rc, this.resourceProvider);
        byte[] bArr = this.s;
        pj6 pj6Var2 = this.h;
        if (bArr != null) {
            pj6Var2.setText(an.S2(qo6.M0(2131742568, null), -1, 0, new wze(this, (byte) 0), null));
        } else {
            pj6Var2.setText(qo6.V(null, null, 2131742533, 12));
        }
        linearLayout.addView(this.h, tzg.t(-1, -2, 1, 32, 0, 32, 8));
        jxe jxeVar = new jxe(context, new CharSequence[]{qo6.G(12, "WalletPhraseWords", new Object[0]), qo6.G(24, "WalletPhraseWords", new Object[0])}, new gue(this, (byte) 2), this.resourceProvider);
        this.b = jxeVar;
        jxeVar.e = true;
        jxeVar.updateColors();
        this.b.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, tzg.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, tzg.t(-1, -2, 1, 0, 16, 0, 0));
        z71 z71Var = new z71(this.resourceProvider, context, true);
        this.d = z71Var;
        z71Var.f();
        this.d.setText(qo6.M0(2131742536, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final yze b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yze yzeVar = this.b;
                switch (b) {
                    case 0:
                        yzeVar.finishFragment();
                        return;
                    default:
                        yzeVar.k0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, tzg.t(-1, 48, 1, 0, 24, 0, 0));
        h0(context);
        l0();
        return this.fragmentView;
    }

    public final void h0(Context context) {
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((e2f) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            e2f e2fVar = new e2f(i3, this.resourceProvider, context, z);
            e2fVar.setOnTextChangedListener(new wze(this, (byte) 1));
            e2fVar.setOnPasteListener(new hhe(this, i3, (byte) 6));
            e2fVar.setOnNextListener(new uud(this, i3, e2fVar, (byte) 10));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(e2fVar, tzg.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(e2fVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((e2f) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                x51.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.A())) {
                new hf5(this.currentAccount, getParentActivity(), str).C();
            }
            an.i3(new lse(this, eVar, (byte) 21), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = qo6.M0(2131742525, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131742524, null);
        w50.v(null, 2131742505, alertDialog$Builder, null);
    }

    public final void k0() {
        byte[] bArr;
        String str;
        FrameLayout frameLayout;
        byte[] bytes;
        if (this.d.U) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((e2f) obj).getWord().toLowerCase().trim());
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
            re5 re5Var = new re5(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(re5Var);
                    } catch (Exception e) {
                        mk4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = qo6.M0(2131742525, null);
                        dfVar.X = qo6.M0(2131742524, null);
                        alertDialog$Builder.j(qo6.M0(2131742505, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(re5Var);
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            qsd.X(textView, ord.A6, this.resourceProvider);
                            textView.setText(i0(str));
                            textView.setPadding(an.M(10.0f), an.M(12.0f), an.M(10.0f), an.M(12.0f));
                            textView.setTypeface(an.r1("fonts/rmono.ttf"));
                            int M = an.M(10.0f);
                            int i5 = ord.U6;
                            ShapeDrawable Z = ord.Z(M, ord.u0(i5, this.resourceProvider));
                            msd M2 = qsd.M(i5);
                            krd krdVar = this.resourceProvider;
                            textView.setBackground(Z);
                            qsd.j(textView, Z, M2, null, krdVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, tzg.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = qo6.M0(2131742303, null);
                        dfVar2.X = qo6.M0(2131742302, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c F = c.F(this.currentAccount);
                        F.c.q(mfe.h(this.currentAccount).e(), bArr, re5Var, new xze(this, F, (byte) 0));
                    }
                } else {
                    this.d.setLoading(true);
                    c F2 = c.F(this.currentAccount);
                    e eVar = null;
                    String A = F2.A();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    F2.M(false, true, re5Var, new bx0((Object) this, A, (Object) F2, (Object) eVar, (byte) 25));
                }
                re5Var.close();
            } catch (Throwable th) {
                try {
                    re5Var.close();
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

    public final void l0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((e2f) obj).getWord().isEmpty()) {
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
    public final void onInsets(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams;
        ScrollView scrollView = this.f;
        if (scrollView != null) {
            scrollView.setPadding(i, an.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = an.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final w9f onInsetsInternal(View view, w9f w9fVar) {
        this.n = w9fVar.a.f(8).d;
        return super.onInsetsInternal(view, w9fVar);
    }
}
