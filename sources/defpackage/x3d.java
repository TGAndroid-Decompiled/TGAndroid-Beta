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
public final class x3d extends tjc implements nv7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout j0(Activity activity, yxb yxbVar, int i, String str) {
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = cyb.A6;
        ezb.s(imageView, i2, yxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        k.addView(imageView, h3f.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        ezb.X(textView, i2, yxbVar);
        textView.setText(bm.V2(str));
        k.addView(textView, h3f.p(-1, -2, 1.0f, 16));
        return k;
    }

    public static LinearLayout k0(int i, int i2, yxb yxbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = ps9.i(context, 1);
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
            ezb.X(textView, cyb.t6, yxbVar);
            StringBuilder sb = new StringBuilder();
            int i6 = i4 + 1;
            sb.append(i6);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = ct8.m(linearLayout, textView, h3f.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(bm.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            ezb.X(m, cyb.A6, yxbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, h3f.o(-2, -2));
            if (i4 != i) {
                i5 = 10;
            }
            i3.addView(linearLayout, h3f.t(-2, -2, 8388611, 0, i5, 0, 0));
            i4 = i6;
        }
        return i3;
    }

    public static void l0(Activity activity, ArrayList arrayList, yxb yxbVar, xxc xxcVar) {
        vy0 vy0Var;
        vy0 i = ct8.i(activity, false, 1, yxbVar);
        LinearLayout k = zu2.k(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(24.0f), 0, 0);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        py6.d0(bm.u0()).f2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(mf0Var, h3f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        ct8.y(textView, cyb.A6, yxbVar, null, 2131742412);
        linearLayout.addView(textView, h3f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        ct8.y(textView2, cyb.t6, yxbVar, null, 2131742570);
        textView2.setMaxWidth(bm.M(330.0f));
        textView2.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, h3f.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout k0 = k0(0, size, yxbVar, activity, arrayList);
        LinearLayout k02 = k0(size, arrayList.size(), yxbVar, activity, arrayList);
        linearLayout3.addView(k0, h3f.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), h3f.o(10, 0));
        linearLayout3.addView(k02, h3f.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, h3f.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, h3f.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        k.addView(linearLayout, h3f.o(-1, -2));
        o61 o61Var = new o61(yxbVar, activity, true);
        o61Var.setRoundRadius(24);
        k.addView(o61Var, h3f.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = k;
        i.G();
        if (xxcVar != null) {
            int i2 = cyb.k7;
            o61Var.setColor(cyb.u0(i2, yxbVar));
            if (o61Var.getBackground() != null) {
                Drawable background = o61Var.getBackground();
                azb M = ezb.M(i2);
                o61Var.setBackground(background);
                ezb.j(o61Var, background, M, null, yxbVar);
            }
            o61Var.setText(hi6.M0(2131742695, null));
            vy0Var = i;
            o61Var.setOnClickListener(new wg(activity, yxbVar, xxcVar, vy0Var, (byte) 19));
        } else {
            vy0Var = i;
            o61Var.setText(hi6.M0(2131742681, null));
            o61Var.setOnClickListener(new lh(vy0Var, (byte) 8));
        }
        vy0Var.show();
    }

    public static void m0(Activity activity, yxb yxbVar, xmc xmcVar) {
        vy0 i = ct8.i(activity, false, 1, yxbVar);
        LinearLayout k = zu2.k(activity, 1);
        k.setPadding(0, 0, 0, bm.M(8.0f));
        LinearLayout k2 = zu2.k(activity, 1);
        k2.setPadding(bm.M(36.0f), 0, bm.M(36.0f), 0);
        y7c y7cVar = new y7c(activity, yxbVar);
        y7cVar.setPadding(bm.M(0.0f), bm.M(24.0f), bm.M(0.0f), bm.M(4.0f));
        y7cVar.setEmojiSize(100);
        mf0 mf0Var = y7cVar.b;
        mf0Var.getImageReceiver().d = bm.u0();
        py6.d0(bm.u0()).f2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        k2.addView(y7cVar, h3f.r(-1, -2, 7));
        String M0 = hi6.M0(2131742567, null);
        fd6 fd6Var = y7cVar.c;
        CharSequence m = qy3.m(M0, fd6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = hi6.M0(2131742568, null);
        fd6 fd6Var2 = y7cVar.d;
        y7cVar.a(m, qy3.m(M02, fd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        ezb.X(fd6Var, cyb.A6, yxbVar);
        ezb.X(fd6Var2, cyb.t6, yxbVar);
        rv7.i(fd6Var);
        rv7.i(fd6Var2);
        k2.addView(j0(activity, yxbVar, 2131232864, hi6.M0(2131742566, null)));
        k2.addView(j0(activity, yxbVar, 2131232868, hi6.M0(2131742571, null)));
        k2.addView(j0(activity, yxbVar, 2131232866, hi6.M0(2131742565, null)));
        k.addView(k2, h3f.o(-1, -2));
        o61 o61Var = new o61(yxbVar, activity, true);
        o61Var.setRoundRadius(24);
        o61Var.i(hi6.M0(2131742569, null), false, true);
        k.addView(o61Var, h3f.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = k;
        i.G();
        o61Var.setOnClickListener(new wg(o61Var, xmcVar, i, yxbVar, (byte) 20));
        i.show();
    }

    @Override
    public final CharSequence b0() {
        return hi6.M0(2131742632, null);
    }

    @Override
    public final void c0(gic gicVar, View view) {
        int i = gicVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                r3d r3dVar = new r3d();
                r3dVar.s = D.E();
                presentFragment(r3dVar);
                return;
            }
            m0(getParentActivity(), getResourceProvider(), new s3d(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            de deVar = new de(3, null, getParentActivity());
            deVar.r(500L);
            p pVar = new p(this, deVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            ri4 ri4Var = new ri4(D2, pVar, (byte) 19);
            if (D2.P() && D2.f != null) {
                ri4Var.run();
            } else {
                D2.y.add(new WeakReference(ri4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            s3d s3dVar = new s3d(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.E0(new ri4(D3, s3dVar, (byte) 17));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = hi6.M0(2131742691, null);
            String M02 = hi6.M0(2131742692, null);
            boolean z = o21.a;
            de f0 = dk.f0(parentActivity, M0, M02, null, hi6.M0(2131742694, null), new s3d(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, f0.j1);
            }
        } else if (gicVar.J(v3d.class)) {
            String charSequence = gicVar.m.toString();
            m0(getParentActivity(), getResourceProvider(), new tv0(this, c.D(this.currentAccount), charSequence, new p95(this.currentAccount, getParentActivity(), charSequence), (byte) 24));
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
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == rv7.e4 && (zaVar = this.a) != null) {
            zaVar.h3.O(true);
        }
    }

    public final void e0() {
        i1d.P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void f0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = o21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = hi6.M0(2131742563, null);
        alertDialog$Builder.j(hi6.M0(2131742704, null), new ed8(this, bool, D, (byte) 22));
        alertDialog$Builder.g(hi6.M0(2131742644, null), new x0a(this, bool, (byte) 27));
        alertDialog$Builder.o();
    }

    public final void g0(xmc xmcVar, p95 p95Var, y85 y85Var) {
        if (y85Var == null) {
            xmcVar.a("STORAGE_FAILED");
            return;
        }
        xmcVar.a(null);
        ArrayList f = y85Var.f();
        Activity parentActivity = getParentActivity();
        yxb yxbVar = this.resourceProvider;
        boolean z = o21.a;
        l0(parentActivity, f, yxbVar, new xxc(this, p95Var, (byte) 19));
    }

    public final void h0(xmc xmcVar, y85 y85Var, String str) {
        if (str != null) {
            xmcVar.a(str);
        } else if (y85Var == null) {
            xmcVar.a("WORDS_NULL");
        } else {
            xmcVar.a(null);
            l0(getParentActivity(), y85Var.f(), this.resourceProvider, null);
        }
    }

    public final void i0(xmc xmcVar) {
        c.D(this.currentAccount).F(true, false, false, new bh7(this, xmcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rv7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rv7.e4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((v85) obj).close();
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
