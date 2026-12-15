package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class z3d extends vjc implements ov7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout j0(Activity activity, ayb aybVar, int i, String str) {
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = eyb.A6;
        gzb.s(imageView, i2, aybVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        k.addView(imageView, j3f.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        gzb.X(textView, i2, aybVar);
        textView.setText(bm.V2(str));
        k.addView(textView, j3f.p(-1, -2, 1.0f, 16));
        return k;
    }

    public static LinearLayout k0(int i, int i2, ayb aybVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = qs9.i(context, 1);
        int i4 = i;
        while (i4 < i2) {
            LinearLayout linearLayout = new LinearLayout(context);
            int i5 = 0;
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(context);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(8388613);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 1.0f);
            gzb.X(textView, eyb.t6, aybVar);
            StringBuilder sb = new StringBuilder();
            int i6 = i4 + 1;
            sb.append(i6);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = dt8.m(linearLayout, textView, j3f.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(bm.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            gzb.X(m, eyb.A6, aybVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, j3f.o(-2, -2));
            if (i4 != i) {
                i5 = 10;
            }
            i3.addView(linearLayout, j3f.t(-2, -2, 8388611, 0, i5, 0, 0));
            i4 = i6;
        }
        return i3;
    }

    public static void l0(Activity activity, ArrayList arrayList, ayb aybVar, iwc iwcVar) {
        vy0 vy0Var;
        vy0 i = dt8.i(activity, false, 1, aybVar);
        LinearLayout k = zu2.k(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(24.0f), 0, 0);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        qy6.d0(bm.u0()).f2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(mf0Var, j3f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        dt8.y(textView, eyb.A6, aybVar, null, 2131742412);
        linearLayout.addView(textView, j3f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        dt8.y(textView2, eyb.t6, aybVar, null, 2131742570);
        textView2.setMaxWidth(bm.M(330.0f));
        textView2.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, j3f.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout k0 = k0(0, size, aybVar, activity, arrayList);
        LinearLayout k02 = k0(size, arrayList.size(), aybVar, activity, arrayList);
        linearLayout3.addView(k0, j3f.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), j3f.o(10, 0));
        linearLayout3.addView(k02, j3f.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, j3f.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, j3f.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        k.addView(linearLayout, j3f.o(-1, -2));
        o61 o61Var = new o61(aybVar, activity, true);
        o61Var.setRoundRadius(24);
        k.addView(o61Var, j3f.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = k;
        i.G();
        if (iwcVar != null) {
            int i2 = eyb.k7;
            o61Var.setColor(eyb.u0(i2, aybVar));
            if (o61Var.getBackground() != null) {
                Drawable background = o61Var.getBackground();
                czb M = gzb.M(i2);
                o61Var.setBackground(background);
                gzb.j(o61Var, background, M, null, aybVar);
            }
            o61Var.setText(ii6.M0(2131742695, null));
            vy0Var = i;
            o61Var.setOnClickListener(new wg(activity, aybVar, iwcVar, vy0Var, (byte) 19));
        } else {
            vy0Var = i;
            o61Var.setText(ii6.M0(2131742681, null));
            o61Var.setOnClickListener(new lh(vy0Var, (byte) 8));
        }
        vy0Var.show();
    }

    public static void m0(Activity activity, ayb aybVar, zmc zmcVar) {
        vy0 i = dt8.i(activity, false, 1, aybVar);
        LinearLayout k = zu2.k(activity, 1);
        k.setPadding(0, 0, 0, bm.M(8.0f));
        LinearLayout k2 = zu2.k(activity, 1);
        k2.setPadding(bm.M(36.0f), 0, bm.M(36.0f), 0);
        a8c a8cVar = new a8c(activity, aybVar);
        a8cVar.setPadding(bm.M(0.0f), bm.M(24.0f), bm.M(0.0f), bm.M(4.0f));
        a8cVar.setEmojiSize(100);
        mf0 mf0Var = a8cVar.b;
        mf0Var.getImageReceiver().d = bm.u0();
        qy6.d0(bm.u0()).f2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        k2.addView(a8cVar, j3f.r(-1, -2, 7));
        String M0 = ii6.M0(2131742567, null);
        gd6 gd6Var = a8cVar.c;
        CharSequence m = ry3.m(M0, gd6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = ii6.M0(2131742568, null);
        gd6 gd6Var2 = a8cVar.d;
        a8cVar.a(m, ry3.m(M02, gd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        gzb.X(gd6Var, eyb.A6, aybVar);
        gzb.X(gd6Var2, eyb.t6, aybVar);
        sv7.i(gd6Var);
        sv7.i(gd6Var2);
        k2.addView(j0(activity, aybVar, 2131232864, ii6.M0(2131742566, null)));
        k2.addView(j0(activity, aybVar, 2131232868, ii6.M0(2131742571, null)));
        k2.addView(j0(activity, aybVar, 2131232866, ii6.M0(2131742565, null)));
        k.addView(k2, j3f.o(-1, -2));
        o61 o61Var = new o61(aybVar, activity, true);
        o61Var.setRoundRadius(24);
        o61Var.i(ii6.M0(2131742569, null), false, true);
        k.addView(o61Var, j3f.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = k;
        i.G();
        o61Var.setOnClickListener(new wg(o61Var, zmcVar, i, aybVar, (byte) 20));
        i.show();
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131742632, null);
    }

    @Override
    public final void c0(iic iicVar, View view) {
        int i = iicVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                t3d t3dVar = new t3d();
                t3dVar.s = D.E();
                presentFragment(t3dVar);
                return;
            }
            m0(getParentActivity(), getResourceProvider(), new u3d(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            de deVar = new de(3, null, getParentActivity());
            deVar.r(500L);
            p pVar = new p(this, deVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            si4 si4Var = new si4(D2, pVar, (byte) 19);
            if (D2.P() && D2.f != null) {
                si4Var.run();
            } else {
                D2.y.add(new WeakReference(si4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            u3d u3dVar = new u3d(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.E0(new si4(D3, u3dVar, (byte) 17));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = ii6.M0(2131742691, null);
            String M02 = ii6.M0(2131742692, null);
            boolean z = o21.a;
            de f0 = dk.f0(parentActivity, M0, M02, null, ii6.M0(2131742694, null), new u3d(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, f0.j1);
            }
        } else if (iicVar.J(x3d.class)) {
            String charSequence = iicVar.m.toString();
            m0(getParentActivity(), getResourceProvider(), new tv0(this, c.D(this.currentAccount), charSequence, new q95(this.currentAccount, getParentActivity(), charSequence), (byte) 24));
        }
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == sv7.e4 && (zaVar = this.a) != null) {
            zaVar.h3.O(true);
        }
    }

    public final void e0() {
        k1d.P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void f0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = o21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = ii6.M0(2131742563, null);
        alertDialog$Builder.j(ii6.M0(2131742704, null), new fd8(this, bool, D, (byte) 22));
        alertDialog$Builder.g(ii6.M0(2131742644, null), new y0a(this, bool, (byte) 27));
        alertDialog$Builder.o();
    }

    public final void g0(zmc zmcVar, q95 q95Var, z85 z85Var) {
        if (z85Var == null) {
            zmcVar.a("STORAGE_FAILED");
            return;
        }
        zmcVar.a(null);
        ArrayList f = z85Var.f();
        Activity parentActivity = getParentActivity();
        ayb aybVar = this.resourceProvider;
        boolean z = o21.a;
        l0(parentActivity, f, aybVar, new iwc(this, q95Var, (byte) 20));
    }

    public final void h0(zmc zmcVar, z85 z85Var, String str) {
        if (str != null) {
            zmcVar.a(str);
        } else if (z85Var == null) {
            zmcVar.a("WORDS_NULL");
        } else {
            zmcVar.a(null);
            l0(getParentActivity(), z85Var.f(), this.resourceProvider, null);
        }
    }

    public final void i0(zmc zmcVar) {
        c.D(this.currentAccount).F(true, false, false, new ch7(this, zmcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, sv7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.e4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((w85) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
